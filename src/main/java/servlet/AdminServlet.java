package servlet;

import dao.UsuarioDAO;
import modelo.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UsuarioDAO usuarioDAO;

    @Override
    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    private boolean esAdministrador(HttpServletRequest request) {
        HttpSession sesion = request.getSession(false);
        return sesion != null
                && "Administrador".equals(
                    String.valueOf(sesion.getAttribute("usuarioTipo"))
                );
    }

    private void prepararToken(HttpServletRequest request) {
        HttpSession sesion = request.getSession();
        if (sesion.getAttribute("csrfToken") == null) {
            sesion.setAttribute(
                "csrfToken", UUID.randomUUID().toString()
            );
        }
        request.setAttribute(
            "csrfToken", sesion.getAttribute("csrfToken")
        );
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        if (!esAdministrador(request)) {
            response.sendError(403);
            return;
        }

        prepararToken(request);

        String accion = request.getParameter("accion");
        if (accion == null) accion = "estadisticas";

        List<Usuario> todos = usuarioDAO.listarUsuarios();
        List<Usuario> medicos = new ArrayList<>();
        List<Usuario> pacientes = new ArrayList<>();

        int pendientes = 0;
        int aprobados = 0;

        for (Usuario usuario : todos) {
            String rol = usuario.getTipoUsuario();

            if ("Medico".equalsIgnoreCase(rol)
                    || "MedicoPendiente".equalsIgnoreCase(rol)) {
                medicos.add(usuario);

                if ("MedicoPendiente".equalsIgnoreCase(rol)) {
                    pendientes++;
                } else {
                    aprobados++;
                }
            }

            if ("Paciente".equalsIgnoreCase(rol)) {
                pacientes.add(usuario);
            }
        }

        request.setAttribute("medicos", medicos);
        request.setAttribute("pacientes", pacientes);
        request.setAttribute("totalUsuarios", todos.size());
        request.setAttribute("totalMedicos", aprobados);
        request.setAttribute("medicosPendientes", pendientes);
        request.setAttribute("totalPacientes", pacientes.size());

        HttpSession sesion = request.getSession(false);
        int segundos = sesion.getMaxInactiveInterval();
        request.setAttribute("minutosSesion", segundos / 60);

        String pagina;

        switch (accion) {
            case "medicos":
                pagina = "/admin-medicos.jsp";
                break;
            case "pacientes":
                pagina = "/admin-pacientes.jsp";
                break;
            case "estadisticas":
                pagina = "/admin-estadisticas.jsp";
                break;
            case "configuracion":
                pagina = "/admin-configuracion.jsp";
                break;
            default:
                response.sendError(400, "Modulo administrativo no valido.");
                return;
        }

        request.getRequestDispatcher(pagina).forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        if (!esAdministrador(request)) {
            response.sendError(403);
            return;
        }

        HttpSession sesion = request.getSession(false);
        String tokenSesion = sesion == null
                ? null : (String) sesion.getAttribute("csrfToken");
        String tokenRecibido = request.getParameter("csrfToken");

        if (tokenSesion == null
                || tokenRecibido == null
                || !tokenSesion.equals(tokenRecibido)) {
            response.sendError(403, "Solicitud de seguridad no valida.");
            return;
        }

        if (!"aprobar".equals(request.getParameter("accion"))) {
            response.sendError(400, "Accion no valida.");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (Exception e) {
            response.sendError(400, "Identificador no valido.");
            return;
        }

        Usuario encontrado = null;

        for (Usuario usuario : usuarioDAO.listarUsuarios()) {
            if (usuario.getId() == id) {
                encontrado = usuario;
                break;
            }
        }

        if (encontrado == null
                || !"MedicoPendiente".equalsIgnoreCase(
                    encontrado.getTipoUsuario()
                )) {
            response.sendError(400, "No se encontro un medico pendiente.");
            return;
        }

        encontrado.setTipoUsuario("Medico");

        if (usuarioDAO.actualizarUsuario(encontrado)) {
            response.sendRedirect(
                request.getContextPath()
                + "/admin?accion=medicos&resultado=aprobado"
            );
        } else {
            response.sendError(500, "No se pudo aprobar el medico.");
        }
    }
}
