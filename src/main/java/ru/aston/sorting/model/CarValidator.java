package ru.aston.sorting.model;

public final class CarValidator {
    private CarValidator() {}

    public static void validate(int power, String model, int year) {
        if (power <= 0) {
            throw new IllegalArgumentException("power must be > 0");
        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("model must not be blank");
        }
        if (year < 1886 || year > 2100) {
            throw new IllegalArgumentException("year out of range");
        }
    }
}