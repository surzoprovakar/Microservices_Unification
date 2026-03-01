FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service12-1.0.jar /app/service12.jar
EXPOSE 8092
ENTRYPOINT ["java", "-jar", "service12.jar"]
