package servlet;

import dao.ConsultaDAO;
import modelo.Consulta;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ConsultaDAO consultaDAO;

    @Override
    public void init() throws ServletException {
        consultaDAO = new ConsultaDAO();
        consultaDAO.crearTabla();
    }
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession sesion = request.getSession(false);

        if (sesion == null || sesion.getAttribute("usuarioId") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(
                    "{\"respuesta\":\"Debes iniciar sesión para continuar.\"}"
            );
            return;
        }

        int idUsuario;

        try {
            idUsuario = Integer.parseInt(
                    String.valueOf(sesion.getAttribute("usuarioId"))
            );
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(
                    "{\"respuesta\":\"La sesión no es válida.\"}"
            );
            return;
        }

        String mensaje = request.getParameter("mensaje");

        if (mensaje == null || mensaje.isBlank() || mensaje.length() > 1000) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("""
                    {"respuesta":"Escribe un mensaje válido de máximo 1000 caracteres."}
                    """);
            return;
        }

        try {
            String respuesta = generarRespuesta(mensaje);
            Consulta consulta = new Consulta(idUsuario, mensaje, respuesta);

            if (!consultaDAO.guardarConsulta(consulta)) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("""
                        {"respuesta":"No fue posible guardar tu consulta. Inténtalo nuevamente."}
                        """);
                return;
            }
            try (PrintWriter salida = response.getWriter()) {
                salida.write(
                        "{\"respuesta\":\""
                                + escaparJson(respuesta)
                                + "\"}"
                );
            }

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            try (PrintWriter salida = response.getWriter()) {
                salida.write(
                        "{\"respuesta\":\"Ocurrió un problema al procesar tu consulta.\"}"
                );
            }
        }
    }

    private String generarRespuesta(String mensaje) {
        return ConocimientoMedico.responder(mensaje);
    }

    private String escaparJson(String texto) {

        if (texto == null) {
            return "";
        }

        return texto
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }
}
