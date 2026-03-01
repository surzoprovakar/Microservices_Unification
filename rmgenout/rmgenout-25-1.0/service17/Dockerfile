FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service17-1.0.jar /app/service17.jar
EXPOSE 8097
ENTRYPOINT ["java", "-jar", "service17.jar"]
