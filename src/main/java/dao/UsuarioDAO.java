package dao;

import conexion.ConexionBD;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona las operaciones de persistencia de los usuarios
 * del sistema COMFEY.
 */
public class UsuarioDAO {

    /**
     * Crea la tabla usuarios si no existe.
     */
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
             PreparedStatement sentencia =
                     conexion.prepareStatement(sql)) {

            sentencia.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error al crear la tabla usuarios.",
                    e
            );
        }
    }

    /**
     * Registra un nuevo usuario.
     *
     * @return true si el usuario fue registrado correctamente.
     */
    public boolean registrarUsuario(Usuario usuario) {

        String sql = """
                INSERT INTO usuarios
                (nombre, correo, contrasena, tipo_usuario)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia =
                     conexion.prepareStatement(sql)) {

            sentencia.setString(1, usuario.getNombre());
            sentencia.setString(2, usuario.getCorreo());
            sentencia.setString(3, usuario.getContrasena());
            sentencia.setString(4, usuario.getTipoUsuario());

            int filas = sentencia.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al registrar el usuario: "
                            + e.getMessage()
            );

            return false;
        }
    }

    /**
     * Verifica si existe un usuario con el correo indicado.
     */
    public boolean existeCorreo(String correo) {

        String sql = """
                SELECT COUNT(*)
                FROM usuarios
                WHERE correo = ?
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia =
                     conexion.prepareStatement(sql)) {

            sentencia.setString(1, correo);

            try (ResultSet resultado =
                         sentencia.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al verificar el correo: "
                            + e.getMessage()
            );
        }

        return false;
    }

    /**
     * Consulta todos los usuarios.
     */
    public List<Usuario> listarUsuarios() {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = """
                SELECT id,
                       nombre,
                       correo,
                       contrasena,
                       tipo_usuario
                FROM usuarios
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia =
                     conexion.prepareStatement(sql);
             ResultSet resultado =
                     sentencia.executeQuery()) {

            while (resultado.next()) {

                Usuario usuario = new Usuario(
                        resultado.getInt("id"),
                        resultado.getString("nombre"),
                        resultado.getString("correo"),
                        resultado.getString("contrasena"),
                        resultado.getString("tipo_usuario")
                );

                usuarios.add(usuario);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al consultar usuarios: "
                            + e.getMessage()
            );
        }

        return usuarios;
    }

    /**
     * Actualiza un usuario existente.
     */
    public boolean actualizarUsuario(Usuario usuario) {

        String sql = """
                UPDATE usuarios
                SET nombre = ?,
                    correo = ?,
                    contrasena = ?,
                    tipo_usuario = ?
                WHERE id = ?
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia =
                     conexion.prepareStatement(sql)) {

            sentencia.setString(1, usuario.getNombre());
            sentencia.setString(2, usuario.getCorreo());
            sentencia.setString(3, usuario.getContrasena());
            sentencia.setString(4, usuario.getTipoUsuario());
            sentencia.setInt(5, usuario.getId());

            int filas = sentencia.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar usuario: "
                            + e.getMessage()
            );

            return false;
        }
    }

    /**
     * Elimina un usuario.
     */
    public boolean eliminarUsuario(int id) {

        String sql = """
                DELETE FROM usuarios
                WHERE id = ?
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia =
                     conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            int filas = sentencia.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al eliminar usuario: "
                            + e.getMessage()
            );

            return false;
        }
    }

    /**
     * Valida las credenciales de inicio de sesión.
     */
    public Usuario validarLogin(
            String correo,
            String contrasena) {

        String sql = """
                SELECT id,
                       nombre,
                       correo,
                       contrasena,
                       tipo_usuario
                FROM usuarios
                WHERE correo = ?
                AND contrasena = ?
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia =
                     conexion.prepareStatement(sql)) {

            sentencia.setString(1, correo);
            sentencia.setString(2, contrasena);

            try (ResultSet resultado =
                         sentencia.executeQuery()) {

                if (resultado.next()) {

                    return new Usuario(
                            resultado.getInt("id"),
                            resultado.getString("nombre"),
                            resultado.getString("correo"),
                            resultado.getString("contrasena"),
                            resultado.getString("tipo_usuario")
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al validar login: "
                            + e.getMessage()
            );
        }

        return null;
    }
}
