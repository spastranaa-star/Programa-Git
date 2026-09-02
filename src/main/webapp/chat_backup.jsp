<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>COMFEY - Asistente Médico Virtual</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/comfey.css">
</head>
<body class="comfey-chat-body">

<header class="comfey-header-fixed">
    <img src="${pageContext.request.contextPath}/img/mascota-chat.png" alt="Mascota COMFEY" style="height:40px;">
    COMFEY · Asistente Médico Virtual
</header>

<div id="chat"></div>

<form id="formChat" class="comfey-chat-form">
    <input type="text" id="mensaje" placeholder="Cuéntame tu síntoma..." autocomplete="off" required>
    <button type="submit">Enviar</button>
</form>

<script>
    const chat = document.getElementById("chat");
    const form = document.getElementById("formChat");
    const input = document.getElementById("mensaje");

    const params = new URLSearchParams(window.location.search);
    const idUsuario = params.get("idUsuario") || 1;

    function agregarBurbuja(texto, clase) {
        const div = document.createElement("div");
        div.className = "burbuja " + clase;
        div.textContent = texto;
        chat.appendChild(div);
        chat.scrollTop = chat.scrollHeight;
    }

    agregarBurbuja("Hola, soy tu Asistente Médico Virtual. Cuéntame qué síntoma tienes.", "asistente");

    form.addEventListener("submit", async function (evento) {
        evento.preventDefault();

        const mensaje = input.value.trim();
        if (mensaje === "") return;

        agregarBurbuja(mensaje, "usuario");
        input.value = "";

        const datos = new URLSearchParams();
        datos.append("idUsuario", idUsuario);
        datos.append("mensaje", mensaje);

        try {
            const respuesta = await fetch("${pageContext.request.contextPath}/chat", {
                method: "POST",
                headers: { "Content-Type": "application/x-www-form-urlencoded" },
                body: datos
            });

            const resultado = await respuesta.json();
            agregarBurbuja(resultado.respuesta, "asistente");

        } catch (error) {
            agregarBurbuja("Ocurrió un error al conectar con el asistente.", "asistente");
        }
    });
</script>

</body>
</html>
