# 1. Базовый образ с JDK
FROM eclipse-temurin:17-jdk-alpine

# 2. Указываем рабочую директорию
WORKDIR Bank

# 3. Копируем собранный jar внутрь контейнера
COPY target/Bank-0.0.1-SNAPSHOT.jar app.jar

# 4. Указываем порт, который слушает приложение
EXPOSE 8080

# 5. Запускаем Spring Boot приложение
ENTRYPOINT ["java", "-jar", "app.jar"]
