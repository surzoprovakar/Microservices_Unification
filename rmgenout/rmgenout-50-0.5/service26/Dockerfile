FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service26-1.0.jar /app/service26.jar
EXPOSE 8106
ENTRYPOINT ["java", "-jar", "service26.jar"]
