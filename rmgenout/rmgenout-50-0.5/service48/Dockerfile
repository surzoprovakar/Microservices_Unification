FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service48-1.0.jar /app/service48.jar
EXPOSE 8128
ENTRYPOINT ["java", "-jar", "service48.jar"]
