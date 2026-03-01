FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service14-1.0.jar /app/service14.jar
EXPOSE 8094
ENTRYPOINT ["java", "-jar", "service14.jar"]
