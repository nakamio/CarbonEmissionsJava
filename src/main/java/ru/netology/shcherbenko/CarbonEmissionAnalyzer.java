package ru.netology.shcherbenko;

import java.util.List;
import java.util.Map;
import java.util.Set;

/** Контракт методов анализа данных о выбросах CO2. */
public interface CarbonEmissionAnalyzer {
    double calculateAverageEmission();
    double calculateAverageEmission(String region);
    double calculateMaximumEmission();
    Set<String> getUniqueCountries();
    List<CarbonEmission> findByRegion(String region);
    Map<String, Double> calculateEmissionByRegion();
    List<CarbonEmission> findByYear(String year);
}
