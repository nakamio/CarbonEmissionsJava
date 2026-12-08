package ru.netology.shcherbenko;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Читает CSV-файл из папки resources и возвращает строки. */
public class CarbonEmissionReader {

    /** Читает все строки ресурса; первая строка содержит заголовки CSV. */
    public List<String> readFile(String resourceName) {
        List<String> lines = new ArrayList<>();
        InputStream inputStream = CarbonEmissionReader.class.getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new IllegalArgumentException("Файл не найден в resources: " + resourceName);
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать CSV-файл", e);
        }
        return lines;
    }
}
