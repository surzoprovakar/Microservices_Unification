FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service45-1.0.jar /app/service45.jar
EXPOSE 8125
ENTRYPOINT ["java", "-jar", "service45.jar"]
