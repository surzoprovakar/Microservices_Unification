FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service39-1.0.jar /app/service39.jar
EXPOSE 8119
ENTRYPOINT ["java", "-jar", "service39.jar"]
