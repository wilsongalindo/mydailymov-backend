# ===============================
# MyDailyMov Backend - Dockerfile
# ===============================

FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copiar el JAR generado por Maven
COPY target/mydailymov-backend-0.0.1-SNAPSHOT.jar app.jar

# Puerto de la aplicación
EXPOSE 8081

# Ejecutar aplicación
ENTRYPOINT ["java","-jar","app.jar"]