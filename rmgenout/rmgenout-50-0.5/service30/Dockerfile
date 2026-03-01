FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service30-1.0.jar /app/service30.jar
EXPOSE 8110
ENTRYPOINT ["java", "-jar", "service30.jar"]
