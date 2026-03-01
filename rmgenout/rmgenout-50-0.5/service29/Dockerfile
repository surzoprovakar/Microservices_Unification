FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service29-1.0.jar /app/service29.jar
EXPOSE 8109
ENTRYPOINT ["java", "-jar", "service29.jar"]
