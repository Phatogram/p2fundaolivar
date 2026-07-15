package pe.edu.olivardelsol.portal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

/**
 * Endpoints del Portal:
 *
 *   GET /tablero      -> consume LoteServer /lotes y muestra el JSON
 *   GET /tablerohtml  -> consume LoteServer /certificado y muestra el HTML
 *
 * El proposito del Portal es VERIFICAR que la informacion de los lotes
 * y los certificados se hayan formado correctamente.
 */
@RestController
public class PortalController {

    @Autowired
    private RestClient restClient;

    /** URL base de LoteServer (ver application.properties) */
    @Value("${loteserver.url}")
    private String loteServerUrl;

    /**
     * PREGUNTA 1 / PREGUNTA 3
     * Consume el endpoint /lotes de LoteServer y retorna el JSON recibido.
     * Ejemplo: http://localhost:8081/tablero?cantidad=100
     */
    @GetMapping(value = "/tablero", produces = MediaType.APPLICATION_JSON_VALUE)
    public String tablero(@RequestParam(name = "cantidad", defaultValue = "10") int cantidad) {

        String url = loteServerUrl + "/lotes?cantidad=" + cantidad;

        return restClient.get().uri(url).retrieve().body(String.class);


        // TODO: Construir la URL  loteServerUrl + "/lotes?cantidad=" + cantidad
        //       e invocarla con restClient. Retornar la respuesta obtenida.
        //
        //       Pista:
        //         restClient.get()
        //                   .uri(url)
        //                   .retrieve()
        //                   .body(String.class);

        //return null; // <-- reemplazar ya no se pone nada 
    }

    /**
     * PREGUNTA 1
     * Consume el endpoint /certificado de LoteServer y retorna el HTML recibido.
     * Ejemplo: http://localhost:8081/tablerohtml
     */
    @GetMapping(value = "/tablerohtml", produces = MediaType.TEXT_HTML_VALUE)
    public String tableroHtml() {

        // TODO: Invocar con restClient el endpoint /certificado de LoteServer
        //       y retornar el HTML obtenido.
        return restClient.get()
                .uri(loteServerUrl + "/certificado")
                .retrieve()
                .body(String.class);
       // return null; // <-- reemplazar
    }
}
