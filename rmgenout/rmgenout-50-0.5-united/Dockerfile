FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
VOLUME /tmp
COPY target/rmgenout-1.0.jar /app/united.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "united.jar"]