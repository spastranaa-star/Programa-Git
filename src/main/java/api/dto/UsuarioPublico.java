package api.dto;

import modelo.Usuario;

/**
 * Datos de usuario que pueden exponerse en respuestas de la API.
 * Nunca incluye contrasenas ni hashes.
 */
public class UsuarioPublico {

    private int id;
    private String nombre;
    private String correo;
    private String tipoUsuario;

    public UsuarioPublico() {
    }

    public UsuarioPublico(Usuario usuario) {
        if (usuario != null) {
            this.id = usuario.getId();
            this.nombre = usuario.getNombre();
            this.correo = usuario.getCorreo();
            this.tipoUsuario = usuario.getTipoUsuario();
        }
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }
}
