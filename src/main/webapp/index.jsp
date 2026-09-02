<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta
        name="viewport"
        content="width=device-width, initial-scale=1.0"
    >

    <title>COMFEY - Registro de usuario</title>

    <link
        rel="stylesheet"
        href="${pageContext.request.contextPath}/css/comfey.css"
    >

</head>


<body>

<main class="comfey-auth-page">

<div class="comfey-contenedor comfey-registro-contenedor">


    <!-- LOGO PRINCIPAL -->

    <div class="comfey-hero">

        <img
            src="${pageContext.request.contextPath}/img/logo-comfey.png"
            alt="Logo COMFEY"
            class="comfey-registro-logo"
        >

    </div>



    <!-- PRESENTACIÓN DE COMFEY -->

    <div class="comfey-presentacion">

        <img
            src="${pageContext.request.contextPath}/img/comfey-mascota-circulo.png"
            alt="Mascota COMFEY"
            class="comfey-presentacion-mascota"
        >


        <img
            src="${pageContext.request.contextPath}/img/comfey-tarjeta-descripcion.png"
            alt="Descripción de COMFEY"
            class="comfey-presentacion-descripcion"
        >

    </div>



    <div class="comfey-login-texto">

        <h1>Registro de usuario</h1>

        <p>

            Crea tu cuenta para comenzar a utilizar
            COMFEY, tu asistente médico virtual.

        </p>

    </div>



    <form
        action="${pageContext.request.contextPath}/usuarios"
        method="post"
    >

        <input
            type="hidden"
            name="accion"
            value="guardar"
        >


        <label for="nombre">

            Nombre completo

        </label>

        <input
            type="text"
            id="nombre"
            name="nombre"
            required
            maxlength="100"
            placeholder="Ingresa tu nombre completo"
        >



        <label for="correo">

            Correo electrónico

        </label>

        <input
            type="email"
            id="correo"
            name="correo"
            required
            maxlength="150"
            placeholder="ejemplo@correo.com"
        >



        <label for="contrasena">

            Contraseña

        </label>

        <input
            type="password"
            id="contrasena"
            name="contrasena"
            required
            maxlength="255"
            placeholder="Crea una contraseña"
        >



        <label for="tipoUsuario">

            Tipo de usuario

        </label>

        <select
            id="tipoUsuario"
            name="tipoUsuario"
            required
        >

            <option value="">

                Seleccione una opción

            </option>

            <option value="Paciente">

                Paciente

            </option>

            <option value="Medico">

                Médico

            </option>

            <option value="Administrador">

                Administrador

            </option>

        </select>



        <button
            type="submit"
            class="btn btn-primary"
        >

            Registrar usuario

        </button>

    </form>



    <div class="comfey-enlace">

        ¿Ya tienes una cuenta?

        <a
            href="${pageContext.request.contextPath}/login.jsp"
        >

            Inicia sesión aquí

        </a>

    </div>



    <form
        action="${pageContext.request.contextPath}/usuarios"
        method="get"
    >

        <input
            type="hidden"
            name="accion"
            value="listar"
        >

        <button
            type="submit"
            class="btn btn-secondary"
        >

            Ver usuarios registrados

        </button>

    </form>


</div>

</main>

</body>

</html>
