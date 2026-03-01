FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service35-1.0.jar /app/service35.jar
EXPOSE 8115
ENTRYPOINT ["java", "-jar", "service35.jar"]
