<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Usuario" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Usuarios registrados</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f8;
            margin: 0;
            padding: 20px;
        }

        .contenedor {
            width: 95%;
            max-width: 1000px;
            margin: 30px auto;
            background-color: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.15);
        }

        h1 {
            text-align: center;
        }

        .tabla-contenedor {
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
        }

        th,
        td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }

        th {
            background-color: #333;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f5f5f5;
        }

        .acciones a {
            margin-right: 8px;
            text-decoration: none;
        }

        .nuevo {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 15px;
            background-color: #333;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
    </style>
</head>

<body>

<div class="contenedor">

    <h1>Usuarios registrados</h1>

    <div class="tabla-contenedor">

        <table>

            <thead>

            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Correo</th>
                <th>Tipo de usuario</th>
                <th>Acciones</th>
            </tr>

            </thead>

            <tbody>

            <%
                List<Usuario> usuarios =
                        (List<Usuario>) request.getAttribute("usuarios");

                if (usuarios != null && !usuarios.isEmpty()) {

                    for (Usuario usuario : usuarios) {
            %>

            <tr>

                <td>
                    <%= usuario.getId() %>
                </td>

                <td>
                    <%= usuario.getNombre() %>
                </td>

                <td>
                    <%= usuario.getCorreo() %>
                </td>

                <td>
                    <%= usuario.getTipoUsuario() %>
                </td>

                <td class="acciones">

                    <a href="${pageContext.request.contextPath}/usuarios?accion=editar&id=<%= usuario.getId() %>">
                        Editar
                    </a>

                    <a href="${pageContext.request.contextPath}/usuarios?accion=eliminar&id=<%= usuario.getId() %>"
                       onclick="return confirm('¿Desea eliminar este usuario?');">
                        Eliminar
                    </a>

                </td>

            </tr>

            <%
                    }

                } else {
            %>

            <tr>

                <td colspan="5">
                    No hay usuarios registrados.
                </td>

            </tr>

            <%
                }
            %>

            </tbody>

        </table>

    </div>

    <a
        class="nuevo"
        href="${pageContext.request.contextPath}/index.jsp">
        Registrar nuevo usuario
    </a>

</div>

</body>

</html>