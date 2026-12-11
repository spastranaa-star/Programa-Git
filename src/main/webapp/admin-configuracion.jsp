<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    Object minutos = request.getAttribute("minutosSesion");
    String tiempoSesion = minutos == null ? "No configurado" : String.valueOf(minutos);
    String contexto = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>COMFEY - Configuración</title>
    <link rel="stylesheet" href="<%= contexto %>/css/comfey.css">
    <style>
        .configuracion-contenedor {
            max-width: 850px;
            margin: 35px auto;
            padding: 24px;
        }
        .configuracion-seccion {
            padding: 18px;
            margin: 18px 0;
            border: 1px solid #ddd;
            border-radius: 10px;
            background: #fff;
        }
        .configuracion-seccion h2 {
            margin-top: 0;
        }
        .configuracion-dato {
            padding: 10px 0;
            border-bottom: 1px solid #eee;
        }
        .configuracion-aviso {
            padding: 12px;
            border-radius: 8px;
            background: #f2f5f3;
        }
    </style>
</head>
<body>
<main class="configuracion-contenedor">
    <h1>Configuración de COMFEY</h1>
    <p>Panel informativo de administración del sistema.</p>

    <section class="configuracion-seccion">
        <h2>Sesión y seguridad</h2>
        <div class="configuracion-dato">
            <strong>Tiempo de inactividad:</strong>
            <%= tiempoSesion %> minutos
        </div>
        <div class="configuracion-dato">
            <strong>Control de acceso:</strong>
            Restringido según el rol del usuario.
        </div>
        <div class="configuracion-dato">
            <strong>Registro de médicos:</strong>
            Requiere aprobación del administrador.
        </div>
    </section>

    <section class="configuracion-seccion">
        <h2>Estado del sistema</h2>
        <p class="configuracion-aviso">
            Esta pantalla presenta información de configuración.
            Los parámetros técnicos no se pueden modificar desde aquí.
        </p>
    </section>

    <p>
        <a href="<%= contexto %>/administrador.jsp">Volver al panel de administración</a>
    </p>
</main>
</body>
</html>
