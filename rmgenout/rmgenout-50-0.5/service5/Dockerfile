FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service5-1.0.jar /app/service5.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "service5.jar"]
