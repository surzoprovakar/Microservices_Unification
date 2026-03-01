FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service11-1.0.jar /app/service11.jar
EXPOSE 8091
ENTRYPOINT ["java", "-jar", "service11.jar"]
