package api;

import org.glassfish.jersey.servlet.ServletContainer;

import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet principal para la API REST.
 */
@WebServlet(
        urlPatterns = "/api/*",
        loadOnStartup = 1
)
public class ApiServlet extends ServletContainer {

    private static final long serialVersionUID = 1L;

    public ApiServlet() {

        super(new AplicacionApi());
    }
}

