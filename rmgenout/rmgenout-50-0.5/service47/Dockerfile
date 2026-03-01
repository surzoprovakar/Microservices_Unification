FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service47-1.0.jar /app/service47.jar
EXPOSE 8127
ENTRYPOINT ["java", "-jar", "service47.jar"]
