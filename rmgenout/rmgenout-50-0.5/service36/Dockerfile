FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service36-1.0.jar /app/service36.jar
EXPOSE 8116
ENTRYPOINT ["java", "-jar", "service36.jar"]
