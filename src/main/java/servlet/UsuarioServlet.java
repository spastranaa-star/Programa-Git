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

@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
        usuarioDAO.crearTabla();
    }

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
                    "Accion no valida"
            );
        }
    }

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

        } else if ("login".equals(accion)) {
            procesarLogin(request, response);

        } else {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Accion no valida"
            );
        }
    }

    private void listarUsuarios(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Usuario> usuarios = usuarioDAO.listarUsuarios();

        request.setAttribute("usuarios", usuarios);

        request.getRequestDispatcher("/listar.jsp")
                .forward(request, response);
    }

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
                request.getContextPath() + "/login.jsp"
        );
    }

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

        request.setAttribute(
                "usuario",
                usuarioEncontrado
        );

        request.getRequestDispatcher("/editar.jsp")
                .forward(request, response);
    }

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
                request.getContextPath()
                        + "/usuarios?accion=listar"
        );
    }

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
                request.getContextPath()
                        + "/usuarios?accion=listar"
        );
    }

    private void procesarLogin(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        Usuario usuario = usuarioDAO.validarLogin(
                correo,
                contrasena
        );

        if (usuario == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/error.jsp"
            );

            return;
        }

        String tipoUsuario = usuario.getTipoUsuario();

        if ("Administrador".equalsIgnoreCase(tipoUsuario)) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/administrador.jsp?idUsuario="
                            + usuario.getId()
            );

        } else if ("Medico".equalsIgnoreCase(tipoUsuario)
                || "Médico".equalsIgnoreCase(tipoUsuario)) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/medico.jsp?idUsuario="
                            + usuario.getId()
            );

        } else if ("Paciente".equalsIgnoreCase(tipoUsuario)) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/panel-paciente.jsp?idUsuario="
                            + usuario.getId()
            );

        } else {

            response.sendRedirect(
                    request.getContextPath()
                            + "/error.jsp"
            );
        }
    }
}
