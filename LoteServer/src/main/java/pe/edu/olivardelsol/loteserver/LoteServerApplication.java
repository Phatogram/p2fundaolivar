package pe.edu.olivardelsol.loteserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * OLIVAR DEL SOL - LoteServer
 * Servicio que genera la informacion de los lotes de aceite de oliva
 * extra virgen envasados en planta, a partir de la plantilla
 * PlantillaLote.html.
 *
 * Puerto por defecto: 8080
 */
@SpringBootApplication
public class LoteServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoteServerApplication.class, args);
    }
}
