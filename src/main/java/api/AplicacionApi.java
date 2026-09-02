package api;

import org.glassfish.jersey.server.ResourceConfig;

/**
 * Configuración principal de la API REST de COMFEY.
 */
public class AplicacionApi extends ResourceConfig {

    public AplicacionApi() {

        packages("api");
    }
}
