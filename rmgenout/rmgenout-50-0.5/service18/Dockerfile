FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service18-1.0.jar /app/service18.jar
EXPOSE 8098
ENTRYPOINT ["java", "-jar", "service18.jar"]
