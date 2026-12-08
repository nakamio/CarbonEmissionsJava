package ru.netology.shcherbenko;

/** Преобразует одну строку CSV в объект CarbonEmission. */
public class CarbonEmissionParser {
    private static final int EXPECTED_COLUMNS = 5;

    /** Разбирает строку CSV; номер строки нужен для понятного сообщения об ошибке. */
    public CarbonEmission parseLine(String line, int lineNumber) {
        String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
        if (values.length != EXPECTED_COLUMNS) {
            throw new IllegalArgumentException("Ожидалось 5 колонок, получено " + values.length);
        }

        String country = clean(values[0]);
        String region = clean(values[1]);
        String date = clean(values[2]);
        Double kilotons = parseNumber(values[3]);
        Double perCapita = parseNumber(values[4]);

        if (country.isEmpty() || region.isEmpty() || date.isEmpty()
                || kilotons == null || perCapita == null) {
            throw new IllegalArgumentException("В строке есть пустые обязательные поля");
        }

        // В датасете одна запись на страну и год, поэтому эта комбинация уникальна.
        String id = country + "_" + date;
        return new CarbonEmission(id, country, region, date, kilotons, perCapita);
    }

    /** Убирает пробелы и внешние кавычки из значения CSV. */
    private String clean(String value) {
        String result = value.trim();
        if (result.startsWith("\"") && result.endsWith("\"") && result.length() >= 2) {
            result = result.substring(1, result.length() - 1).replace("\"\"", "\"");
        }
        return result;
    }

    /** Преобразует числовое поле; возвращает null, если поле пустое или некорректное. */
    private Double parseNumber(String value) {
        String cleaned = clean(value);
        if (cleaned.isEmpty()) {
            return null;
        }
        return Double.parseDouble(cleaned);
    }
}
