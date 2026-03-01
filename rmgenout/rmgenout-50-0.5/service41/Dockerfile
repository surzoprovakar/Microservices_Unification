FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service41-1.0.jar /app/service41.jar
EXPOSE 8121
ENTRYPOINT ["java", "-jar", "service41.jar"]
