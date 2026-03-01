FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service21-1.0.jar /app/service21.jar
EXPOSE 8101
ENTRYPOINT ["java", "-jar", "service21.jar"]
