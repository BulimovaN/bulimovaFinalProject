# Java 21
FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

COPY target/bulimovaFinalProject-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]