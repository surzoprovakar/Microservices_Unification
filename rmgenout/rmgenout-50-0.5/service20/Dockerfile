FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service20-1.0.jar /app/service20.jar
EXPOSE 8100
ENTRYPOINT ["java", "-jar", "service20.jar"]
