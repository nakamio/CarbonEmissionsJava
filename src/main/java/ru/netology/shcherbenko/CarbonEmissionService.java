package ru.netology.shcherbenko;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Выполняет анализ записей, используя Repository и классы Calculation. */
public class CarbonEmissionService implements CarbonEmissionAnalyzer {
    private final CarbonEmissionRepository repository;
    private final List<Calculation<Double>> calculations = new ArrayList<>();

    public CarbonEmissionService(CarbonEmissionRepository repository) {
        this.repository = repository;
        calculations.add(new AverageCalc());
        calculations.add(new MaxCalc());
        calculations.add(new MinCalc());
    }

    /** Рассчитывает среднее значение выбросов на душу населения по всему датасету. */
    @Override
    public double calculateAverageEmission() {
        return calculateAverageEmission(null);
    }

    /** Перегруженный метод: рассчитывает среднее значение для региона или всего датасета. */
    @Override
    public double calculateAverageEmission(String region) {
        List<Double> values = new ArrayList<>();
        for (CarbonEmission record : repository.findAll()) {
            if (region == null || record.getRegion().equalsIgnoreCase(region)) {
                values.add(record.getMetricTonsPerCapita());
            }
        }
        return calculations.get(0).calculate(values);
    }

    /** Находит максимальные выбросы на душу населения среди всех записей. */
    @Override
    public double calculateMaximumEmission() {
        List<Double> values = collectPerCapitaValues(repository.findAll());
        return calculations.get(1).calculate(values);
    }

    /** Возвращает уникальные названия стран. */
    @Override
    public Set<String> getUniqueCountries() {
        Set<String> countries = new LinkedHashSet<>();
        for (CarbonEmission record : repository.findAll()) {
            countries.add(record.getCountry());
        }
        return countries;
    }

    /** Возвращает все записи выбранного региона. */
    @Override
    public List<CarbonEmission> findByRegion(String region) {
        List<CarbonEmission> result = new ArrayList<>();
        for (CarbonEmission record : repository.findAll()) {
            if (record.getRegion().equalsIgnoreCase(region)) {
                result.add(record);
            }
        }
        return result;
    }

    /** Суммирует выбросы CO2 в килотоннах по каждому региону. */
    @Override
    public Map<String, Double> calculateEmissionByRegion() {
        Map<String, Double> result = new LinkedHashMap<>();
        for (CarbonEmission record : repository.findAll()) {
            String region = record.getRegion();
            result.put(region, result.getOrDefault(region, 0.0) + record.getKilotonsOfCo2());
        }
        return result;
    }

    /** Возвращает все записи за год, указаный в дате (например, 2019). */
    @Override
    public List<CarbonEmission> findByYear(String year) {
        List<CarbonEmission> result = new ArrayList<>();
        for (CarbonEmission record : repository.findAll()) {
            if (record.getDate().endsWith(year)) {
                result.add(record);
            }
        }
        return result;
    }

    /** Собирает значения выбросов на душу населения в отдельный список. */
    private List<Double> collectPerCapitaValues(List<CarbonEmission> records) {
        List<Double> values = new ArrayList<>();
        for (CarbonEmission record : records) {
            values.add(record.getMetricTonsPerCapita());
        }
        return values;
    }
}
