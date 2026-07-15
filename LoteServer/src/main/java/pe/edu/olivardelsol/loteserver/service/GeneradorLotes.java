package pe.edu.olivardelsol.loteserver.service;

import net.datafaker.Faker;
import org.springframework.stereotype.Service;
import pe.edu.olivardelsol.loteserver.model.Lote;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Servicio encargado de generar los datos de los lotes envasados.
 * La generacion masiva de datos con Faker corresponde a la PREGUNTA 3.
 */
@Service
public class GeneradorLotes {

    private static final String[] VARIEDADES =
            {"Arbequina", "Picual", "Hojiblanca", "Frantoio", "Coratina", "Sevillana"};

    private final Faker faker = new Faker(Locale.of("es"));
    private final SimpleDateFormat formatoFecha =
            new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

    /**
     * Genera UN lote de ejemplo (dato fijo de referencia).
     * Sirve para validar el formato del certificado.
     */
    public Lote generarLoteEjemplo() {
        return new Lote(
                "Fundo Santa Catalina",
                "OLI-2026-00001",
                "Arbequina",
                0.3,
                500.0,
                formatoFecha.format(new Date())
        );
    }

    /**
     * PREGUNTA 3
     * Genera "cantidad" lotes con datos DISTINTOS usando la libreria Faker:
     *  - productor : nombre de empresa o persona generado con Faker
     *  - lote      : codigo con formato OLI-2026-#####  (numerify / bothify)
     *  - variedad  : una variedad aleatoria del arreglo VARIEDADES
     *  - acidez    : valor aleatorio entre 0.1 y 0.8 (extra virgen)
     *  - volumen   : valor aleatorio entre 50.0 y 2000.0 litros
     *  - fechaEnvasado : fecha/hora actual con formatoFecha
     */
    public List<Lote> generarLotes(int cantidad) {
        List<Lote> lotes = new ArrayList<>();
        for (int i = 1; i <= cantidad; i++) {
            String productor = faker.company().name();
            String codigoLote = faker.numerify("OLI-2026-#####");
            String variedad = VARIEDADES[faker.random().nextInt(VARIEDADES.length)];
            double acidez = faker.number().randomDouble(2, 0, 1);
            if (acidez < 0.1) acidez = 0.1;
            if (acidez > 0.8) acidez = 0.8;
            double volumen = faker.number().randomDouble(2, 50, 2000);
            String fecha = formatoFecha.format(new Date());
            lotes.add(new Lote(productor, codigoLote, variedad,
                    acidez, volumen, fecha));
        }
        return lotes;
        // TODO: Recorrer desde 1 hasta "cantidad" y en cada iteracion
        //       crear un objeto Lote con datos generados por Faker y
        //       agregarlo a la lista "lotes".
        //
        // Pistas:
        //   faker.company().name()                       -> productor
        //   faker.numerify("OLI-2026-#####")             -> codigo de lote
        //   VARIEDADES[faker.random().nextInt(...)]      -> variedad
        //   faker.number().randomDouble(2, ...)          -> acidez / volumen
        //   formatoFecha.format(new Date())              -> fecha de envasado

      //  return lotes;
    }
}
