FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service46-1.0.jar /app/service46.jar
EXPOSE 8126
ENTRYPOINT ["java", "-jar", "service46.jar"]
