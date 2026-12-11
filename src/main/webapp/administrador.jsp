<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>COMFEY - Administración</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">
</head>
<body class="comfey-panel-body">

<header class="comfey-panel-header">
    <div class="comfey-panel-marca">
        <img src="${pageContext.request.contextPath}/img/logo-comfey.png" alt="Logo COMFEY">
        <div>
            <h1>COMFEY</h1>
            <p>Administración del sistema</p>
        </div>
    </div>
    <form action="${pageContext.request.contextPath}/logout" method="post">
        <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
        <button type="submit" class="comfey-btn-salir">🚪 Salir</button>
    </form>
</header>

<main class="comfey-panel-principal">
    <section class="comfey-panel-bienvenida">
        <span class="comfey-rol-badge">⚙️ ADMINISTRACIÓN</span>
        <h2>Panel del Administrador</h2>
        <p>Gestiona los usuarios, los profesionales y la información general de COMFEY.</p>
    </section>

    <section class="comfey-panel-opciones">

        <a href="${pageContext.request.contextPath}/usuarios?accion=listar" class="comfey-opcion-card">
            <div class="comfey-opcion-icono">👥</div>
            <h2>Gestionar usuarios</h2>
            <p>Consulta, edita y administra los usuarios registrados.</p>
            <span class="comfey-card-arrow">→</span>
        </a>

        <a href="${pageContext.request.contextPath}/index.jsp" class="comfey-opcion-card">
            <div class="comfey-opcion-icono">➕</div>
            <h2>Registrar usuario</h2>
            <p>Registra nuevos pacientes y profesionales.</p>
            <span class="comfey-card-arrow">→</span>
        </a>

        <a href="${pageContext.request.contextPath}/admin?accion=medicos" class="comfey-opcion-card">
            <div class="comfey-opcion-icono">🩺</div>
            <h2>Gestionar médicos</h2>
            <p>Consulta médicos registrados y aprueba solicitudes pendientes.</p>
            <span class="comfey-card-arrow">→</span>
        </a>

        <a href="${pageContext.request.contextPath}/admin?accion=pacientes" class="comfey-opcion-card">
            <div class="comfey-opcion-icono">👤</div>
            <h2>Gestionar pacientes</h2>
            <p>Consulta las cuentas registradas como pacientes.</p>
            <span class="comfey-card-arrow">→</span>
        </a>

        <a href="${pageContext.request.contextPath}/admin?accion=estadisticas" class="comfey-opcion-card">
            <div class="comfey-opcion-icono">📊</div>
            <h2>Estadísticas</h2>
            <p>Consulta las cantidades reales de usuarios y profesionales.</p>
            <span class="comfey-card-arrow">→</span>
        </a>

        <a href="${pageContext.request.contextPath}/admin?accion=configuracion" class="comfey-opcion-card">
            <div class="comfey-opcion-icono">⚙️</div>
            <h2>Configuración</h2>
            <p>Consulta los parámetros generales de funcionamiento.</p>
            <span class="comfey-card-arrow">→</span>
        </a>

    </section>
</main>

<footer class="comfey-panel-footer">
    COMFEY · Administración del Sistema
</footer>
</body>
</html>
