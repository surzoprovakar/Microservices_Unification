FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service2-1.0.jar /app/service2.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "service2.jar"]
