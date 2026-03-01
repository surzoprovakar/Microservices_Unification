FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service23-1.0.jar /app/service23.jar
EXPOSE 8103
ENTRYPOINT ["java", "-jar", "service23.jar"]
