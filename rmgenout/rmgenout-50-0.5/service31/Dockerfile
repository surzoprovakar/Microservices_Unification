FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service31-1.0.jar /app/service31.jar
EXPOSE 8111
ENTRYPOINT ["java", "-jar", "service31.jar"]
