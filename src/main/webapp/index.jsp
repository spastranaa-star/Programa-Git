<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Registro de usuario</title>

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

        .btn-registrar {
            background-color: #333;
            color: white;
        }

        .btn-listar {
            background-color: #ddd;
            color: #222;
        }
    </style>
</head>

<body>

<div class="contenedor">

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
            class="btn-registrar">
            Registrar usuario
        </button>

    </form>

    <form action="${pageContext.request.contextPath}/usuarios"
          method="get">

        <input type="hidden" name="accion" value="listar">

        <button
            type="submit"
            class="btn-listar">
            Ver usuarios registrados
        </button>

    </form>

</div>

</body>
</html>