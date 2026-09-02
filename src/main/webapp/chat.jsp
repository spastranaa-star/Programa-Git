<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>COMFEY - Asistente Médico Virtual</title>

    <!-- Estilos principales del proyecto -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/comfey.css">

    <!-- Librerías de React -->
    <script crossorigin
            src="https://unpkg.com/react@18/umd/react.development.js"></script>

    <script crossorigin
            src="https://unpkg.com/react-dom@18/umd/react-dom.development.js"></script>

    <!-- Babel permite utilizar JSX dentro del archivo JSP -->
    <script src="https://unpkg.com/@babel/standalone/babel.min.js"></script>

</head>


<body class="comfey-chat-body">

    <!-- Encabezado principal -->
    <header class="comfey-header-fixed">

        <img
            src="${pageContext.request.contextPath}/img/mascota-chat.png"
            alt="Mascota COMFEY"
            style="height:40px;">

        COMFEY · Asistente Médico Virtual

    </header>


    <!-- Contenedor principal de React -->
    <div id="root"></div>


    <script type="text/babel">

        const {
            useState,
            useEffect,
            useRef
        } = React;


        /**
         * Componente que representa una burbuja
         * dentro de la conversación.
         */
        function Mensaje({ texto, tipo }) {

            return (
                <div className={"burbuja " + tipo}>
                    {texto}
                </div>
            );

        }


        /**
         * Componente que muestra la advertencia
         * sobre el uso orientativo del asistente.
         */
        function AdvertenciaMedica() {

            return (

                <div className="comfey-advertencia">

                    ⚕️ COMFEY brinda orientación general y
                    no reemplaza la consulta con un profesional
                    de la salud.

                </div>

            );

        }


        /**
         * Componente encargado de mostrar todos
         * los mensajes de la conversación.
         */
        function ListaMensajes({ mensajes, cargando }) {

            const finalChat = useRef(null);


            /**
             * Realiza desplazamiento automático
             * hacia el último mensaje.
             */
            useEffect(() => {

                if (finalChat.current) {

                    finalChat.current.scrollIntoView({
                        behavior: "smooth"
                    });

                }

            }, [mensajes, cargando]);


            return (

                <div id="chat">

                    {mensajes.map((mensaje, indice) => (

                        <Mensaje
                            key={indice}
                            texto={mensaje.texto}
                            tipo={mensaje.tipo}
                        />

                    ))}


                    {cargando && (

                        <div className="burbuja asistente">

                            COMFEY está escribiendo...

                        </div>

                    )}


                    <div ref={finalChat}></div>

                </div>

            );

        }


        /**
         * Componente del formulario utilizado
         * para enviar mensajes.
         */
        function FormularioChat({ alEnviar, cargando }) {

            const [mensaje, setMensaje] = useState("");


            /**
             * Actualiza el estado del mensaje.
             */
            function manejarCambio(evento) {

                setMensaje(evento.target.value);

            }


            /**
             * Procesa el envío del formulario.
             */
            function manejarEnvio(evento) {

                evento.preventDefault();

                const texto = mensaje.trim();


                if (texto === "" || cargando) {
                    return;
                }


                alEnviar(texto);

                setMensaje("");

            }


            return (

                <form
                    className="comfey-chat-form"
                    onSubmit={manejarEnvio}
                >

                    <input
                        type="text"
                        placeholder="Cuéntame tu síntoma..."
                        value={mensaje}
                        onChange={manejarCambio}
                        autoComplete="off"
                        disabled={cargando}
                        required
                    />


                    <button
                        type="submit"
                        disabled={cargando}
                    >

                        {cargando
                            ? "Esperando..."
                            : "Enviar"}

                    </button>

                </form>

            );

        }


        /**
         * Componente principal de COMFEY.
         *
         * Controla los mensajes, el estado de carga
         * y la comunicación con ChatServlet.
         */
        function ChatApp() {


            const [mensajes, setMensajes] = useState([

                {
                    texto:
                        "Hola, soy COMFEY, tu Asistente Médico Virtual. " +
                        "Cuéntame qué síntoma tienes.",

                    tipo: "asistente"
                }

            ]);


            const [cargando, setCargando] = useState(false);


            /**
             * Obtiene el identificador del usuario
             * desde la URL.
             */
            const parametros = new URLSearchParams(
                window.location.search
            );

            const idUsuario =
                parametros.get("idUsuario") || 1;


            /**
             * Envía el mensaje al ChatServlet.
             */
            async function enviarMensaje(texto) {


                // Mostrar inmediatamente el mensaje del usuario.
                setMensajes((mensajesActuales) => [

                    ...mensajesActuales,

                    {
                        texto: texto,
                        tipo: "usuario"
                    }

                ]);


                // Activar estado de espera.
                setCargando(true);


                // Preparar datos para enviar al servidor.
                const datos = new URLSearchParams();

                datos.append("idUsuario", idUsuario);
                datos.append("mensaje", texto);


                try {


                    const respuesta = await fetch(

                        "${pageContext.request.contextPath}/chat",

                        {
                            method: "POST",

                            headers: {
                                "Content-Type":
                                    "application/x-www-form-urlencoded"
                            },

                            body: datos
                        }

                    );


                    // Verificar la respuesta del servidor.
                    if (!respuesta.ok) {

                        throw new Error(
                            "Error al comunicarse con el servidor."
                        );

                    }


                    const resultado =
                        await respuesta.json();


                    // Agregar la respuesta del asistente.
                    setMensajes((mensajesActuales) => [

                        ...mensajesActuales,

                        {
                            texto: resultado.respuesta,
                            tipo: "asistente"
                        }

                    ]);


                } catch (error) {


                    // Mostrar mensaje en caso de error.
                    setMensajes((mensajesActuales) => [

                        ...mensajesActuales,

                        {
                            texto:
                                "Ocurrió un error al conectar " +
                                "con el asistente. Inténtalo nuevamente.",

                            tipo: "asistente"
                        }

                    ]);


                } finally {


                    // Finalizar el estado de carga.
                    setCargando(false);

                }

            }


            return (

                <>

                    <AdvertenciaMedica />


                    <ListaMensajes
                        mensajes={mensajes}
                        cargando={cargando}
                    />


                    <FormularioChat
                        alEnviar={enviarMensaje}
                        cargando={cargando}
                    />

                </>

            );

        }


        /**
         * Crear la raíz de React y renderizar
         * la aplicación.
         */
        const root = ReactDOM.createRoot(
            document.getElementById("root")
        );

        root.render(<ChatApp />);

    </script>

</body>

</html>
