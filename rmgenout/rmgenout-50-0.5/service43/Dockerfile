FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service43-1.0.jar /app/service43.jar
EXPOSE 8123
ENTRYPOINT ["java", "-jar", "service43.jar"]
