package api;

import api.dto.RespuestaApi;
import dao.UsuarioDAO;
import modelo.Usuario;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

/**
 * API REST para la gestión de usuarios del sistema COMFEY.
 */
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
     * Endpoint de prueba.
     *
     * GET /api/usuarios
     */
    @GET
    public Response listarUsuarios() {

        List<Usuario> usuarios =
                usuarioDAO.listarUsuarios();

        RespuestaApi respuesta =
                new RespuestaApi(
                        true,
                        "Usuarios consultados correctamente.",
                        usuarios
                );

        return Response.ok(respuesta).build();
    }

    /**
     * Endpoint para registrar usuarios.
     *
     * POST /api/usuarios/registro
     */
    @POST
    @Path("/registro")
    public Response registrarUsuario(
            Usuario usuario) {

        if (usuario == null) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(
                            new RespuestaApi(
                                    false,
                                    "Debe enviar los datos del usuario.",
                                    null
                            )
                    )
                    .build();
        }

        if (esVacio(usuario.getNombre())
                || esVacio(usuario.getCorreo())
                || esVacio(usuario.getContrasena())
                || esVacio(usuario.getTipoUsuario())) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(
                            new RespuestaApi(
                                    false,
                                    "Todos los campos son obligatorios.",
                                    null
                            )
                    )
                    .build();
        }

        if (!usuario.getCorreo().contains("@")) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(
                            new RespuestaApi(
                                    false,
                                    "El correo electrónico no es válido.",
                                    null
                            )
                    )
                    .build();
        }

        if (usuarioDAO.existeCorreo(
                usuario.getCorreo())) {

            return Response
                    .status(Response.Status.CONFLICT)
                    .entity(
                            new RespuestaApi(
                                    false,
                                    "El correo ya está registrado.",
                                    null
                            )
                    )
                    .build();
        }

        boolean registrado =
                usuarioDAO.registrarUsuario(usuario);

        if (registrado) {

            return Response
                    .status(Response.Status.CREATED)
                    .entity(
                            new RespuestaApi(
                                    true,
                                    "Usuario registrado correctamente.",
                                    usuario
                            )
                    )
                    .build();
        }

        return Response
                .status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(
                        new RespuestaApi(
                                false,
                                "No fue posible registrar el usuario.",
                                null
                        )
                )
                .build();
    }

    /**
     * Endpoint para iniciar sesión.
     *
     * POST /api/usuarios/login
     */
    @POST
    @Path("/login")
    public Response iniciarSesion(
            Usuario credenciales) {

        if (credenciales == null) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(
                            new RespuestaApi(
                                    false,
                                    "Debe enviar las credenciales.",
                                    null
                            )
                    )
                    .build();
        }

        if (esVacio(credenciales.getCorreo())
                || esVacio(
                        credenciales.getContrasena())) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(
                            new RespuestaApi(
                                    false,
                                    "Correo y contraseña son obligatorios.",
                                    null
                            )
                    )
                    .build();
        }

        Usuario usuario =
                usuarioDAO.validarLogin(
                        credenciales.getCorreo(),
                        credenciales.getContrasena()
                );

        if (usuario != null) {

            return Response
                    .ok(
                            new RespuestaApi(
                                    true,
                                    "Inicio de sesión exitoso.",
                                    usuario
                            )
                    )
                    .build();
        }

        return Response
                .status(Response.Status.UNAUTHORIZED)
                .entity(
                        new RespuestaApi(
                                false,
                                "Correo o contraseña incorrectos.",
                                null
                        )
                )
                .build();
    }

    /**
     * Verifica si un texto está vacío.
     */
    private boolean esVacio(String valor) {

        return valor == null
                || valor.trim().isEmpty();
    }
}
