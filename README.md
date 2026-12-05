# Cinco De Mayo
Пустой Fabric-мод для Minecraft 26.3 (автор: zoo). Заготовка для запуска Python-программ.

Требования: JDK 25, Gradle 9.6.0, Loom 1.17.

Сборка:
    gradle wrapper --gradle-version 9.6.0   # один раз
    ./gradlew build                          # jar в build/libs/
    ./gradlew runClient                      # тестовый запуск

Скрипты: config/cinco_de_mayo/scripts/. Запуск: PythonRunner.run(path, args...).
