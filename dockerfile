FROM eclipse-temurin:11

WORKDIR /app

COPY target/student-app-1.0.jar app.jar

CMD ["java", "-jar", "app.jar"]