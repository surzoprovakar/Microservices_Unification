FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/rmgenout-service19-1.0.jar /app/service19.jar
EXPOSE 8099
ENTRYPOINT ["java", "-jar", "service19.jar"]
