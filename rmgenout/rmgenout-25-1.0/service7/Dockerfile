FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service7-1.0.jar /app/service7.jar
EXPOSE 8087
ENTRYPOINT ["java", "-jar", "service7.jar"]
