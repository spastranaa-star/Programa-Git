<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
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
    List<Usuario> usuarios =
            (List<Usuario>) request.getAttribute("usuarios");

    int medicosPendientes = 0;

    if (usuarios != null) {
        for (Usuario usuario : usuarios) {
            if ("MedicoPendiente".equals(usuario.getTipoUsuario())) {
                medicosPendientes++;
            }
        }
    }
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>COMFEY - Gestión de usuarios</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">
    <style>
        .comfey-aviso {
            padding: 14px;
            margin: 18px 0;
            border: 1px solid #d6a84b;
            border-radius: 8px;
            background: #fff8e8;
            color: #624713;
        }
        .comfey-pendiente {
            display: inline-block;
            padding: 5px 9px;
            border-radius: 6px;
            background: #fff0c9;
            color: #795500;
            font-weight: bold;
        }
        .comfey-rol {
            font-weight: 600;
        }
        .comfey-acciones {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            align-items: center;
        }
        .comfey-acciones form {
            margin: 0;
        }
    </style>
</head>

<body>
<div class="comfey-contenedor" style="max-width:1000px;">

    <div class="comfey-header"
         style="border-radius:14px 14px 0 0; margin:-30px -30px 20px -30px;">
        <img src="${pageContext.request.contextPath}/img/logo-comfey.png"
             alt="Logo COMFEY" style="height:40px;">
    </div>

    <h1>Gestión de usuarios</h1>

    <p>Desde este apartado puedes administrar las cuentas registradas en COMFEY.</p>

    <% if (medicosPendientes > 0) { %>
        <div class="comfey-aviso">
            <strong>Atención:</strong>
            Hay <strong><%= medicosPendientes %></strong>
            médico(s) pendiente(s) de aprobación.
            Selecciona Editar en su cuenta y cambia su tipo de usuario a
            <strong>Medico</strong> cuando corresponda.
        </div>
    <% } else { %>
        <p>No hay médicos pendientes de aprobación.</p>
    <% } %>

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
                if (usuarios != null && !usuarios.isEmpty()) {
                    for (Usuario usuario : usuarios) {
                        String tipo = usuario.getTipoUsuario();
            %>
                <tr>
                    <td><%= usuario.getId() %></td>
                    <td><%= escaparHtml(usuario.getNombre()) %></td>
                    <td><%= escaparHtml(usuario.getCorreo()) %></td>

                    <td class="comfey-rol">
                        <% if ("MedicoPendiente".equals(tipo)) { %>
                            <span class="comfey-pendiente">
                                Médico pendiente de aprobación
                            </span>
                        <% } else if ("Medico".equals(tipo)) { %>
                            Médico aprobado
                        <% } else if ("Administrador".equals(tipo)) { %>
                            Administrador
                        <% } else { %>
                            Paciente
                        <% } %>
                    </td>

                    <td class="comfey-acciones">
                        <a href="${pageContext.request.contextPath}/usuarios?accion=editar&id=<%= usuario.getId() %>">
                            Editar
                        </a>

                        <form action="${pageContext.request.contextPath}/usuarios"
                              method="post"
                              onsubmit="return confirm('¿Desea eliminar este usuario?');">
                            <input type="hidden" name="accion" value="eliminar">
                            <input type="hidden" name="id" value="<%= usuario.getId() %>">
                            <input type="hidden" name="csrfToken" value="${csrfToken}">
                            <button type="submit">Eliminar</button>
                        </form>
                    </td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="5">No hay usuarios registrados.</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>

    <a class="btn btn-primary btn-link"
       style="display:inline-block; width:auto; padding:10px 20px;"
       href="${pageContext.request.contextPath}/index.jsp">
        Registrar nuevo usuario
    </a>

    <a class="btn btn-secondary btn-link"
       style="display:inline-block; width:auto; padding:10px 20px;"
       href="${pageContext.request.contextPath}/administrador.jsp">
        Volver al panel
    </a>

</div>
</body>
</html>
