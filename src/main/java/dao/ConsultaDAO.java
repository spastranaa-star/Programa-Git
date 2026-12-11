package dao;

import conexion.ConexionBD;
import modelo.Consulta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona las operaciones de las consultas (chat) del Asistente Médico Virtual.
 */
public class ConsultaDAO {

    /**
     * Crea la tabla consultas si no existe.
     */
    public void crearTabla() {

        String sql = """
                CREATE TABLE IF NOT EXISTS consultas (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    id_usuario INT NOT NULL,
                    mensaje_usuario VARCHAR(1000) NOT NULL,
                    respuesta_asistente VARCHAR(2000) NOT NULL,
                    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.executeUpdate();
            System.out.println("Tabla consultas creada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al crear la tabla consultas.");
            e.printStackTrace();
        }
    }

    /**
     * CREATE: guarda una nueva consulta (mensaje + respuesta) en el historial.
     */
    public boolean guardarConsulta(Consulta consulta) {

        if (consulta == null) {
            return false;
        }

        String sql = """
                INSERT INTO consultas
                (id_usuario, mensaje_usuario, respuesta_asistente)
                VALUES (?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, consulta.getIdUsuario());
            sentencia.setString(2, consulta.getMensajeUsuario());
            sentencia.setString(3, consulta.getRespuestaAsistente());

            int filas = sentencia.executeUpdate();
            return filas == 1;

        } catch (SQLException e) {
            System.err.println("Error al guardar la consulta: " + e.getMessage());
            return false;
        }
    }

    /**
     * READ: obtiene el historial de consultas de un usuario, ordenado por fecha.
     */
    public List<Consulta> listarPorUsuario(int idUsuario) {

        List<Consulta> consultas = new ArrayList<>();

        String sql = """
                SELECT id, id_usuario, mensaje_usuario, respuesta_asistente, fecha
                FROM consultas
                WHERE id_usuario = ?
                ORDER BY fecha ASC
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idUsuario);

            try (ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {

                    Timestamp fecha = resultado.getTimestamp("fecha");

                    Consulta consulta = new Consulta(
                            resultado.getInt("id"),
                            resultado.getInt("id_usuario"),
                            resultado.getString("mensaje_usuario"),
                            resultado.getString("respuesta_asistente"),
                            fecha != null ? fecha.toLocalDateTime() : null
                    );

                    consultas.add(consulta);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar el historial.");
            e.printStackTrace();
        }

        return consultas;
    }
}
