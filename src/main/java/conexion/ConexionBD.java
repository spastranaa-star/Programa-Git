package conexion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión de COMFEY con la base de datos H2.
 */
public class ConexionBD {

    private static final String USUARIO = "sa";
    private static final String CONTRASENA = "";

    /**
     * Obtiene la ruta permanente de la base de datos.
     * Permite configurarla mediante una propiedad Java
     * o una variable de entorno.
     */
    private static String obtenerUrl() throws SQLException {

        String ruta = System.getProperty("comfey.db.path");

        if (ruta == null || ruta.isBlank()) {
            ruta = System.getenv("COMFEY_DB_PATH");
        }

        if (ruta == null || ruta.isBlank()) {
            ruta = Path.of(
                System.getProperty("user.home"),
                ".comfey-data",
                "comfey"
            ).toString();
        }

        Path archivoBD = Path.of(ruta)
            .toAbsolutePath()
            .normalize();

        try {
            Files.createDirectories(archivoBD.getParent());
        } catch (IOException e) {
            throw new SQLException(
                "No se pudo preparar el directorio de COMFEY.",
                e
            );
        }

        return "jdbc:h2:file:" + archivoBD + ";IFEXISTS=TRUE";
    }

    /**
     * Establece una conexión con la base de datos.
     *
     * @return conexión activa con H2.
     * @throws SQLException si ocurre un error de conexión.
     */
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(
            obtenerUrl(),
            USUARIO,
            CONTRASENA
        );
    }
}
