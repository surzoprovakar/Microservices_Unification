FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service40-1.0.jar /app/service40.jar
EXPOSE 8120
ENTRYPOINT ["java", "-jar", "service40.jar"]
