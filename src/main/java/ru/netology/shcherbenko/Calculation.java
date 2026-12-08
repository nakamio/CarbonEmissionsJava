package ru.netology.shcherbenko;

import java.util.List;

/** Базовый класс для расчётов над списком чисел. */
public abstract class Calculation<T extends Number> {
    private final String name;

    public Calculation(String name) {
        this.name = name;
    }

    /** Возвращает название расчёта. */
    public String getName() {
        return name;
    }

    /** Выполняет расчёт над переданными значениями. */
    public abstract double calculate(List<T> data);

    /** Печатает название расчёта и его результат. */
    public void print(List<T> data) {
        System.out.printf("%-28s %.2f%n", name, calculate(data));
    }
}
