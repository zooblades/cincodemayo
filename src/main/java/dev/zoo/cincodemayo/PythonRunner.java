package dev.zoo.cincodemayo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Заготовка для запуска Python-программ из мода.
 * Сейчас нигде не вызывается.
 */
public final class PythonRunner {
    private PythonRunner() {}

    /** Команда интерпретатора: "python" на Windows, "python3" на Linux/macOS. */
    public static String interpreter() {
        String custom = System.getProperty("cincodemayo.python");
        if (custom != null && !custom.isBlank()) return custom;
        return System.getProperty("os.name").toLowerCase().contains("win") ? "python" : "python3";
    }

    /**
     * Запускает скрипт асинхронно (не блокирует игровой поток).
     * Строки stdout/stderr пишутся в лог. Результат - код выхода.
     */
    public static CompletableFuture<Integer> run(Path script, String... args) {
        return CompletableFuture.supplyAsync(() -> {
            List<String> cmd = new ArrayList<>();
            cmd.add(interpreter());
            cmd.add(script.toAbsolutePath().toString());
            cmd.addAll(List.of(args));

            try {
                Process p = new ProcessBuilder(cmd)
                        .directory(script.toAbsolutePath().getParent().toFile())
                        .redirectErrorStream(true)
                        .start();

                try (BufferedReader r = new BufferedReader(
                        new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = r.readLine()) != null) {
                        CincoDeMayo.LOGGER.info("[py] {}", line);
                    }
                }
                int code = p.waitFor();
                CincoDeMayo.LOGGER.info("Python завершился с кодом {}", code);
                return code;
            } catch (IOException e) {
                CincoDeMayo.LOGGER.error("Не удалось запустить Python: {}", cmd, e);
                return -1;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return -1;
            }
        });
    }
}
