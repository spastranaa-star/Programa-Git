package servlet;

import dao.ConsultaDAO;
import modelo.Consulta;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Controlador del chat del Asistente Medico Virtual.
 * Recibe el mensaje del usuario, genera una respuesta orientativa
 * y guarda la consulta en el historial.
 */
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

        int idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
        String mensaje = request.getParameter("mensaje");

        String respuesta = generarRespuesta(mensaje);

        Consulta consulta = new Consulta(idUsuario, mensaje, respuesta);
        consultaDAO.guardarConsulta(consulta);

        try (PrintWriter salida = response.getWriter()) {
            salida.write("{\"respuesta\": \"" + escaparJson(respuesta) + "\"}");
        }
    }

    private String generarRespuesta(String mensaje) {

        if (mensaje == null || mensaje.isBlank()) {
            return "Por favor cuentame que sintoma estas sintiendo.";
        }

        String texto = mensaje.toLowerCase();

        if (texto.contains("fiebre")) {
            return "La fiebre puede indicar una infeccion. Mide tu temperatura, hidratate bien y si supera los 38.5 grados o dura mas de 2 dias, consulta a un medico.";
        } else if (texto.contains("dolor de cabeza") || texto.contains("cefalea")) {
            return "El dolor de cabeza puede deberse a estres, deshidratacion o falta de sueno. Descansa e hidratate. Si es muy intenso o repentino, busca atencion medica.";
        } else if (texto.contains("tos")) {
            return "La tos puede ser por gripe, alergia o irritacion. Mantente hidratado. Si dura mas de una semana o hay dificultad para respirar, consulta a un medico.";
        } else if (texto.contains("dolor abdominal") || texto.contains("estomago")) {
            return "El dolor abdominal puede tener muchas causas. Evita comidas pesadas y observa si mejora. Si el dolor es fuerte o persistente, acude a un medico.";
        } else if (texto.contains("gracias")) {
            return "Con gusto. Recuerda que soy un asistente orientativo, no reemplazo a un medico.";
        } else {
            return "Gracias por contarme. Con base en lo que describes, te recomiendo mantenerte en observacion. Si el sintoma persiste o empeora, consulta a un profesional de la salud.";
        }
    }

    private String escaparJson(String texto) {
        return texto.replace("\"", "\\\"");
    }
} 
