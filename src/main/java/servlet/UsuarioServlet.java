package servlet;

import dao.UsuarioDAO;
import modelo.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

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
            response.sendError(
                    HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                    "La eliminacion requiere una solicitud POST"
            );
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

        } else if ("eliminar".equals(accion)) {
            eliminarUsuario(request, response);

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

        HttpSession session = request.getSession();
        String csrfToken = (String) session.getAttribute("csrfToken");
        if (csrfToken == null) {
            csrfToken = UUID.randomUUID().toString();
            session.setAttribute("csrfToken", csrfToken);
        }
        request.setAttribute("csrfToken", csrfToken);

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

        if (nombre == null || correo == null || contrasena == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Faltan datos de registro.");
            return;
        }

        nombre = nombre.trim();
        correo = correo.trim();

        if (nombre.length() < 2 || nombre.length() > 100) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "El nombre debe tener entre 2 y 100 caracteres.");
            return;
        }

        if (correo.length() > 150 || !correo.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+[.][A-Za-z]{2,}")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "El correo electrónico no es válido.");
            return;
        }

        if (contrasena.length() < 12 || contrasena.length() > 128) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "La contraseña debe tener entre 12 y 128 caracteres.");
            return;
        }

        if (usuarioDAO.existeCorreo(correo)) {
            response.sendError(HttpServletResponse.SC_CONFLICT, "Este correo ya está registrado.");
            return;
        }

        String tipoRegistro = request.getParameter("tipoUsuario");
        String tipoGuardado = "Medico".equals(tipoRegistro)
                ? "MedicoPendiente" : "Paciente";
        Usuario usuario = new Usuario(nombre, correo, contrasena, tipoGuardado);

        if (!usuarioDAO.registrarUsuario(usuario)) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "No fue posible completar el registro.");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/login.jsp");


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

        request.setAttribute("usuario", usuarioEncontrado);

        HttpSession sesion = request.getSession(false);
        if (sesion == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        String csrfToken = (String) sesion.getAttribute("csrfToken");
        if (csrfToken == null) {
            csrfToken = UUID.randomUUID().toString();
            sesion.setAttribute("csrfToken", csrfToken);
        }
        request.setAttribute("csrfToken", csrfToken);

        request.getRequestDispatcher("/editar.jsp")
                .forward(request, response);
    }

    private void actualizarUsuario(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuarioId") == null
                || !"Administrador".equalsIgnoreCase(
                        String.valueOf(sesion.getAttribute("usuarioTipo")))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String tokenSesion = (String) sesion.getAttribute("csrfToken");
        String tokenRecibido = request.getParameter("csrfToken");

        if (tokenSesion == null || tokenRecibido == null
                || !MessageDigest.isEqual(
                        tokenSesion.getBytes(StandardCharsets.UTF_8),
                        tokenRecibido.getBytes(StandardCharsets.UTF_8))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Token de seguridad no valido");
            return;
        }

        String idParametro = request.getParameter("id");
        if (idParametro == null || !idParametro.matches("[0-9]+")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Identificador no valido");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idParametro);
            if (id <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Identificador fuera de rango");
            return;
        }

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");
        String tipoUsuario = request.getParameter("tipoUsuario");

        if (nombre == null || correo == null || tipoUsuario == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Faltan datos obligatorios");
            return;
        }

        nombre = nombre.trim();
        correo = correo.trim();
        contrasena = contrasena == null ? "" : contrasena;

        if (nombre.length() < 2 || nombre.length() > 100) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "El nombre debe tener entre 2 y 100 caracteres");
            return;
        }

        if (correo.length() > 150
                || !correo.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+[.][A-Za-z]{2,}")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "El correo electronico no es valido");
            return;
        }

        if (!contrasena.isEmpty()
                && (contrasena.length() < 12 || contrasena.length() > 128)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "La nueva contrasena debe tener entre 12 y 128 caracteres");
            return;
        }

        int idAdministrador =
                ((Number) sesion.getAttribute("usuarioId")).intValue();

        if (id == idAdministrador) {
            if (!"Administrador".equals(tipoUsuario)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                        "No puedes modificar el rol de tu cuenta administradora.");
                return;
            }
        } else if (!"Paciente".equals(tipoUsuario)
                && !"Medico".equals(tipoUsuario)
                && !"MedicoPendiente".equals(tipoUsuario)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Tipo de usuario no valido. No se puede asignar el rol de administrador.");
            return;
        }

        Usuario usuario = new Usuario(
                id, nombre, correo, contrasena, tipoUsuario);

        if (!usuarioDAO.actualizarUsuario(usuario)) {
            response.sendError(HttpServletResponse.SC_CONFLICT,
                    "No fue posible actualizar el usuario. Verifica los datos.");
            return;
        }

        response.sendRedirect(
                request.getContextPath() + "/usuarios?accion=listar&resultado=actualizado");
    }

    private void eliminarUsuario(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuarioId") == null
                || !"Administrador".equalsIgnoreCase(
                        String.valueOf(sesion.getAttribute("usuarioTipo")))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String tokenSesion = (String) sesion.getAttribute("csrfToken");
        String tokenRecibido = request.getParameter("csrfToken");

        if (tokenSesion == null || tokenRecibido == null
                || !MessageDigest.isEqual(
                        tokenSesion.getBytes(StandardCharsets.UTF_8),
                        tokenRecibido.getBytes(StandardCharsets.UTF_8))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Token de seguridad no valido");
            return;
        }

        String idParametro = request.getParameter("id");

        if (idParametro == null || !idParametro.matches("[0-9]+")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Identificador no valido");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idParametro);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Identificador fuera de rango");
            return;
        }

        if (id <= 0) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "El identificador debe ser positivo");
            return;
        }

        int idAdministrador = ((Number) sesion.getAttribute("usuarioId")).intValue();
        if (id == idAdministrador) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "No puede eliminar su propia cuenta");
            return;
        }

        boolean eliminado = usuarioDAO.eliminarUsuario(id);
        String resultado = eliminado ? "eliminado" : "no_encontrado";

        response.sendRedirect(
                request.getContextPath()
                        + "/usuarios?accion=listar&resultado=" + resultado
        );
    }

    private void procesarLogin(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        if (correo == null || contrasena == null
                || correo.isBlank() || contrasena.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/error.jsp");
            return;
        }

        Usuario usuario = usuarioDAO.validarLogin(
                correo.trim(), contrasena
        );

        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/error.jsp");
            return;
        }

        String tipoUsuario = usuario.getTipoUsuario();
        String destino;

        if ("Paciente".equalsIgnoreCase(tipoUsuario)) {
            destino = "/panel-paciente.jsp";
        } else if ("Medico".equalsIgnoreCase(tipoUsuario)) {
            destino = "/medico.jsp";
        } else if ("Administrador".equalsIgnoreCase(tipoUsuario)) {
            destino = "/administrador.jsp";
        } else {
            response.sendRedirect(request.getContextPath() + "/error.jsp");
            return;
        }

        HttpSession sesionAnterior = request.getSession(false);
        if (sesionAnterior != null) {
            sesionAnterior.invalidate();
        }

        jakarta.servlet.http.HttpSession sesion = request.getSession(true);
        sesion.setMaxInactiveInterval(30 * 60);
        String csrfToken = UUID.randomUUID().toString();
        sesion.setAttribute("csrfToken", csrfToken);
        sesion.setAttribute("usuarioId", usuario.getId());
        sesion.setAttribute("usuarioNombre", usuario.getNombre());
        sesion.setAttribute("usuarioTipo", tipoUsuario);

        response.sendRedirect(request.getContextPath() + destino);
    }
}

