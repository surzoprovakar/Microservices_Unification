FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service37-1.0.jar /app/service37.jar
EXPOSE 8117
ENTRYPOINT ["java", "-jar", "service37.jar"]
