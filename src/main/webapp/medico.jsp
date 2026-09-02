<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">
<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Panel Médico</title>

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
            <p>Plataforma de apoyo médico</p>
        </div>

    </div>

    <a href="${pageContext.request.contextPath}/login.jsp"
       class="comfey-btn-salir">
        🚪 Salir
    </a>

</header>


<main class="comfey-panel-principal">

    <section class="comfey-panel-bienvenida">

        <span class="comfey-rol-badge">🩺 ÁREA PROFESIONAL</span>

        <h2>Panel del Médico</h2>

        <p>
            Accede a las herramientas disponibles para el seguimiento,
            consulta y acompañamiento de los pacientes registrados
            en la plataforma COMFEY.
        </p>

    </section>


    <section class="comfey-panel-opciones">


        <a href="${pageContext.request.contextPath}/usuarios?accion=listar"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">👥</div>

            <h2>Mis pacientes</h2>

            <p>
                Consulta los pacientes y usuarios registrados.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="${pageContext.request.contextPath}/usuarios?accion=listar"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">📄</div>

            <h2>Información clínica</h2>

            <p>
                Consulta la información disponible de los pacientes.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="${pageContext.request.contextPath}/usuarios?accion=listar"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">💬</div>

            <h2>Consultas realizadas</h2>

            <p>
                Revisa las consultas registradas en COMFEY.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="${pageContext.request.contextPath}/usuarios?accion=listar"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">🩺</div>

            <h2>Seguimiento médico</h2>

            <p>
                Realiza seguimiento general a tus pacientes.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#notificaciones"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">🔔</div>

            <h2>Notificaciones</h2>

            <p>
                Consulta novedades y alertas de la plataforma.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#informacion"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">📊</div>

            <h2>Resumen</h2>

            <p>
                Visualiza información general de tu actividad.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


    </section>

</main>


<footer class="comfey-panel-footer">
    COMFEY · Área Profesional
</footer>

</body>
</html>
