<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>COMFEY - Estadísticas</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">
<style>
.admin-contenido{max-width:1000px;margin:35px auto;padding:20px}
.admin-grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(190px,1fr));gap:18px}
.admin-dato{background:white;padding:24px;border-radius:12px;text-align:center;box-shadow:0 2px 8px #0001}
.admin-numero{font-size:32px;font-weight:bold;color:#26734d}
.admin-enlace{display:inline-block;margin:10px 0;padding:10px 15px;background:#26734d;color:white;text-decoration:none;border-radius:7px}
</style>
</head>
<body class="comfey-panel-body">
<main class="admin-contenido">
<h1>📊 Estadísticas de COMFEY</h1>
<p>Resumen calculado a partir de los usuarios registrados en la base de datos.</p>
<a class="admin-enlace" href="${pageContext.request.contextPath}/administrador.jsp">← Volver al panel</a>

<section class="admin-grid">
<div class="admin-dato"><h3>Usuarios registrados</h3><div class="admin-numero">${totalUsuarios}</div></div>
<div class="admin-dato"><h3>Pacientes</h3><div class="admin-numero">${totalPacientes}</div></div>
<div class="admin-dato"><h3>Médicos aprobados</h3><div class="admin-numero">${totalMedicos}</div></div>
<div class="admin-dato"><h3>Médicos pendientes</h3><div class="admin-numero">${medicosPendientes}</div></div>
</section>
</main>
</body>
</html>
