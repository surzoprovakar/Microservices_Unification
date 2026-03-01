FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service0-1.0.jar /app/service0.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "service0.jar"]
