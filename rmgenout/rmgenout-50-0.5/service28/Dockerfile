FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service28-1.0.jar /app/service28.jar
EXPOSE 8108
ENTRYPOINT ["java", "-jar", "service28.jar"]
