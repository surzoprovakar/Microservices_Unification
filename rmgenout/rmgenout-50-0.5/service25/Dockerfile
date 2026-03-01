FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service25-1.0.jar /app/service25.jar
EXPOSE 8105
ENTRYPOINT ["java", "-jar", "service25.jar"]
