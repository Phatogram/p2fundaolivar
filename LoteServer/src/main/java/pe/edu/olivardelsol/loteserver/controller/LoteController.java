package pe.edu.olivardelsol.loteserver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.olivardelsol.loteserver.model.Lote;
import pe.edu.olivardelsol.loteserver.service.GeneradorLotes;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Endpoints de LoteServer:
 *
 *   GET /lotes        -> JSON con la lista de lotes generados
 *   GET /certificado  -> HTML del certificado de un lote (usa PlantillaLote.html)
 */
@RestController
public class LoteController {

    @Autowired
    private GeneradorLotes generadorLotes;

    /**
     * PREGUNTA 1 / PREGUNTA 3
     * Devuelve la lista de lotes en formato JSON.
     * Ejemplo: http://localhost:8080/lotes?cantidad=100
     */
    @GetMapping(value = "/lotes", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Lote> lotes(@RequestParam(name = "cantidad", defaultValue = "10") int cantidad) {
        return generadorLotes.generarLotes(cantidad);

        // TODO: Invocar al servicio generadorLotes para obtener la lista
        //       de "cantidad" lotes y retornarla.

    //    return null; // <-- reemplazar
    }

    /**
     * PREGUNTA 1
     * Devuelve el certificado de UN lote en formato HTML,
     * reemplazando los campos personalizados de PlantillaLote.html:
     *   $productor, $lote, $variedad, $acidez, $volumen, $fechaenvasado
     *
     * Ejemplo: http://localhost:8080/certificado
     */
    @GetMapping(value = "/certificado", produces = MediaType.TEXT_HTML_VALUE)
    public String certificado() throws Exception {



        // 1. Leer la plantilla desde resources
        ClassPathResource recurso = new ClassPathResource("PlantillaLote.html");
        String plantilla = new String(
                recurso.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8);


        // 2. Generar un lote de ejemplo
        Lote lote = generadorLotes.generarLoteEjemplo();
        plantilla = plantilla.replace("$productor", lote.getProductor());
        plantilla = plantilla.replace("$lote", lote.getLote());
        plantilla = plantilla.replace("$variedad", lote.getVariedad());
        plantilla = plantilla.replace("$acidez", String.valueOf(lote.getAcidez()));
        plantilla = plantilla.replace("$volumen", String.valueOf(lote.getVolumen()));
        plantilla = plantilla.replace("$fechaenvasado", lote.getFechaEnvasado());
        return plantilla;
        // 3. TODO: Reemplazar en la variable "plantilla" cada campo
        //          personalizado por el valor correspondiente del objeto lote.
        //
        //    Campos a reemplazar:
        //      $productor     -> lote.getProductor()
        //      $lote          -> lote.getLote()
        //      $variedad      -> lote.getVariedad()
        //      $acidez        -> String.valueOf(lote.getAcidez())
        //      $volumen       -> String.valueOf(lote.getVolumen())
        //      $fechaenvasado -> lote.getFechaEnvasado()
        //
        //    Pista: plantilla = plantilla.replace("$productor", ...);

        // 4. Retornar el HTML resultante
      //  return plantilla;
    }
}
