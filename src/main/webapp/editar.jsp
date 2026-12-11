<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Usuario" %>

<%!
    private String escaparHtml(String valor) {
        if (valor == null) return "";
        return valor.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("\047", "&#39;");
    }
%>

<%
    Usuario usuario = (Usuario) request.getAttribute("usuario");

    if (usuario == null) {
        response.sendError(404, "Usuario no encontrado");
        return;
    }

    int idSesion = ((Number) session.getAttribute("usuarioId")).intValue();
    boolean esMiCuenta = usuario.getId() == idSesion;
%>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Editar usuario</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/comfey.css">
</head>

<body>

<div class="comfey-contenedor">

    <div class="comfey-header"
         style="border-radius:14px 14px 0 0; margin:-30px -30px 20px -30px;">

        <img src="${pageContext.request.contextPath}/img/logo-comfey.png"
             alt="Logo COMFEY"
             style="height:40px;">
    </div>

    <h1>Editar usuario</h1>

    <form action="${pageContext.request.contextPath}/usuarios"
          method="post">

        <input type="hidden"
               name="accion"
               value="actualizar">

        <input type="hidden"
               name="id"
               value="<%= usuario.getId() %>">

          <input type="hidden"
                 name="csrfToken"
                 value="<%= String.valueOf(request.getAttribute("csrfToken")) %>">

        <label for="nombre">
            Nombre completo:
        </label>

        <input type="text"
               id="nombre"
               name="nombre"
                value="<%= escaparHtml(usuario.getNombre()) %>"
               required
               maxlength="100">

        <label for="correo">
            Correo electrónico:
        </label>

        <input type="email"
               id="correo"
               name="correo"
                value="<%= escaparHtml(usuario.getCorreo()) %>"
               required
               maxlength="150">

        <label for="contrasena">
            Nueva contraseña:
        </label>

        <input type="password"
               id="contrasena"
               name="contrasena"
               placeholder="Dejar vacío para conservar la contraseña"
               maxlength="255">

        <% if (esMiCuenta) { %>
            <label>Tipo de usuario:</label>
            <input type="hidden" name="tipoUsuario" value="Administrador">
            <p>Administrador (rol protegido de esta cuenta).</p>
        <% } else { %>
            <label for="tipoUsuario">Tipo de usuario:</label>
            <select id="tipoUsuario" name="tipoUsuario" required>
                <option value="Paciente" <%= "Paciente".equals(usuario.getTipoUsuario()) ? "selected" : "" %>>Paciente</option>
                <option value="Medico" <%= "Medico".equals(usuario.getTipoUsuario()) ? "selected" : "" %>>Medico</option>
                <option value="MedicoPendiente" <%= "MedicoPendiente".equals(usuario.getTipoUsuario()) ? "selected" : "" %>>Medico pendiente de aprobacion</option>
            </select>
        <% } %>

        <button type="submit"
                class="btn btn-primary">
            Actualizar usuario
        </button>

    </form>

    <a class="btn btn-secondary btn-link"
       href="${pageContext.request.contextPath}/usuarios?accion=listar">

        Volver al listado

    </a>

</div>

</body>
</html>

