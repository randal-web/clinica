FROM eclipse-temurin:25-jdk-alpine
ARG JAR_FILE=target/clinica-0.0.1.jar
COPY ${JAR_FILE} app_clinica.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app_clinica.jar"]