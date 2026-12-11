<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>COMFEY - Panel Médico</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/comfey.css">

    <style>
        .comfey-modulo-activo {
            opacity: 0.78;
            cursor: default;
        }

        .comfey-estado {
            display: inline-block;
            margin-top: 12px;
            padding: 5px 10px;
            border-radius: 6px;
            background: #eef0f2;
            color: #454b52;
            font-size: 0.85rem;
            font-weight: bold;
        }

        .comfey-aviso-panel {
            margin: 20px 0;
            padding: 16px;
            border-radius: 9px;
            background: #eef5fb;
            border: 1px solid #cbddeb;
            line-height: 1.6;
        }
    </style>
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

    <form action="${pageContext.request.contextPath}/logout" method="post">
        <input type="hidden" name="csrfToken"
               value="${sessionScope.csrfToken}">
        <button type="submit" class="comfey-btn-salir">
            🚪 Salir
        </button>
    </form>
</header>

<main class="comfey-panel-principal">

    <section class="comfey-panel-bienvenida">
        <span class="comfey-rol-badge">🩺 ÁREA PROFESIONAL</span>

        <h2>Panel del Médico</h2>

        <p>
            Bienvenido al área profesional de COMFEY.
            Desde aquí podrás acceder a las herramientas médicas
            que estén habilitadas para tu cuenta.
        </p>
    </section>

    <div class="comfey-aviso-panel">
        <strong>Información importante:</strong>
    </div>

    <section class="comfey-panel-opciones">

        <div class="comfey-opcion-card comfey-modulo-activo">
            <div class="comfey-opcion-icono">👥</div>
            <h2>Mis pacientes</h2>
            <p><a href="${pageContext.request.contextPath}/modulos?v=pacientes">Abrir mis pacientes</a></p>
            <p>
                Consulta únicamente los pacientes
                asignados al profesional con autorización.
            </p>
            
        </div>

        <div class="comfey-opcion-card comfey-modulo-activo">
            <div class="comfey-opcion-icono">📄</div>
            <h2>Información clínica</h2>
            <p><a href="${pageContext.request.contextPath}/modulos?v=observaciones">Consultar información clínica</a></p>
            <p>
                Consulta información clínica autorizada
 y protegida de los pacientes.
            </p>
            
        </div>

        <div class="comfey-opcion-card comfey-modulo-activo">
            <div class="comfey-opcion-icono">💬</div>
            <h2>Consultas realizadas</h2>
            <p><a href="${pageContext.request.contextPath}/modulos?v=consultas">Ver consultas realizadas</a></p>
            <p>
                Consulta las observaciones de las consultas profesionales
                Consulta el registro de consultas y observaciones autorizadas.
            </p>
            
        </div>

        <div class="comfey-opcion-card comfey-modulo-activo">
            <div class="comfey-opcion-icono">🩺</div>
            <h2>Seguimiento médico</h2>
            <p><a href="${pageContext.request.contextPath}/modulos?v=seguimiento">Abrir seguimiento médico</a></p>
            <p>
                Registra y consulta el seguimiento
                de pacientes autorizados.
            </p>
            
        </div>

        <div class="comfey-opcion-card comfey-modulo-activo">
            <div class="comfey-opcion-icono">🔔</div>
            <h2>Notificaciones</h2>
            <p><a href="${pageContext.request.contextPath}/modulos?v=notificaciones">Ver notificaciones</a></p>
            <p>
                Consulta los avisos y novedades
                Consulta las notificaciones recibidas en tu cuenta.
            </p>
            
        </div>

        <div class="comfey-opcion-card comfey-modulo-activo">
            <div class="comfey-opcion-icono">📊</div>
            <h2>Resumen profesional</h2>
            <p><a href="${pageContext.request.contextPath}/modulos?v=resumen">Ver resumen profesional</a></p>
            <p>
                Presenta estadísticas de actividad
                Consulta las estadísticas de citas y seguimientos registrados.
            </p>
            
        </div>

    </section>
</main>

<footer class="comfey-panel-footer">
    COMFEY · Área Profesional
</footer>

</body>
</html>
