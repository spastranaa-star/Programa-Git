<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    jakarta.servlet.http.HttpSession sesion = request.getSession(false);

    if (sesion == null || sesion.getAttribute("usuarioId") == null || sesion.getAttribute("usuarioTipo") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String rol = String.valueOf(sesion.getAttribute("usuarioTipo"));

    if ("Administrador".equalsIgnoreCase(rol)) {
        response.sendRedirect(request.getContextPath() + "/administrador.jsp");
        return;
    }

    if ("Medico".equalsIgnoreCase(rol)) {
        response.sendRedirect(request.getContextPath() + "/medico.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Menú principal</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/comfey.css">

</head>


<body class="comfey-dashboard-body">

<header class="comfey-dashboard-header">

    <div class="comfey-dashboard-brand">

        <img
            src="${pageContext.request.contextPath}/img/logo-comfey.png"
            alt="Logo COMFEY"
        >

        <div>

            <h1>COMFEY</h1>

            <p>Tu asistente médico virtual</p>

        </div>

    </div>

</header>


<main class="comfey-dashboard">

    <section class="comfey-dashboard-bienvenida">

        <h2>¡Bienvenido a COMFEY!</h2>

        <p>
            Selecciona una opción para continuar.
            Recuerda que COMFEY brinda orientación general
            y no reemplaza la atención de un profesional de la salud.
        </p>

    </section>


    <section class="comfey-dashboard-grid">


        <a
            class="comfey-menu-card"
            href="${pageContext.request.contextPath}/chat.jsp"
        >

            <div class="comfey-menu-icono">💬</div>

            <h3>Asistente Médico</h3>

            <p>
                Consulta síntomas y recibe orientación general.
            </p>

        </a>



        <a
            class="comfey-menu-card"
            href="${pageContext.request.contextPath}/historial"
        >

            <div class="comfey-menu-icono">📋</div>

            <h3>Historial</h3>

            <p>
                Consulta el historial de tus conversaciones.
            </p>

        </a>



        <a
            class="comfey-menu-card"
            href="#"
        >

            <div class="comfey-menu-icono">👤</div>

            <h3>Mi perfil</h3>

            <p>
                Consulta y actualiza tu información personal.
            </p>

        </a>



        <a
            class="comfey-menu-card"
            href="#"
        >

            <div class="comfey-menu-icono">📅</div>

            <h3>Citas médicas</h3>

            <p>
                Gestiona tus citas médicas programadas.
            </p>

        </a>



        <a
            class="comfey-menu-card"
            href="#"
        >

            <div class="comfey-menu-icono">🚨</div>

            <h3>Emergencias</h3>

            <p>
                Consulta información importante y líneas de emergencia.
            </p>

        </a>



        <a
            class="comfey-menu-card"
            href="#"
        >

            <div class="comfey-menu-icono">ℹ️</div>

            <h3>Información de salud</h3>

            <p>
                Encuentra consejos y recomendaciones generales.
            </p>

        </a>


    </section>


    <section class="comfey-dashboard-salir">
        <form action="${pageContext.request.contextPath}/logout" method="post">
        <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
            <button type="submit" class="btn btn-secondary">
                Cerrar sesión
            </button>
        </form>
    </section>

</main>


</body>
</html>
