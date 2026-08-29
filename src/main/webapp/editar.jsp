<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Usuario" %>

<%
    Usuario usuario = (Usuario) request.getAttribute("usuario");
%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Editar usuario</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">


</head>

<body>

<div class="comfey-contenedor">
    <div class="comfey-header" style="border-radius:14px 14px 0 0; margin:-30px -30px 20px -30px;">
        <img src="${pageContext.request.contextPath}/img/logo-comfey.png" alt="Logo COMFEY" style="height:40px;">
    </div>

    <h1>Editar usuario</h1>

    <form
        action="${pageContext.request.contextPath}/usuarios"
        method="post">

        <!-- Identificador del usuario -->

        <input
            type="hidden"
            name="accion"
            value="actualizar">

        <input
            type="hidden"
            name="id"
            value="<%= usuario.getId() %>">


        <label for="nombre">
            Nombre completo:
        </label>

        <input
            type="text"
            id="nombre"
            name="nombre"
            value="<%= usuario.getNombre() %>"
            required
            maxlength="100">


        <label for="correo">
            Correo electrónico:
        </label>

        <input
            type="email"
            id="correo"
            name="correo"
            value="<%= usuario.getCorreo() %>"
            required
            maxlength="150">


        <label for="contrasena">
            Contraseña:
        </label>

        <input
            type="password"
            id="contrasena"
            name="contrasena"
            value="<%= usuario.getContrasena() %>"
            required
            maxlength="255">


        <label for="tipoUsuario">
            Tipo de usuario:
        </label>

        <select
            id="tipoUsuario"
            name="tipoUsuario"
            required>

            <option
                value="Paciente"
                <%= "Paciente".equals(usuario.getTipoUsuario())
                    ? "selected" : "" %>>
                Paciente
            </option>

            <option
                value="Medico"
                <%= "Medico".equals(usuario.getTipoUsuario())
                    ? "selected" : "" %>>
                Médico
            </option>

            <option
                value="Administrador"
                <%= "Administrador".equals(usuario.getTipoUsuario())
                    ? "selected" : "" %>>
                Administrador
            </option>

        </select>


        <button
            type="submit"
            class="btn btn-primary">

            Actualizar usuario

        </button>

    </form>


    <a
        class="btn btn-secondary btn-link"
        href="${pageContext.request.contextPath}/usuarios?accion=listar">

        Volver al listado

    </a>

</div>

</body>

</html>