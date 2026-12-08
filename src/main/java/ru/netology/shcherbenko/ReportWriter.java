package ru.netology.shcherbenko;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/** Формирует текстовый отчёт, выводит его в консоль и сохраняет в файл. */
public class ReportWriter {

    /** Создаёт отчёт по данным сервиса и сохраняет его в указанное место. */
    public void writeReport(CarbonEmissionService service, CarbonEmissionRepository repository,
                            Path outputPath) {
        StringBuilder report = new StringBuilder();
        report.append("ОТЧЁТ ПО ВЫБРОСАМ CO2\n");
        report.append("Источник: Carbon_(CO2)_Emissions_by_Country.csv\n");
        report.append("Количество записей: ").append(repository.size()).append("\n\n");

        report.append(String.format("%-42s %15s%n", "Показатель", "Значение"));
        report.append("------------------------------------------------------------\n");
        report.append(String.format("%-42s %15.2f%n",
                "Средние выбросы на человека, т", service.calculateAverageEmission()));
        report.append(String.format("%-42s %15.2f%n",
                "Максимальные выбросы на человека, т", service.calculateMaximumEmission()));
        report.append(String.format("%-42s %15d%n",
                "Уникальных стран", service.getUniqueCountries().size()));
        report.append(String.format("%-42s %15d%n",
                "Записей за 2019 год", service.findByYear("2019").size()));

        report.append("\nСУММАРНЫЕ ВЫБРОСЫ ПО РЕГИОНАМ (килотонны)\n");
        report.append(String.format("%-18s %20s%n", "Регион", "Выбросы, kt"));
        for (Map.Entry<String, Double> entry : service.calculateEmissionByRegion().entrySet()) {
            report.append(String.format("%-18s %20.2f%n", entry.getKey(), entry.getValue()));
        }

        report.append("\nСРЕДНИЕ ВЫБРОСЫ НА ЧЕЛОВЕКА ПО РЕГИОНАМ\n");
        report.append(String.format("%-18s %20s%n", "Регион", "Среднее, т"));
        for (String region : service.calculateEmissionByRegion().keySet()) {
            report.append(String.format("%-18s %20.2f%n",
                    region, service.calculateAverageEmission(region)));
        }

        String result = report.toString();
        System.out.println(result);

        try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
            writer.write(result);
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось сохранить отчёт: " + outputPath, e);
        }
    }
}
