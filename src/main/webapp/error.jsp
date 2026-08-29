<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Error de acceso - Asistente Médico COMFEY</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">
</head>
<body>

    <div class="comfey-contenedor">
    <div class="comfey-header" style="border-radius:14px 14px 0 0; margin:-30px -30px 20px -30px;">
        <img src="${pageContext.request.contextPath}/img/logo-comfey.png" alt="Logo COMFEY" style="height:40px;">
    </div>

        <h2 class="comfey-error">Credenciales incorrectas</h2>

        <p>El correo o la contraseña que ingresaste no son válidos.</p>

        <p class="comfey-enlace"><a href="login.jsp">Volver a intentar</a></p>

    </div>

</body>
</html> 
