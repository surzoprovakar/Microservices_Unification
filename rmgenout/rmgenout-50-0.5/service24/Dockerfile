FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service24-1.0.jar /app/service24.jar
EXPOSE 8104
ENTRYPOINT ["java", "-jar", "service24.jar"]
