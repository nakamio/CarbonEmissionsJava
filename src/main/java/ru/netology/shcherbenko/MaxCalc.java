package ru.netology.shcherbenko;

import java.util.List;

/** Находит максимальное значение в списке. */
public class MaxCalc extends Calculation<Double> {
    public MaxCalc() {
        super("Максимальное значение");
    }

    @Override
    public double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        Double max = null;
        for (Double value : data) {
            if (value != null && (max == null || value > max)) {
                max = value;
            }
        }
        return max == null ? 0.0 : max;
    }
}
