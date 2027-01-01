package ru.aston.sorting.model;

import java.time.Year;

public final class CarValidator {
    private CarValidator(){}

    public static void validate(int power, String model, int year){
        if (power <= 0){
            throw new IllegalArgumentException("Мощность должна быть положительным числом");
        }

        if(model == null || model.isEmpty()){
            throw new IllegalArgumentException("Модель не должна быть null или пустой строкой");
        }

        if(model.contains(";") || model.contains("\n") || model.contains("\r")){
            throw new IllegalArgumentException("модель не должна содержать разделитель ; и переносы строк");
        }

        if(year < 1886 || year > Year.now().getValue()){
            throw new IllegalArgumentException("Год выпуска должен быть не меньше 1886 года и не больше текущего года");
        }
    }
}
