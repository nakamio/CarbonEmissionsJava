package ru.netology.shcherbenko;

/**
 * Модель одной записи о выбросах углекислого газа в стране за год.
 */
public class CarbonEmission {
    public static final String DATASET_NAME = "Carbon emissions by country";

    private String id;
    private String country;
    private String region;
    private String date;
    private Double kilotonsOfCo2;
    private Double metricTonsPerCapita;

    public CarbonEmission() {
    }

    public CarbonEmission(String id, String country, String region, String date,
                          Double kilotonsOfCo2, Double metricTonsPerCapita) {
        this.id = id;
        this.country = country;
        this.region = region;
        this.date = date;
        this.kilotonsOfCo2 = kilotonsOfCo2;
        this.metricTonsPerCapita = metricTonsPerCapita;
    }

    /** Возвращает уникальный идентификатор записи. */
    public String getId() { return id; }
    /** Устанавливает уникальный идентификатор записи. */
    public void setId(String id) { this.id = id; }

    /** Возвращает название страны. */
    public String getCountry() { return country; }
    /** Устанавливает название страны. */
    public void setCountry(String country) { this.country = country; }

    /** Возвращает регион страны. */
    public String getRegion() { return region; }
    /** Устанавливает регион страны. */
    public void setRegion(String region) { this.region = region; }

    /** Возвращает дату записи в исходном формате CSV. */
    public String getDate() { return date; }
    /** Устанавливает дату записи. */
    public void setDate(String date) { this.date = date; }

    /** Возвращает выбросы CO2 в килотоннах. */
    public Double getKilotonsOfCo2() { return kilotonsOfCo2; }
    /** Устанавливает выбросы CO2 в килотоннах. */
    public void setKilotonsOfCo2(Double kilotonsOfCo2) { this.kilotonsOfCo2 = kilotonsOfCo2; }

    /** Возвращает выбросы CO2 на душу населения. */
    public Double getMetricTonsPerCapita() { return metricTonsPerCapita; }
    /** Устанавливает выбросы CO2 на душу населения. */
    public void setMetricTonsPerCapita(Double metricTonsPerCapita) {
        this.metricTonsPerCapita = metricTonsPerCapita;
    }

    /** Возвращает текстовое представление записи. */
    @Override
    public String toString() {
        return String.format("%s (%s), %s: %.2f kt, %.2f t/person",
                country, region, date, kilotonsOfCo2, metricTonsPerCapita);
    }
}
