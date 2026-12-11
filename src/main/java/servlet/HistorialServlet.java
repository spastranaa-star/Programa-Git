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
import java.util.List;

@WebServlet("/historial")
public class HistorialServlet extends HttpServlet {

    private ConsultaDAO consultaDAO;

    @Override
    public void init() throws ServletException {
        consultaDAO = new ConsultaDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null || sesion.getAttribute("usuarioId") == null) {
            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Debes iniciar sesión para consultar tu historial."
            );
            return;
        }

        int idUsuario;

        try {
            idUsuario = Integer.parseInt(
                    String.valueOf(sesion.getAttribute("usuarioId"))
            );
        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "La sesión no es válida."
            );
            return;
        }

        List<Consulta> consultas =
                consultaDAO.listarPorUsuario(idUsuario);

        request.setAttribute("consultas", consultas);
        request.setAttribute("idUsuario", idUsuario);

        request.getRequestDispatcher("/historial.jsp")
                .forward(request, response);
    }
}
