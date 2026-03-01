FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service1-1.0.jar /app/service1.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "service1.jar"]
