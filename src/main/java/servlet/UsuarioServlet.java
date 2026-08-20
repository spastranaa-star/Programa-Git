package servlet;

import dao.UsuarioDAO;
import modelo.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Controlador web para gestionar las operaciones de usuarios.
 *
 * Atiende las peticiones GET y POST y utiliza el parámetro
 * "accion" para determinar la operación que debe ejecutar.
 */
@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
        usuarioDAO.crearTabla();
    }

    /**
     * Procesa las peticiones GET.
     *
     * Se utiliza para listar, editar y eliminar usuarios.
     */
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null || accion.equals("listar")) {

            listarUsuarios(request, response);

        } else if (accion.equals("editar")) {

            mostrarFormularioEditar(request, response);

        } else if (accion.equals("eliminar")) {

            eliminarUsuario(request, response);

        } else {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Acción no válida"
            );
        }
    }

    /**
     * Procesa las peticiones POST.
     *
     * Se utiliza para guardar y actualizar usuarios.
     */
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");

        if ("guardar".equals(accion)) {

            guardarUsuario(request, response);

        } else if ("actualizar".equals(accion)) {

            actualizarUsuario(request, response);

        } else {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Acción no válida"
            );
        }
    }

    /**
     * Lista todos los usuarios y los envía a listar.jsp.
     */
    private void listarUsuarios(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Usuario> usuarios = usuarioDAO.listarUsuarios();

        request.setAttribute("usuarios", usuarios);

        request.getRequestDispatcher("/listar.jsp")
                .forward(request, response);
    }

    /**
     * Guarda un nuevo usuario.
     */
    private void guardarUsuario(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");
        String tipoUsuario = request.getParameter("tipoUsuario");

        Usuario usuario = new Usuario(
                nombre,
                correo,
                contrasena,
                tipoUsuario
        );

        usuarioDAO.registrarUsuario(usuario);

        response.sendRedirect(
                request.getContextPath() + "/usuarios?accion=listar"
        );
    }

    /**
     * Muestra los datos del usuario seleccionado en editar.jsp.
     */
    private void mostrarFormularioEditar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String idParametro = request.getParameter("id");

        if (idParametro == null) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Debe proporcionar el ID del usuario"
            );
            return;
        }

        int id = Integer.parseInt(idParametro);

        List<Usuario> usuarios = usuarioDAO.listarUsuarios();

        Usuario usuarioEncontrado = null;

        for (Usuario usuario : usuarios) {

            if (usuario.getId() == id) {
                usuarioEncontrado = usuario;
                break;
            }
        }

        if (usuarioEncontrado == null) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Usuario no encontrado"
            );

            return;
        }

        request.setAttribute("usuario", usuarioEncontrado);

        request.getRequestDispatcher("/editar.jsp")
                .forward(request, response);
    }

    /**
     * Actualiza los datos del usuario.
     */
    private void actualizarUsuario(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(
                request.getParameter("id")
        );

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");
        String tipoUsuario = request.getParameter("tipoUsuario");

        Usuario usuario = new Usuario(
                id,
                nombre,
                correo,
                contrasena,
                tipoUsuario
        );

        usuarioDAO.actualizarUsuario(usuario);

        response.sendRedirect(
                request.getContextPath() + "/usuarios?accion=listar"
        );
    }

    /**
     * Elimina un usuario.
     */
    private void eliminarUsuario(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        String idParametro = request.getParameter("id");

        if (idParametro == null) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Debe proporcionar el ID del usuario"
            );
            return;
        }

        int id = Integer.parseInt(idParametro);

        usuarioDAO.eliminarUsuario(id);

        response.sendRedirect(
                request.getContextPath() + "/usuarios?accion=listar"
        );
    }
}