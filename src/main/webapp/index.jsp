<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Registro de usuario</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">

</head>

<body>

<div class="comfey-contenedor">

    <div class="comfey-hero">
    <img src="${pageContext.request.contextPath}/img/logo-comfey.png" alt="Logo COMFEY" style="max-width:180px;">
</div>
<div class="comfey-card">
    <img src="${pageContext.request.contextPath}/img/comfey-mascota-circulo.png" alt="Mascota Comfey">
    <img src="${pageContext.request.contextPath}/img/comfey-tarjeta-descripcion.png" alt="Descripción Comfey" style="width:100%;">
</div>
<h1>Registro de usuario</h1>

    <form action="${pageContext.request.contextPath}/usuarios"
          method="post">

        <!-- Indica al Servlet qué operación debe realizar -->
        <input type="hidden" name="accion" value="guardar">

        <label for="nombre">Nombre completo:</label>

        <input
            type="text"
            id="nombre"
            name="nombre"
            required
            maxlength="100"
        >

        <label for="correo">Correo electrónico:</label>

        <input
            type="email"
            id="correo"
            name="correo"
            required
            maxlength="150"
        >

        <label for="contrasena">Contraseña:</label>

        <input
            type="password"
            id="contrasena"
            name="contrasena"
            required
            maxlength="255"
        >

        <label for="tipoUsuario">Tipo de usuario:</label>

        <select id="tipoUsuario" name="tipoUsuario" required>

            <option value="">Seleccione...</option>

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
            class="btn btn-primary">
            Registrar usuario
        </button>

    </form>

    <div class="comfey-enlace">
        ¿Ya tienes cuenta?
        <a href="${pageContext.request.contextPath}/login.jsp">Inicia sesión aquí</a>
    </div>

    <form action="${pageContext.request.contextPath}/usuarios"
          method="get">

        <input type="hidden" name="accion" value="listar">

        <button
            type="submit"
            class="btn btn-secondary">
            Ver usuarios registrados
        </button>

    </form>

</div>

</body>
</html>
