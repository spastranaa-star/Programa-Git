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

        try {

            int idUsuario = Integer.parseInt(
                    request.getParameter("idUsuario")
            );

            String mensaje = request.getParameter("mensaje");

            String respuesta = generarRespuesta(mensaje);

            Consulta consulta = new Consulta(
                    idUsuario,
                    mensaje,
                    respuesta
            );

            consultaDAO.guardarConsulta(consulta);

            try (PrintWriter salida = response.getWriter()) {

                salida.write(
                        "{\"respuesta\":\""
                                + escaparJson(respuesta)
                                + "\"}"
                );
            }

        } catch (Exception e) {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
            );

            try (PrintWriter salida = response.getWriter()) {

                salida.write(
                        "{\"respuesta\":\"Ocurrió un problema al procesar tu consulta.\"}"
                );
            }
        }
    }

    private String generarRespuesta(String mensaje) {

        if (mensaje == null || mensaje.isBlank()) {

            return "Hola, soy COMFEY. Cuéntame qué síntomas o molestias estás presentando y trataré de orientarte.";
        }

        String texto = mensaje.toLowerCase().trim();

        // SALUDOS

        if (texto.contains("hola")
                || texto.contains("buenas")
                || texto.contains("buenos días")
                || texto.contains("buenas tardes")
                || texto.contains("buenas noches")) {

            return "¡Hola! Soy COMFEY, tu asistente médico virtual. Cuéntame qué síntomas o molestias estás presentando y te brindaré orientación general.";
        }

        // FIEBRE

        if (texto.contains("fiebre")
                || texto.contains("temperatura")) {

            return "La fiebre puede estar relacionada con una infección u otra condición. Procura mantenerte hidratado y controlar tu temperatura. Si es alta, persistente o aparece junto con dificultad para respirar, confusión o empeoramiento importante, busca atención médica.";
        }

        // DOLOR DE CABEZA

        if (texto.contains("dolor de cabeza")
                || texto.contains("cefalea")
                || texto.contains("migraña")) {

            return "El dolor de cabeza puede tener diferentes causas, como estrés, deshidratación, falta de descanso o migraña. Descansa, hidrátate y observa cómo evoluciona. Si aparece de forma súbita y muy intensa, o junto con alteraciones neurológicas, busca atención médica.";
        }

        // TOS Y RESPIRACIÓN

        if (texto.contains("tos")
                || texto.contains("dificultad para respirar")
                || texto.contains("me falta el aire")
                || texto.contains("ahogo")) {

            return "Los síntomas respiratorios pueden tener diferentes causas, como infecciones, alergias o irritación. Mantente hidratado y observa la evolución. Si tienes dificultad importante para respirar, dolor intenso en el pecho o empeoras rápidamente, busca atención médica de urgencia.";
        }

        // GARGANTA

        if (texto.contains("garganta")
                || texto.contains("dolor al tragar")) {

            return "El dolor o irritación de garganta puede relacionarse con infecciones o irritación. Mantente hidratado y observa la evolución de los síntomas. Si tienes dificultad para respirar o tragar, busca atención médica.";
        }

        // DOLOR ABDOMINAL

        if (texto.contains("dolor abdominal")
                || texto.contains("dolor de estómago")
                || texto.contains("estomago")
                || texto.contains("barriga")) {

            return "El dolor abdominal puede tener muchas causas. Procura identificar cuándo comenzó, dónde se localiza y si existen otros síntomas. Si el dolor es intenso, persistente o empeora rápidamente, busca atención médica.";
        }

        // NÁUSEAS Y VÓMITO

        if (texto.contains("náusea")
                || texto.contains("nausea")
                || texto.contains("vomito")
                || texto.contains("vómito")) {

            return "Las náuseas o vómitos pueden tener diferentes causas. Procura mantener una buena hidratación tomando líquidos en pequeñas cantidades. Si los vómitos son persistentes, hay signos de deshidratación o dolor intenso, consulta a un profesional de salud.";
        }

        // DIARREA

        if (texto.contains("diarrea")) {

            return "La diarrea puede provocar deshidratación, por lo que es importante consumir líquidos. Observa la duración y la intensidad de los síntomas. Si es persistente, hay sangre o presentas signos importantes de deshidratación, busca atención médica.";
        }

        // RESFRIADO

        if (texto.contains("gripa")
                || texto.contains("gripe")
                || texto.contains("resfriado")
                || texto.contains("congestión")
                || texto.contains("congestion")) {

            return "Los síntomas similares a una gripe o resfriado pueden incluir congestión, tos, malestar general y dolor de garganta. Descansa, mantente hidratado y observa la evolución. Si los síntomas empeoran considerablemente, consulta a un profesional.";
        }

        // DOLOR EN EL PECHO

        if (texto.contains("dolor en el pecho")
                || texto.contains("dolor pecho")
                || texto.contains("presión en el pecho")
                || texto.contains("presion en el pecho")) {

            return "El dolor o presión en el pecho puede tener diferentes causas y requiere atención especial. Si es intenso, aparece repentinamente o está acompañado de dificultad para respirar, mareo o sudoración intensa, busca atención médica de urgencia.";
        }

        // MAREO

        if (texto.contains("mareo")
                || texto.contains("mareado")
                || texto.contains("mareada")
                || texto.contains("desmayo")) {

            return "El mareo puede estar relacionado con diferentes causas, como deshidratación, cambios de presión o falta de alimentación. Si es intenso, recurrente o ocurre junto con desmayo u otros síntomas importantes, consulta a un profesional de salud.";
        }

        // CANSANCIO

        if (texto.contains("cansancio")
                || texto.contains("cansado")
                || texto.contains("fatiga")
                || texto.contains("debilidad")) {

            return "El cansancio puede relacionarse con falta de descanso, estrés u otras causas. Procura descansar e hidratarte. Si la fatiga es intensa o persistente, es recomendable consultar a un profesional de salud.";
        }

        // AGRADECIMIENTO

        if (texto.contains("gracias")) {

            return "¡Con mucho gusto! Recuerda que COMFEY brinda orientación general y no reemplaza la valoración de un médico o profesional de salud.";
        }

        // DESPEDIDA

        if (texto.contains("adiós")
                || texto.contains("adios")
                || texto.contains("chao")
                || texto.contains("hasta luego")) {

            return "¡Hasta luego! Cuida tu salud y recuerda que puedes volver a COMFEY cuando necesites orientación general.";
        }

        // RESPUESTA GENERAL

        return "Gracias por contarme lo que estás sintiendo. Para poder orientarte mejor, puedes describirme tus síntomas con más detalle, por ejemplo: cuándo comenzaron, qué parte del cuerpo te duele y si tienes otros síntomas. Recuerda que COMFEY ofrece orientación general y no reemplaza una consulta médica profesional.";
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
