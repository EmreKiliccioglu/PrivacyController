FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app
COPY target/privacy-control-0.0.1-SNAPSHOT.jar app.jar
CMD ["java", "-jar", "app.jar"]