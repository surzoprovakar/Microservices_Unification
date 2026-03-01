FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service6-1.0.jar /app/service6.jar
EXPOSE 8086
ENTRYPOINT ["java", "-jar", "service6.jar"]
