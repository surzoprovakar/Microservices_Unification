FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service44-1.0.jar /app/service44.jar
EXPOSE 8124
ENTRYPOINT ["java", "-jar", "service44.jar"]
