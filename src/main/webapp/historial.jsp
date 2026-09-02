<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Consulta" %>

<%
    List<Consulta> consultas =
            (List<Consulta>) request.getAttribute("consultas");

    Object idObjeto = request.getAttribute("idUsuario");
    String idUsuario =
            idObjeto != null ? idObjeto.toString() : "0";
%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Historial - COMFEY</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/comfey.css">

</head>

<body class="comfey-panel-body">

<header class="comfey-panel-header">

    <div class="comfey-panel-marca">

        <img src="${pageContext.request.contextPath}/img/logo-comfey.png"
             alt="Logo COMFEY">

        <div>
            <h1>COMFEY</h1>
            <p>Historial de conversaciones</p>
        </div>

    </div>

    <a href="${pageContext.request.contextPath}/panel-paciente.jsp?idUsuario=<%= idUsuario %>"
       class="comfey-btn-salir">

        ← Volver

    </a>

</header>


<main class="comfey-panel-principal">

    <section class="comfey-panel-bienvenida">

        <span class="comfey-rol-badge">
            📋 HISTORIAL
        </span>

        <h2>Mis conversaciones</h2>

        <p>
            Aquí puedes consultar las conversaciones realizadas
            con el asistente médico COMFEY.
        </p>

    </section>


    <section class="comfey-historial-lista">

<%
    if (consultas == null || consultas.isEmpty()) {
%>

        <div class="comfey-historial-vacio">

            <div class="comfey-historial-icono">
                💬
            </div>

            <h2>Aún no tienes conversaciones</h2>

            <p>
                Cuando hables con COMFEY, tus consultas aparecerán aquí.
            </p>

            <a href="${pageContext.request.contextPath}/chat.jsp?idUsuario=<%= idUsuario %>"
               class="comfey-historial-boton">

                Hablar con COMFEY

            </a>

        </div>

<%
    } else {

        for (Consulta consulta : consultas) {
%>

        <article class="comfey-historial-card">

            <div class="comfey-historial-fecha">

                📅 <%= consulta.getFecha() != null
                        ? consulta.getFecha().toString().replace("T", " ")
                        : "Consulta registrada" %>

            </div>


            <div class="comfey-historial-mensaje usuario">

                <strong>👤 Tú</strong>

                <p>
                    <%= consulta.getMensajeUsuario() %>
                </p>

            </div>


            <div class="comfey-historial-mensaje asistente">

                <strong>🤖 COMFEY</strong>

                <p>
                    <%= consulta.getRespuestaAsistente() %>
                </p>

            </div>

        </article>

<%
        }
    }
%>

    </section>

</main>


<footer class="comfey-panel-footer">

    COMFEY · Tu historial de consultas

</footer>

</body>
</html>
