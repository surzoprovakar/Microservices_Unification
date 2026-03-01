FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service10-1.0.jar /app/service10.jar
EXPOSE 8090
ENTRYPOINT ["java", "-jar", "service10.jar"]
