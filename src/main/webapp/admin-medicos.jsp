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
List<Usuario> medicos = (List<Usuario>) request.getAttribute("medicos");
String token = (String) request.getAttribute("csrfToken");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>COMFEY - Gestionar médicos</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">
<style>
.admin-contenido{max-width:1100px;margin:35px auto;padding:20px}
.admin-tabla{width:100%;border-collapse:collapse;background:white}
.admin-tabla th,.admin-tabla td{padding:12px;border:1px solid #ddd;text-align:left}
.admin-tabla th{background:#e9f0ed}
.admin-accion{padding:9px 13px;border:0;border-radius:7px;cursor:pointer;background:#26734d;color:white}
.admin-enlace{display:inline-block;margin:10px 0;padding:10px 15px;background:#26734d;color:white;text-decoration:none;border-radius:7px}
.admin-aviso{padding:12px;background:#edf5ef;border-radius:8px}
</style>
</head>
<body class="comfey-panel-body">
<main class="admin-contenido">
<h1>🩺 Gestión de médicos</h1>
<p>Consulta las cuentas profesionales y revisa las solicitudes de aprobación.</p>
<a class="admin-enlace" href="${pageContext.request.contextPath}/administrador.jsp">← Volver al panel</a>

<% if ("aprobado".equals(request.getParameter("resultado"))) { %>
<p class="admin-aviso">La solicitud del médico fue aprobada correctamente.</p>
<% } %>

<table class="admin-tabla">
<thead><tr><th>Nombre</th><th>Correo</th><th>Estado</th><th>Acción</th></tr></thead>
<tbody>
<%
if (medicos != null && !medicos.isEmpty()) {
    for (Usuario u : medicos) {
        boolean pendiente = "MedicoPendiente".equalsIgnoreCase(u.getTipoUsuario());
%>
<tr>
<td><%= escapar(u.getNombre()) %></td>
<td><%= escapar(u.getCorreo()) %></td>
<td><%= pendiente ? "Pendiente de aprobación" : "Aprobado" %></td>
<td>
<% if (pendiente) { %>
<form method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="accion" value="aprobar">
<input type="hidden" name="id" value="<%= u.getId() %>">
<input type="hidden" name="csrfToken" value="<%= escapar(token) %>">
<button class="admin-accion" type="submit">Aprobar médico</button>
</form>
<% } else { %>
Aprobación completada
<% } %>
</td>
</tr>
<%
    }
} else {
%>
<tr><td colspan="4">Todavía no hay médicos registrados.</td></tr>
<% } %>
</tbody>
</table>
</main>
</body>
</html>
