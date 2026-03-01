FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service13-1.0.jar /app/service13.jar
EXPOSE 8093
ENTRYPOINT ["java", "-jar", "service13.jar"]
