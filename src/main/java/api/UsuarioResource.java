package api;

import api.dto.RespuestaApi;
import api.dto.UsuarioPublico;
import dao.UsuarioDAO;
import modelo.Usuario;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    private final UsuarioDAO usuarioDAO;

    public UsuarioResource() {
        usuarioDAO = new UsuarioDAO();
        usuarioDAO.crearTabla();
    }

    /**
     * El listado general requiere autenticacion y autorizacion.
     * Se deshabilita mientras se implementa el control de sesiones.
     */
    @GET
    public Response listarUsuarios() {
        return Response.status(Response.Status.FORBIDDEN)
                .entity(new RespuestaApi(
                        false,
                        "Operacion no disponible sin autorizacion.",
                        null
                ))
                .build();
    }

    /**
     * Registro publico limitado al rol Paciente.
     */
    @POST
    @Path("/registro")
    public Response registrarUsuario(Usuario usuario) {

        if (usuario == null
                || esVacio(usuario.getNombre())
                || esVacio(usuario.getCorreo())
                || esVacio(usuario.getContrasena())) {

            return respuesta(
                    Response.Status.BAD_REQUEST,
                    false,
                    "Nombre, correo y contrasena son obligatorios."
            );
        }

        String correo = usuario.getCorreo().trim();

        if (!correo.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            return respuesta(
                    Response.Status.BAD_REQUEST,
                    false,
                    "El correo electronico no es valido."
            );
        }

        if (usuario.getContrasena().length() < 12
                || usuario.getContrasena().length() > 128) {
            return respuesta(
                    Response.Status.BAD_REQUEST,
                    false,
                    "La contrasena debe tener entre 12 y 128 caracteres."
            );
        }

        if (usuarioDAO.existeCorreo(correo)) {
            return respuesta(
                    Response.Status.CONFLICT,
                    false,
                    "No fue posible registrar esa cuenta. Verifique los datos."
            );
        }

        Usuario nuevo = new Usuario(
                usuario.getNombre().trim(),
                correo,
                usuario.getContrasena(),
                "Paciente"
        );

        boolean registrado = usuarioDAO.registrarUsuario(nuevo);

        if (!registrado) {
            return respuesta(
                    Response.Status.INTERNAL_SERVER_ERROR,
                    false,
                    "No fue posible completar el registro."
            );
        }

        return Response.status(Response.Status.CREATED)
                .entity(new RespuestaApi(
                        true,
                        "Cuenta de paciente registrada correctamente.",
                        new UsuarioPublico(nuevo)
                ))
                .build();
    }

    /**
     * Valida credenciales y devuelve solamente datos publicos.
     * La sesion HTTP se implementara en una etapa posterior.
     */
    @POST
    @Path("/login")
    public Response iniciarSesion(Usuario credenciales) {

        if (credenciales == null
                || esVacio(credenciales.getCorreo())
                || esVacio(credenciales.getContrasena())) {

            return respuesta(
                    Response.Status.BAD_REQUEST,
                    false,
                    "Correo y contrasena son obligatorios."
            );
        }

        Usuario usuario = usuarioDAO.validarLogin(
                credenciales.getCorreo().trim(),
                credenciales.getContrasena()
        );

        if (usuario == null) {
            return respuesta(
                    Response.Status.UNAUTHORIZED,
                    false,
                    "Correo o contrasena incorrectos."
            );
        }

        return Response.ok(new RespuestaApi(
                true,
                "Credenciales verificadas. La autenticacion por sesion esta pendiente.",
                new UsuarioPublico(usuario)
        )).build();
    }

    private Response respuesta(
            Response.Status estado,
            boolean exitoso,
            String mensaje) {

        return Response.status(estado)
                .entity(new RespuestaApi(exitoso, mensaje, null))
                .build();
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
