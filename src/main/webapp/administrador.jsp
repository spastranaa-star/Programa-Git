<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">
<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Administración</title>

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
            <p>Administración del sistema</p>
        </div>

    </div>

    <a href="${pageContext.request.contextPath}/login.jsp"
       class="comfey-btn-salir">
        🚪 Salir
    </a>

</header>


<main class="comfey-panel-principal">

    <section class="comfey-panel-bienvenida">

        <span class="comfey-rol-badge">⚙️ ADMINISTRACIÓN</span>

        <h2>Panel del Administrador</h2>

        <p>
            Gestiona los usuarios, supervisa la información del sistema
            y administra las funciones principales de COMFEY.
        </p>

    </section>


    <section class="comfey-panel-opciones">


        <a href="${pageContext.request.contextPath}/usuarios?accion=listar"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">👥</div>

            <h2>Gestionar usuarios</h2>

            <p>
                Consulta, edita y administra los usuarios registrados.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="${pageContext.request.contextPath}/index.jsp"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">➕</div>

            <h2>Registrar usuario</h2>

            <p>
                Registra nuevos usuarios en la plataforma.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#medicos"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">🩺</div>

            <h2>Gestionar médicos</h2>

            <p>
                Administra los profesionales registrados en COMFEY.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#pacientes"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">👤</div>

            <h2>Gestionar pacientes</h2>

            <p>
                Consulta y administra los usuarios pacientes.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#estadisticas"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">📊</div>

            <h2>Estadísticas</h2>

            <p>
                Consulta información general del sistema.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


        <a href="#configuracion"
           class="comfey-opcion-card">

            <div class="comfey-opcion-icono">⚙️</div>

            <h2>Configuración</h2>

            <p>
                Administra las configuraciones generales de COMFEY.
            </p>

            <span class="comfey-card-arrow">→</span>
        </a>


    </section>

</main>


<footer class="comfey-panel-footer">
    COMFEY · Administración del Sistema
</footer>

</body>
</html>
