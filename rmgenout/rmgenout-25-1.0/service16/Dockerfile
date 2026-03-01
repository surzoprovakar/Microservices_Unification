FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service16-1.0.jar /app/service16.jar
EXPOSE 8096
ENTRYPOINT ["java", "-jar", "service16.jar"]
