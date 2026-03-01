FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service27-1.0.jar /app/service27.jar
EXPOSE 8107
ENTRYPOINT ["java", "-jar", "service27.jar"]
