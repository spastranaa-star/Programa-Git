<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>

<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta
        name="viewport"
        content="width=device-width, initial-scale=1.0"
    >

    <title>COMFEY - Asistente Médico Virtual</title>


    <link
        rel="stylesheet"
        href="${pageContext.request.contextPath}/css/comfey.css"
    >


    <script
        crossorigin
        src="https://unpkg.com/react@18/umd/react.development.js"
    ></script>


    <script
        crossorigin
        src="https://unpkg.com/react-dom@18/umd/react-dom.development.js"
    ></script>


    <script
        src="https://unpkg.com/@babel/standalone/babel.min.js"
    ></script>

</head>


<body class="comfey-chat-body">


    <header class="comfey-header-fixed">


        <img
            src="${pageContext.request.contextPath}/img/mascota-chat.png"
            alt="Mascota COMFEY"
        >


        <span>

            COMFEY · Asistente Médico Virtual

        </span>


    </header>


    <div id="root"></div>


    <script type="text/babel">


        const {
            useState,
            useEffect,
            useRef
        } = React;


        function Mensaje({ texto, tipo }) {


            if (tipo === "asistente") {

                return (

                    <div className="mensaje-comfey">


                        <img
                            className="avatar-comfey"
                            src="${pageContext.request.contextPath}/img/mascota-chat.png"
                            alt="COMFEY"
                        />


                        <div className="burbuja asistente">

                            {texto}

                        </div>


                    </div>

                );

            }


            return (

                <div className="burbuja usuario">

                    {texto}

                </div>

            );

        }


        function ListaMensajes({ mensajes, cargando }) {


            const finalChat = useRef(null);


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

                        <div className="mensaje-comfey">


                            <img
                                className="avatar-comfey"
                                src="${pageContext.request.contextPath}/img/mascota-chat.png"
                                alt="COMFEY"
                            />


                            <div className="burbuja asistente">

                                COMFEY está escribiendo...

                            </div>


                        </div>

                    )}


                    <div ref={finalChat}></div>


                </div>

            );

        }


        function FormularioChat({ alEnviar, cargando }) {


            const [mensaje, setMensaje] = useState("");


            function manejarCambio(evento) {

                setMensaje(evento.target.value);

            }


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
                        placeholder="Cuéntame qué síntoma tienes..."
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


        function ChatApp() {


            const [mensajes, setMensajes] = useState([

                {

                    texto:
                        "Hola 👋 Soy COMFEY, tu Asistente Médico Virtual. " +
                        "Puedes contarme qué síntomas o inquietudes tienes y trataré de brindarte orientación general. " +
                        "Recuerda: COMFEY no reemplaza la consulta, diagnóstico ni tratamiento de un profesional de la salud.",

                    tipo: "asistente"

                }

            ]);


            const [cargando, setCargando] = useState(false);


            const parametros = new URLSearchParams(

                window.location.search

            );


            const idUsuario =

                parametros.get("idUsuario") || 1;


            async function enviarMensaje(texto) {


                setMensajes((mensajesActuales) => [

                    ...mensajesActuales,

                    {

                        texto: texto,

                        tipo: "usuario"

                    }

                ]);


                setCargando(true);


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


                    if (!respuesta.ok) {

                        throw new Error(
                            "Error al comunicarse con el servidor."
                        );

                    }


                    const resultado =

                        await respuesta.json();


                    setMensajes((mensajesActuales) => [

                        ...mensajesActuales,

                        {

                            texto: resultado.respuesta,

                            tipo: "asistente"

                        }

                    ]);


                } catch (error) {


                    setMensajes((mensajesActuales) => [

                        ...mensajesActuales,

                        {

                            texto:
                                "Ocurrió un error al conectar con el asistente. " +
                                "Inténtalo nuevamente.",

                            tipo: "asistente"

                        }

                    ]);


                } finally {


                    setCargando(false);

                }

            }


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


        const root = ReactDOM.createRoot(

            document.getElementById("root")

        );


        root.render(<ChatApp />);


    </script>


</body>

</html>
