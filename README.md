# OLIVAR DEL SOL — Trazabilidad de Lotes de Aceite de Oliva Premium (BASE)

Proyecto **BASE INCOMPLETO** para la Práctica Calificada 2 del curso
**1ASI0657 — Fundamentos de Arquitectura de Software**.

> **IMPORTANTE:** debe completar todas las partes marcadas en el código con
> `// TODO` (Java) y `# TODO` (Python) para que el escenario funcione.

## Requisitos

- **Java 25 (JDK 25)** — Spring Boot 4.1 lo soporta de forma nativa.
- **Maven 3.9+**
- **Python 3.10+**
- **Docker / Docker Compose**

## Estructura del proyecto

| Componente | Tecnología | Estado | Descripción |
|---|---|---|---|
| `LoteServer/` | Java 25 + Spring Boot 4.1 | **BASE** | Genera la información de los lotes leyendo `PlantillaLote.html`. Expone `/lotes` (JSON) y `/certificado` (HTML). Endpoints y generación de datos incompletos. |
| `Portal/` | Java 25 + Spring Boot 4.1 | **BASE** | Consume LoteServer para verificar los certificados. Endpoints `/tablero` y `/tablerohtml` incompletos. |
| `Sender/` | Java 25 + Spring Boot 4.1 | **BASE** | Publica eventos de envasado a la cola `cola.lotes.envasados` de ActiveMQ. Envío del mensaje incompleto. |
| `python/EnviarLotes.py` | Python 3 | **BASE** | Envía lotes a ActiveMQ (STOMP). Generación de datos con Faker incompleta. |
| `python/ConsultaPrecioOliva.py` | Python 3 | Completo | Consulta un sistema externo (API pública de tipo de cambio) para valorizar el inventario. |
| `LoteServer/src/main/resources/PlantillaLote.html` | HTML | Completo | Plantilla del certificado con campos `$productor, $lote, $variedad, $acidez, $volumen, $fechaenvasado`. |
| `rutas.txt` | — | Completo | Sites considerados sistemas externos para el diagrama C4. |
| `docker/docker-compose.yml` | Docker | Completo | Levanta ActiveMQ + LoteServer + Portal + Sender. |

## Resumen de TODOs (partes a completar)

1. **LoteServer**
   - `pom.xml` → agregar `spring-boot-maven-plugin` para generar el JAR ejecutable.
   - `GeneradorLotes.generarLotes(int)` → generar N lotes distintos con **Faker**.
   - `LoteController./lotes` → retornar la lista de lotes en JSON.
   - `LoteController./certificado` → reemplazar los campos de la plantilla HTML.
2. **Portal**
   - `pom.xml` → agregar `spring-boot-maven-plugin`.
   - `PortalController./tablero` → consumir `/lotes` de LoteServer con `RestClient`.
   - `PortalController./tablerohtml` → consumir `/certificado` de LoteServer.
3. **Sender**
   - `pom.xml` → agregar `spring-boot-maven-plugin`.
   - `SenderApplication.run` → enviar el mensaje a la cola con `jmsTemplate`.
4. **Python**
   - `EnviarLotes.py` → completar `generar_lote()` con **Faker** (100 lotes distintos).

## Pasos sugeridos

1. **Importar** los proyectos a Eclipse (`File > Import > Existing Maven Projects`) y examinar el código.
2. **Completar** los TODO.
3. **Empaquetar** cada proyecto Java:
   ```bash
   mvn clean package
   ```
4. **Levantar ActiveMQ** (necesario para Sender y EnviarLotes.py):
   ```bash
   docker run -d --name activemq -p 61616:61616 -p 61613:61613 -p 8161:8161 apache/activemq-classic:5.18.3
   ```
   Consola web: <http://localhost:8161> (usuario `admin`, clave `admin`).
5. **Ejecutar los servicios desde consola:**
   ```bash
   java -jar LoteServer/target/loteserver-1.0.0.jar
   java -jar Portal/target/portal-1.0.0.jar
   java -jar Sender/target/sender-1.0.0.jar
   ```
6. **Probar los endpoints:**
   - LoteServer: <http://localhost:8080/lotes?cantidad=100> · <http://localhost:8080/certificado>
   - Portal: <http://localhost:8081/tablero?cantidad=100> · <http://localhost:8081/tablerohtml>
7. **Ejecutar los scripts Python:**
   ```bash
   cd python
   pip install -r requirements.txt
   python ConsultaPrecioOliva.py
   python EnviarLotes.py
   ```
8. **Levantar todo el escenario Java con Docker:**
   ```bash
   cd docker
   docker compose up --build
   ```

## Sistemas externos (para el diagrama C4)

Ver `rutas.txt`. Todos los sites ahí indicados se consideran **sistemas externos**.
