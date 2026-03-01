FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service33-1.0.jar /app/service33.jar
EXPOSE 8113
ENTRYPOINT ["java", "-jar", "service33.jar"]
