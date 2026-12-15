package ru.spbstu.lab3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class DictionaryLoader {


    public Map<String, String> load(Path path)
            throws FileReadException, InvalidFileFormatException {
        List<String> lines;

        try {
            lines = Files.readAllLines(path);
        } catch (IOException | SecurityException e) {
            throw new FileReadException("Не удалось прочитать файл: " + path, e);
        }

        return parse(lines);
    }

    public Map<String, String> loadDefault()
            throws FileReadException, InvalidFileFormatException {
        List<String> lines;

        try (InputStream stream = getClass().getResourceAsStream("/dictionary.txt")) {
            if (stream == null) {
                throw new IOException("Встроенный словарь не найден");
            }

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                lines = reader.lines().toList();
            }

        } catch (IOException | java.io.UncheckedIOException e) {
            throw new FileReadException("Не удалось прочитать встроенный словарь", e);
        }

        return parse(lines);
    }

    private Map<String, String> parse(List<String> lines)
            throws InvalidFileFormatException {
        Map<String, String> dictionary = new HashMap<>();

        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split("\\|", -1);
            if (parts.length != 2 || parts[0].isBlank() || parts[1].isBlank()) {
                throw new InvalidFileFormatException("Некорректный формат словаря, строка " + (i + 1));
            }

            String word = parts[0].strip().toLowerCase(Locale.ROOT);
            String translation = parts[1].strip();
            dictionary.put(word, translation);
        }

        return dictionary;
    }
}
