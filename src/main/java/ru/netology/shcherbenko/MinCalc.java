package ru.netology.shcherbenko;

import java.util.List;

/** Находит минимальное значение в списке. */
public class MinCalc extends Calculation<Double> {
    public MinCalc() {
        super("Минимальное значение");
    }

    @Override
    public double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        Double min = null;
        for (Double value : data) {
            if (value != null && (min == null || value < min)) {
                min = value;
            }
        }
        return min == null ? 0.0 : min;
    }
}
