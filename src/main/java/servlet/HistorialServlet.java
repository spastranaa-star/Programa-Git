package servlet;

import dao.ConsultaDAO;
import modelo.Consulta;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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

        String idParametro = request.getParameter("idUsuario");

        if (idParametro == null || idParametro.isBlank()) {
            response.sendRedirect(
                    request.getContextPath() + "/panel-paciente.jsp"
            );
            return;
        }

        int idUsuario = Integer.parseInt(idParametro);

        List<Consulta> consultas =
                consultaDAO.listarPorUsuario(idUsuario);

        request.setAttribute("consultas", consultas);
        request.setAttribute("idUsuario", idUsuario);

        request.getRequestDispatcher("/historial.jsp")
                .forward(request, response);
    }
}
