<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta
        name="viewport"
        content="width=device-width, initial-scale=1.0"
    >

    <title>Iniciar sesión - Asistente Médico COMFEY</title>

    <link
        rel="stylesheet"
        href="${pageContext.request.contextPath}/css/comfey.css"
    >

</head>


<body>

    <div class="comfey-contenedor">


        <div
            class="comfey-header"
            style="
                border-radius:14px 14px 0 0;
                margin:-30px -30px 20px -30px;
            "
        >

            <img
                class="comfey-login-logo"
                src="${pageContext.request.contextPath}/img/logo-comfey.png"
                alt="Logo COMFEY"
            >

        </div>


        <h2>Iniciar sesión</h2>


        <form
            action="${pageContext.request.contextPath}/usuarios"
            method="post"
        >

            <input
                type="hidden"
                name="accion"
                value="login"
            >


            <label for="correo">

                Correo:

            </label>


            <input
                type="email"
                id="correo"
                name="correo"
                required
            >


            <label for="contrasena">

                Contraseña:

            </label>


            <input
                type="password"
                id="contrasena"
                name="contrasena"
                required
            >


            <button
                type="submit"
                class="btn btn-primary"
            >

                Entrar

            </button>

        </form>


        <p class="comfey-enlace">

            ¿No tienes cuenta?

            <a
                href="${pageContext.request.contextPath}/index.jsp"
            >

                Regístrate aquí

            </a>

        </p>


    </div>

</body>

</html>
