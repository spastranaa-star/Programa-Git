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

    <!-- React -->
    <script crossorigin
            src="https://unpkg.com/react@18/umd/react.development.js"></script>

    <!-- ReactDOM -->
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


    <!-- Contenedor donde React renderiza la aplicación -->
    <div id="root"></div>


    <script type="text/babel">

        // Hooks utilizados por la aplicación.
        const {
            useState,
            useEffect,
            useRef
        } = React;


        /**
         * Componente que representa una burbuja de mensaje.
         *
         * @param {Object} props Propiedades del componente.
         * @param {String} props.texto Contenido del mensaje.
         * @param {String} props.tipo Tipo de mensaje.
         */
        function Mensaje({ texto, tipo }) {

            return (
                <div className={"burbuja " + tipo}>
                    {texto}
                </div>
            );

        }


        /**
         * Muestra todos los mensajes del chat.
         *
         * También realiza el desplazamiento automático
         * hacia el último mensaje.
         */
        function ListaMensajes({ mensajes, cargando }) {

            const finalChat = useRef(null);


            /**
             * Se ejecuta cuando cambian los mensajes o
             * el estado de carga.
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


                    {/* Mensaje temporal mientras llega la respuesta */}
                    {cargando && (

                        <div className="burbuja asistente">
                            COMFEY está escribiendo...
                        </div>

                    )}


                    {/* Referencia para el desplazamiento automático */}
                    <div ref={finalChat}></div>

                </div>

            );

        }


        /**
         * Formulario utilizado para escribir mensajes.
         */
        function FormularioChat({ alEnviar, cargando }) {

            // Estado del texto escrito por el usuario.
            const [mensaje, setMensaje] = useState("");


            /**
             * Actualiza el estado cuando el usuario escribe.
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


                // Evita mensajes vacíos o múltiples envíos.
                if (texto === "" || cargando) {
                    return;
                }


                // Envía el mensaje al componente principal.
                alEnviar(texto);


                // Limpia el campo de texto.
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
         * Controla:
         * - Los mensajes.
         * - El estado de carga.
         * - La comunicación con ChatServlet.
         */
        function ChatApp() {


            /**
             * Estado que almacena todos los mensajes
             * mostrados en la conversación.
             */
            const [mensajes, setMensajes] = useState([

                {
                    texto:
                        "Hola, soy tu Asistente Médico Virtual. " +
                        "Cuéntame qué síntoma tienes.",

                    tipo: "asistente"
                }

            ]);


            /**
             * Indica si COMFEY está esperando una respuesta
             * desde el servidor.
             */
            const [cargando, setCargando] = useState(false);


            /**
             * Obtiene el identificador del usuario desde
             * los parámetros de la URL.
             */
            const parametros = new URLSearchParams(
                window.location.search
            );

            const idUsuario =
                parametros.get("idUsuario") || 1;


            /**
             * Envía un mensaje al ChatServlet.
             *
             * @param {String} texto Mensaje escrito por el usuario.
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


                // Activar el estado de espera.
                setCargando(true);


                // Preparar los datos para enviar al Servlet.
                const datos = new URLSearchParams();

                datos.append("idUsuario", idUsuario);
                datos.append("mensaje", texto);


                try {


                    // Comunicación con el backend.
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


                    // Verificar que la respuesta HTTP sea correcta.
                    if (!respuesta.ok) {

                        throw new Error(
                            "Error al comunicarse con el servidor."
                        );

                    }


                    // Convertir la respuesta a JSON.
                    const resultado =
                        await respuesta.json();


                    // Mostrar la respuesta del asistente.
                    setMensajes((mensajesActuales) => [

                        ...mensajesActuales,

                        {
                            texto: resultado.respuesta,
                            tipo: "asistente"
                        }

                    ]);


                } catch (error) {


                    // Mostrar un mensaje cuando ocurre un error.
                    setMensajes((mensajesActuales) => [

                        ...mensajesActuales,

                        {
                            texto:
                                "Ocurrió un error al conectar " +
                                "con el asistente. " +
                                "Inténtalo nuevamente.",

                            tipo: "asistente"
                        }

                    ]);


                } finally {


                    // Finalizar el estado de carga siempre.
                    setCargando(false);

                }

            }


            /**
             * Renderiza los componentes principales
             * de la aplicación.
             */
            return (

                <>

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
         * Crear la raíz de React.
         */
        const root = ReactDOM.createRoot(
            document.getElementById("root")
        );


        /**
         * Renderizar la aplicación principal.
         */
        root.render(<ChatApp />);

    </script>

</body>

</html>

