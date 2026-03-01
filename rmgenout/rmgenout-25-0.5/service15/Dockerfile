FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service15-1.0.jar /app/service15.jar
EXPOSE 8095
ENTRYPOINT ["java", "-jar", "service15.jar"]
