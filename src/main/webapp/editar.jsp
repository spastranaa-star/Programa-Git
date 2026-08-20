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

    <style>

        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f8;
            margin: 0;
            padding: 0;
        }

        .contenedor {

            width: 90%;
            max-width: 500px;

            margin: 50px auto;

            background-color: white;

            padding: 30px;

            border-radius: 10px;

            box-shadow: 0 4px 10px rgba(0,0,0,0.15);
        }

        h1 {
            text-align: center;
            margin-bottom: 25px;
        }

        label {

            display: block;

            margin-top: 15px;

            font-weight: bold;
        }

        input,
        select {

            width: 100%;

            padding: 10px;

            margin-top: 6px;

            box-sizing: border-box;

            border: 1px solid #ccc;

            border-radius: 5px;
        }

        button {

            width: 100%;

            margin-top: 25px;

            padding: 12px;

            border: none;

            border-radius: 5px;

            cursor: pointer;

            font-size: 16px;
        }

        .btn-actualizar {

            background-color: #333;

            color: white;
        }

        .btn-volver {

            display: block;

            margin-top: 15px;

            padding: 12px;

            text-align: center;

            background-color: #ddd;

            color: #222;

            text-decoration: none;

            border-radius: 5px;
        }

    </style>

</head>

<body>

<div class="contenedor">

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
            class="btn-actualizar">

            Actualizar usuario

        </button>

    </form>


    <a
        class="btn-volver"
        href="${pageContext.request.contextPath}/usuarios?accion=listar">

        Volver al listado

    </a>

</div>

</body>

</html>