FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service8-1.0.jar /app/service8.jar
EXPOSE 8088
ENTRYPOINT ["java", "-jar", "service8.jar"]
