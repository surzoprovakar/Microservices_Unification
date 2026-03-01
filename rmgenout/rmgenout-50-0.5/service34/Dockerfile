FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service34-1.0.jar /app/service34.jar
EXPOSE 8114
ENTRYPOINT ["java", "-jar", "service34.jar"]
