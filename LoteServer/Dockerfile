# Etapa 1: Compilación (Build) con Maven y Java 25
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app

# Copiamos el pom.xml y el código fuente
COPY pom.xml .
COPY src ./src

# Compilamos y empaquetamos el .jar omitiendo los tests
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Run) con Java 25
FROM eclipse-temurin:25-jre
WORKDIR /app

# Copiamos el .jar generado desde la etapa de compilación
COPY --from=build /app/target/*.jar app.jar
# Exponemos el puerto (documentativo, docker-compose ya lo mapea)
EXPOSE 8080
# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]