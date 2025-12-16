# Official OpenJDK replacement
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY target/student-app-1.0-SNAPSHOT.jar app.jar

CMD ["java", "-jar", "app.jar"]
