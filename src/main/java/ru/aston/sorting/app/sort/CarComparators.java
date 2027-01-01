package ru.aston.sorting.app.sort;

import java.util.Comparator;

public class CarComparators {

    public static final Comparator<Car> BY_POWER =
            Comparator.comparingInt(Car::getPower);

    public static final Comparator<Car> BY_MODEL =
            Comparator.comparing(
                    Car::getModel,
                    String.CASE_INSENSITIVE_ORDER
            );

    public static final Comparator<Car> BY_YEAR =
            Comparator.comparingInt(Car::getYear);
}
