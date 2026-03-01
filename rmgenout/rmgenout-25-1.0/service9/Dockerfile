FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service9-1.0.jar /app/service9.jar
EXPOSE 8089
ENTRYPOINT ["java", "-jar", "service9.jar"]
