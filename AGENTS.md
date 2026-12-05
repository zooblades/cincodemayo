# Контекст проекта (для ИИ-ассистента)

Мод: **Cinco De Mayo**, id `cinco_de_mayo`, автор **zoo**.
Платформа: Fabric, Minecraft **26.3** (без обфускации, маппингов нет), Java 25, Loom 1.17, Gradle 9.6.0, Fabric API 0.160.5+26.3.

## Структура
- `src/main/java/dev/zoo/cincodemayo/CincoDeMayo.java` - точка входа (ModInitializer).
- `src/main/java/dev/zoo/cincodemayo/PythonRunner.java` - запуск Python-скриптов (ProcessBuilder, асинхронно). Пока нигде не вызывается.
- `src/main/resources/fabric.mod.json` - метаданные мода.
- Скрипты лежат в `config/cinco_de_mayo/scripts/`.

## Правила
- Плагин Loom: `net.fabricmc.fabric-loom`. Зависимости через `implementation`, НЕ `modImplementation`.
- Имена классов Minecraft - официальные Mojang (unobfuscated), не Yarn.
- Не блокировать игровой поток: тяжёлое (процессы, IO) - в отдельных потоках.
- Автора в `fabric.mod.json` (`authors`) не менять.
- Локально не собираем: пуш в `main` запускает GitHub Actions, jar появляется в Releases.
- Не коммитить токены и ключи.
