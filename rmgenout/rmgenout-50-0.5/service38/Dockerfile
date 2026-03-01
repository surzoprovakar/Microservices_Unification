FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service38-1.0.jar /app/service38.jar
EXPOSE 8118
ENTRYPOINT ["java", "-jar", "service38.jar"]
