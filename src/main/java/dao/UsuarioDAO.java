package dao;

import conexion.ConexionBD;
import modelo.Usuario;
import seguridad.ProtectorContrasenas;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void crearTabla() {

        String sql = """
                CREATE TABLE IF NOT EXISTS usuarios (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nombre VARCHAR(100) NOT NULL,
                    correo VARCHAR(150) NOT NULL UNIQUE,
                    contrasena VARCHAR(255) NOT NULL,
                    tipo_usuario VARCHAR(50) NOT NULL
                )
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error al crear la tabla usuarios.", e
            );
        }
    }

    public boolean registrarUsuario(Usuario usuario) {

        String sql = """
                INSERT INTO usuarios
                (nombre, correo, contrasena, tipo_usuario)
                VALUES (?, ?, ?, ?)
                """;

        if (usuario == null
                || usuario.getContrasena() == null
                || usuario.getContrasena().isBlank()) {
            return false;
        }

        String hash = ProtectorContrasenas.generarHash(
                usuario.getContrasena()
        );

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, usuario.getNombre());
            sentencia.setString(2, usuario.getCorreo());
            sentencia.setString(3, hash);
            sentencia.setString(4, usuario.getTipoUsuario());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar usuario.");
            return false;
        }
    }

    public boolean existeCorreo(String correo) {

        String sql = """
                SELECT COUNT(*)
                FROM usuarios
                WHERE correo = ?
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, correo);

            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() && resultado.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al verificar el correo.");
            return true;
        }
    }

    public List<Usuario> listarUsuarios() {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = """
                SELECT id, nombre, correo, tipo_usuario
                FROM usuarios
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                usuarios.add(new Usuario(
                        resultado.getInt("id"),
                        resultado.getString("nombre"),
                        resultado.getString("correo"),
                        null,
                        resultado.getString("tipo_usuario")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuarios.");
        }

        return usuarios;
    }

    public boolean actualizarUsuario(Usuario usuario) {

        if (usuario == null) {
            return false;
        }

        boolean cambiarContrasena =
                usuario.getContrasena() != null
                && !usuario.getContrasena().isBlank();

        String sql;

        if (cambiarContrasena) {
            sql = """
                    UPDATE usuarios
                    SET nombre = ?,
                        correo = ?,
                        contrasena = ?,
                        tipo_usuario = ?
                    WHERE id = ?
                    """;
        } else {
            sql = """
                    UPDATE usuarios
                    SET nombre = ?,
                        correo = ?,
                        tipo_usuario = ?
                    WHERE id = ?
                    """;
        }

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, usuario.getNombre());
            sentencia.setString(2, usuario.getCorreo());

            if (cambiarContrasena) {
                sentencia.setString(
                        3,
                        ProtectorContrasenas.generarHash(
                                usuario.getContrasena()
                        )
                );
                sentencia.setString(4, usuario.getTipoUsuario());
                sentencia.setInt(5, usuario.getId());
            } else {
                sentencia.setString(3, usuario.getTipoUsuario());
                sentencia.setInt(4, usuario.getId());
            }

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario.");
            return false;
        }
    }

    public boolean eliminarUsuario(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario.");
            return false;
        }
    }

    public Usuario validarLogin(String correo, String contrasena) {

        if (correo == null || contrasena == null) {
            return null;
        }

        String sql = """
                SELECT id, nombre, correo, contrasena, tipo_usuario
                FROM usuarios
                WHERE correo = ?
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, correo);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (!resultado.next()) {
                    return null;
                }

                String almacenada = resultado.getString("contrasena");

                boolean valida;

                if (ProtectorContrasenas.esHashProtegido(almacenada)) {
                    valida = ProtectorContrasenas.verificar(
                            contrasena, almacenada
                    );
                } else {
                    valida = MessageDigest.isEqual(
                            contrasena.getBytes(StandardCharsets.UTF_8),
                            almacenada.getBytes(StandardCharsets.UTF_8)
                    );
                }

                if (!valida) {
                    return null;
                }

                int id = resultado.getInt("id");

                if (!ProtectorContrasenas.esHashProtegido(almacenada)) {
                    migrarContrasenaAntigua(
                            conexion, id, almacenada, contrasena
                    );
                }

                return new Usuario(
                        id,
                        resultado.getString("nombre"),
                        resultado.getString("correo"),
                        null,
                        resultado.getString("tipo_usuario")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al validar el inicio de sesión.");
            return null;
        }
    }

    private void migrarContrasenaAntigua(
            Connection conexion,
            int id,
            String anterior,
            String nueva) throws SQLException {

        String hash = ProtectorContrasenas.generarHash(nueva);

        String sql = """
                UPDATE usuarios
                SET contrasena = ?
                WHERE id = ?
                AND contrasena = ?
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, hash);
            sentencia.setInt(2, id);
            sentencia.setString(3, anterior);
            sentencia.executeUpdate();
        }
    }
}
