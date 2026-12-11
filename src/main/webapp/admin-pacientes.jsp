<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.*,modelo.Usuario" %>
<%!
private String escapar(String s) {
    if (s == null) return "";
    return s.replace("&","&amp;").replace("<","&lt;")
            .replace(">","&gt;").replace("\"","&quot;")
            .replace("'","&#39;");
}
%>
<%
List<Usuario> pacientes = (List<Usuario>) request.getAttribute("pacientes");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>COMFEY - Gestionar pacientes</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">
<style>
.admin-contenido{max-width:1100px;margin:35px auto;padding:20px}
.admin-tabla{width:100%;border-collapse:collapse;background:white}
.admin-tabla th,.admin-tabla td{padding:12px;border:1px solid #ddd;text-align:left}
.admin-tabla th{background:#e9f0ed}
.admin-enlace{display:inline-block;margin:10px 0;padding:10px 15px;background:#26734d;color:white;text-decoration:none;border-radius:7px}
</style>
</head>
<body class="comfey-panel-body">
<main class="admin-contenido">
<h1>👤 Gestión de pacientes</h1>
<p>Listado de cuentas registradas con el rol de paciente.</p>
<a class="admin-enlace" href="${pageContext.request.contextPath}/administrador.jsp">← Volver al panel</a>

<table class="admin-tabla">
<thead><tr><th>Identificador</th><th>Nombre</th><th>Correo</th><th>Tipo</th></tr></thead>
<tbody>
<%
if (pacientes != null && !pacientes.isEmpty()) {
    for (Usuario u : pacientes) {
%>
<tr>
<td><%= u.getId() %></td>
<td><%= escapar(u.getNombre()) %></td>
<td><%= escapar(u.getCorreo()) %></td>
<td>Paciente</td>
</tr>
<%
    }
} else {
%>
<tr><td colspan="4">Todavía no hay pacientes registrados.</td></tr>
<% } %>
</tbody>
</table>
</main>
</body>
</html>
