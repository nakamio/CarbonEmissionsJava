package ru.netology.shcherbenko;

import java.util.List;

/** Вычисляет среднее арифметическое. */
public class AverageCalc extends Calculation<Double> {
    public AverageCalc() {
        super("Среднее значение");
    }

    @Override
    public double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        int count = 0;
        for (Double value : data) {
            if (value != null) {
                sum += value;
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }
}
