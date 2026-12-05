package dev.zoo.cincodemayo;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CincoDeMayo implements ModInitializer {
    public static final String MOD_ID = "cinco_de_mayo";
    public static final Logger LOGGER = LoggerFactory.getLogger("Cinco De Mayo");

    /** config/cinco_de_mayo/scripts - сюда в будущем кладутся .py файлы. */
    public static Path scriptsDir;

    @Override
    public void onInitialize() {
        scriptsDir = FabricLoader.getInstance().getConfigDir()
                .resolve(MOD_ID).resolve("scripts");
        try {
            Files.createDirectories(scriptsDir);
        } catch (IOException e) {
            LOGGER.error("Не удалось создать папку скриптов: {}", scriptsDir, e);
        }

        // Пока мод пустой: ничего не запускается автоматически.
        // Пример на будущее:
        //   PythonRunner.run(scriptsDir.resolve("hello.py"));
        LOGGER.info("Cinco De Mayo загружен (автор: zoo). Папка скриптов: {}", scriptsDir);
    }
}
