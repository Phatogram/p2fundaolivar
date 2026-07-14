package pe.edu.olivardelsol.portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

/**
 * OLIVAR DEL SOL - Portal
 * Aplicacion que CONSUME el servicio LoteServer para verificar que
 * los certificados de los lotes se hayan formado correctamente.
 *
 * Java 25 + Spring Boot 4.1 (Spring Framework 7).
 * Se utiliza RestClient, el cliente HTTP sincrono recomendado
 * en las versiones actuales de Spring (reemplaza a RestTemplate).
 *
 * Puerto por defecto: 8081
 */
@SpringBootApplication
public class PortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(PortalApplication.class, args);
    }

    @Bean
    public RestClient restClient() {
        return RestClient.create();
    }
}
