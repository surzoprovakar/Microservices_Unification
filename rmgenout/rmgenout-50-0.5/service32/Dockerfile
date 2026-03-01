FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service32-1.0.jar /app/service32.jar
EXPOSE 8112
ENTRYPOINT ["java", "-jar", "service32.jar"]
