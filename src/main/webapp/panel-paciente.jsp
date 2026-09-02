<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
String idUsuario = request.getParameter("idUsuario");
if (idUsuario == null || idUsuario.isBlank()) idUsuario = "0";
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Panel del Paciente</title>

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
            <p>Tu asistente médico virtual</p>
        </div>

    </div>

    <a href="${pageContext.request.contextPath}/login.jsp"
       class="comfey-btn-salir">
        🚪 Salir
    </a>
</header>


<main class="comfey-panel-principal">

    <section class="comfey-panel-bienvenida">
        <span class="comfey-rol-badge">👤 ÁREA DEL PACIENTE</span>

        <h2>¡Hola! Bienvenido a COMFEY</h2>

        <p>
            Aquí puedes acceder a las herramientas disponibles para
            consultar información, comunicarte con el asistente y
            gestionar tu información.
        </p>
    </section>


    <section class="comfey-panel-opciones">

        <a href="${pageContext.request.contextPath}/chat.jsp?idUsuario=<%= idUsuario %>"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">💬</div>

            <h2>Asistente Médico</h2>

            <p>
                Consulta síntomas y recibe orientación general.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="${pageContext.request.contextPath}/historial?idUsuario=<%= idUsuario %>" class="comfey-opcion-card">

            <div class="comfey-opcion-icono">📋</div>

            <h2>Mi historial</h2>

            <p>
                Consulta tus conversaciones y consultas anteriores.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#perfil" class="comfey-opcion-card">

            <div class="comfey-opcion-icono">👤</div>

            <h2>Mi perfil</h2>

            <p>
                Consulta y administra tu información personal.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#citas" class="comfey-opcion-card">

            <div class="comfey-opcion-icono">📅</div>

            <h2>Citas médicas</h2>

            <p>
                Consulta y gestiona tus próximas citas.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#emergencias" class="comfey-opcion-card">

            <div class="comfey-opcion-icono">🚨</div>

            <h2>Emergencias</h2>

            <p>
                Accede rápidamente a información importante.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#salud" class="comfey-opcion-card">

            <div class="comfey-opcion-icono">❤️</div>

            <h2>Información de salud</h2>

            <p>
                Encuentra recomendaciones generales de bienestar.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>

    </section>

</main>


<footer class="comfey-panel-footer">
    COMFEY · Asistente Médico Virtual
</footer>

</body>
</html>
