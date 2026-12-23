# Étape 1 : compilation du JAR avec Maven et Java 17
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn -B -q dependency:go-offline

COPY src ./src
RUN mvn -B -DskipTests package

# Étape 2 : image d'exécution légère, sans Maven
FROM eclipse-temurin:17-jre
WORKDIR /app

RUN useradd --system --create-home --uid 10001 appuser
COPY --from=build /app/target/coworkia-backend-0.0.1-SNAPSHOT.jar app.jar
RUN chown appuser:appuser app.jar

USER appuser
EXPOSE 8080

# Les secrets et la BDD sont fournis à l'exécution, jamais dans l'image :
# DB_URL_COWORKIA, DB_USERNAME, DB_PASSWORD, JWT_SECRET, JWT_EXPIRATION_MS
ENTRYPOINT ["java", "-jar", "app.jar"]
