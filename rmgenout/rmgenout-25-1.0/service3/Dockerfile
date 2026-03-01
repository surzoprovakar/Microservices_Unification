FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service3-1.0.jar /app/service3.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "service3.jar"]
