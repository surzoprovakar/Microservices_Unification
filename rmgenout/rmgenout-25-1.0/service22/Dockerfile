FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service22-1.0.jar /app/service22.jar
EXPOSE 8102
ENTRYPOINT ["java", "-jar", "service22.jar"]
