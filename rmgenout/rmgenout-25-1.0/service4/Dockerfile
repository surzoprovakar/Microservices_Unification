FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service4-1.0.jar /app/service4.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "service4.jar"]
