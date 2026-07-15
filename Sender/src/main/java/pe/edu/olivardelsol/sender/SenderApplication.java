package pe.edu.olivardelsol.sender;

import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.core.JmsTemplate;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * OLIVAR DEL SOL - Sender
 * Publica los eventos de envasado de lotes a la cola de ActiveMQ
 * "cola.lotes.envasados", para notificar al area de exportaciones.
 *
 * Requiere un broker ActiveMQ levantado (ver docker/docker-compose.yml).
 * Consola web de ActiveMQ: http://localhost:8161 (admin/admin)
 */
@SpringBootApplication
public class SenderApplication implements CommandLineRunner {

    @Autowired
    private JmsTemplate jmsTemplate;

    /** Nombre de la cola destino (ver application.properties) */
    @Value("${cola.destino}")
    private String colaDestino;

    /** Cantidad de mensajes a enviar */
    @Value("${cantidad.mensajes:10}")
    private int cantidadMensajes;

    private final Faker faker = new Faker(Locale.of("es"));
    private final SimpleDateFormat formatoFecha =
            new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

    public static void main(String[] args) {
        SpringApplication.run(SenderApplication.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println(">>> Enviando " + cantidadMensajes
                + " eventos de envasado a la cola: " + colaDestino);

        for (int i = 1; i <= cantidadMensajes; i++) {

            // Se construye el mensaje del evento de envasado
            String mensaje = String.format(
                    "LOTE ENVASADO | productor=%s | lote=%s | volumen=%.2f L | fecha=%s",
                    faker.company().name(),
                    faker.numerify("OLI-2026-#####"),
                    faker.number().randomDouble(2, 50, 2000),
                    formatoFecha.format(new Date()));

            // TODO: Enviar la variable "mensaje" a la cola "colaDestino"
            //       utilizando jmsTemplate.
            //       Pista: jmsTemplate.convertAndSend(...)
            jmsTemplate.convertAndSend(colaDestino, mensaje);
            System.out.println("Enviado [" + i + "]: " + mensaje);
        }

        System.out.println(">>> Envio finalizado. Verifique la cola en http://localhost:8161");
    }
}
