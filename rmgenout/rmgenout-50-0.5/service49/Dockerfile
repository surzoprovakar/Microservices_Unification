FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service49-1.0.jar /app/service49.jar
EXPOSE 8129
ENTRYPOINT ["java", "-jar", "service49.jar"]
