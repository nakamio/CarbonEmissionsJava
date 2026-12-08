package ru.netology.shcherbenko;

import java.nio.file.Path;
import java.util.List;

/** Точка входа: загружает CSV, запускает анализ и формирует отчёт. */
public class Main {
    private static final String CSV_RESOURCE = "/Carbon_(CO2)_Emissions_by_Country.csv";

    public static void main(String[] args) {
        CarbonEmissionReader reader = new CarbonEmissionReader();
        CarbonEmissionParser parser = new CarbonEmissionParser();
        CarbonEmissionRepository repository = new CarbonEmissionRepository();

        List<String> lines = reader.readFile(CSV_RESOURCE);
        int loadedRecords = 0;

        // Первая строка — заголовок CSV, поэтому начинаем со второй.
        for (int i = 1; i < lines.size(); i++) {
            try {
                CarbonEmission emission = parser.parseLine(lines.get(i), i + 1);
                repository.create(emission);
                loadedRecords++;
            } catch (RuntimeException e) {
                System.err.printf("Строка %d пропущена: %s%n", i + 1, e.getMessage());
            }
        }

        System.out.println("Загружено записей: " + loadedRecords);

        // Демонстрация всех CRUD-операций на первой записи без изменения итоговых данных.
        demonstrateCrud(repository);

        CarbonEmissionService service = new CarbonEmissionService(repository);
        ReportWriter reportWriter = new ReportWriter();
        reportWriter.writeReport(service, repository, Path.of("report.txt"));

        // Демонстрация полиморфизма: разные расчёты вызываются через общий тип.
        List<Double> values = List.of(1.2, 3.4, 2.1, 4.0);
        List<Calculation<Double>> calculations = List.of(
                new AverageCalc(), new MaxCalc(), new MinCalc()
        );
        System.out.println("Проверка расчётов на небольшом списке:");
        for (Calculation<Double> calculation : calculations) {
            calculation.print(values);
        }
    }

    /** Проверяет create, findById, update, delete и findAll на тестовой копии записи. */
    private static void demonstrateCrud(CarbonEmissionRepository repository) {
        List<CarbonEmission> records = repository.findAll();
        if (records.isEmpty()) {
            return;
        }

        CarbonEmission first = repository.findById(records.get(0).getId());
        if (first != null) {
            CarbonEmission updated = new CarbonEmission(
                    first.getId(), first.getCountry(), first.getRegion(), first.getDate(),
                    first.getKilotonsOfCo2(), first.getMetricTonsPerCapita()
            );
            repository.update(updated.getId(), updated);
            repository.delete(updated.getId());
            repository.create(first);
        }
        System.out.println("Проверка Repository: findById, update, delete, findAll выполнены.");
    }
}
