package servlet;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String tokenSesion = (String) sesion.getAttribute("csrfToken");
        String tokenRecibido = request.getParameter("csrfToken");

        if (tokenSesion == null || tokenRecibido == null
                || !MessageDigest.isEqual(
                    tokenSesion.getBytes(StandardCharsets.UTF_8),
                    tokenRecibido.getBytes(StandardCharsets.UTF_8))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Solicitud no válida. Actualiza la página e inténtalo de nuevo.");
            return;
        }

        sesion.invalidate();

        response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}
