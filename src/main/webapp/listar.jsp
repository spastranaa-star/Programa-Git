<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Usuario" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Usuarios registrados</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">

</head>

<body>

<div class="comfey-contenedor" style="max-width:1000px;">
    <div class="comfey-header" style="border-radius:14px 14px 0 0; margin:-30px -30px 20px -30px;">
        <img src="${pageContext.request.contextPath}/img/logo-comfey.png" alt="Logo COMFEY" style="height:40px;">
    </div>

    <h1>Usuarios registrados</h1>

    <div class="comfey-tabla-contenedor">

        <table class="comfey-table">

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

                <td class="comfey-acciones">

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
        class="btn btn-primary btn-link" style="display:inline-block; width:auto; padding:10px 20px;"
        href="${pageContext.request.contextPath}/index.jsp">
        Registrar nuevo usuario
    </a>

</div>

</body>

</html>