FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service42-1.0.jar /app/service42.jar
EXPOSE 8122
ENTRYPOINT ["java", "-jar", "service42.jar"]
