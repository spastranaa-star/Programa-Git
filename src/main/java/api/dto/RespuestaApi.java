package api.dto;

/**
 * Representa una respuesta estándar de la API REST.
 */
public class RespuestaApi {

    private boolean exitoso;
    private String mensaje;
    private Object datos;

    public RespuestaApi() {
    }

    public RespuestaApi(
            boolean exitoso,
            String mensaje,
            Object datos) {

        this.exitoso = exitoso;
        this.mensaje = mensaje;
        this.datos = datos;
    }

    public boolean isExitoso() {
        return exitoso;
    }

    public void setExitoso(boolean exitoso) {
        this.exitoso = exitoso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Object getDatos() {
        return datos;
    }

    public void setDatos(Object datos) {
        this.datos = datos;
    }
}
