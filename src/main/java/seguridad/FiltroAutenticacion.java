package seguridad;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {
    "*.jsp",
    "/chat",
    "/historial",
    "/usuarios",
    "/admin"
})
public class FiltroAutenticacion implements Filter {

    @Override
    public void doFilter(
            jakarta.servlet.ServletRequest solicitud,
            jakarta.servlet.ServletResponse respuesta,
            FilterChain cadena)
            throws IOException, ServletException {

        HttpServletRequest request =
                (HttpServletRequest) solicitud;
        HttpServletResponse response =
                (HttpServletResponse) respuesta;

        String ruta = request.getServletPath();
        String metodo = request.getMethod();

        boolean paginaPublica =
                "/index.jsp".equals(ruta)
                || "/login.jsp".equals(ruta)
                || "/error.jsp".equals(ruta);

        boolean registroOLogin =
                "/usuarios".equals(ruta)
                && "POST".equalsIgnoreCase(metodo)
                && ("guardar".equals(request.getParameter("accion"))
                    || "login".equals(request.getParameter("accion")));

        if (paginaPublica || registroOLogin) {
            cadena.doFilter(request, response);
            return;
        }

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuarioId") == null
                || sesion.getAttribute("usuarioTipo") == null) {
            response.sendError(
                HttpServletResponse.SC_UNAUTHORIZED,
                "Debes iniciar sesión para acceder."
            );
            return;
        }

        String rol = String.valueOf(
            sesion.getAttribute("usuarioTipo")
        );

        boolean autorizado = false;

        if ("/administrador.jsp".equals(ruta)
                || "/listar.jsp".equals(ruta)
                || "/editar.jsp".equals(ruta)
                || "/admin-medicos.jsp".equals(ruta)
                || "/admin-pacientes.jsp".equals(ruta)
                || "/admin-estadisticas.jsp".equals(ruta)
                || "/admin-configuracion.jsp".equals(ruta)
                || "/usuarios".equals(ruta)
                || "/admin".equals(ruta)) {

            autorizado = "Administrador".equalsIgnoreCase(rol);

        } else if ("/medico.jsp".equals(ruta)) {

            autorizado = "Medico".equalsIgnoreCase(rol);

        } else if ("/panel-paciente.jsp".equals(ruta)
                || "/chat.jsp".equals(ruta)
                || "/historial.jsp".equals(ruta)
                || "/chat".equals(ruta)
                || "/historial".equals(ruta)) {

            autorizado = "Paciente".equalsIgnoreCase(rol);

        } else if ("/dashboard.jsp".equals(ruta)) {

            autorizado =
                    "Paciente".equalsIgnoreCase(rol)
                    || "Medico".equalsIgnoreCase(rol)
                    || "Administrador".equalsIgnoreCase(rol);
        }

        if (!autorizado) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "No tienes permisos para acceder a este recurso."
            );
            return;
        }

        cadena.doFilter(request, response);
    }
}
