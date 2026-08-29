package modelo;

import java.time.LocalDateTime;

/**
 * Representa una consulta (mensaje) del chat con el Asistente Médico Virtual.
 */
public class Consulta {

    private int id;
    private int idUsuario;
    private String mensajeUsuario;
    private String respuestaAsistente;
    private LocalDateTime fecha;

    public Consulta() {
    }

    public Consulta(int idUsuario, String mensajeUsuario, String respuestaAsistente) {
        this.idUsuario = idUsuario;
        this.mensajeUsuario = mensajeUsuario;
        this.respuestaAsistente = respuestaAsistente;
    }

    public Consulta(int id, int idUsuario, String mensajeUsuario, String respuestaAsistente, LocalDateTime fecha) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.mensajeUsuario = mensajeUsuario;
        this.respuestaAsistente = respuestaAsistente;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getMensajeUsuario() {
        return mensajeUsuario;
    }

    public void setMensajeUsuario(String mensajeUsuario) {
        this.mensajeUsuario = mensajeUsuario;
    }

    public String getRespuestaAsistente() {
        return respuestaAsistente;
    }

    public void setRespuestaAsistente(String respuestaAsistente) {
        this.respuestaAsistente = respuestaAsistente;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
