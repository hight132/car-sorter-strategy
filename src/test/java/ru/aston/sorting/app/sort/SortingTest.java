package ru.aston.sorting.app.sort;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class SortingTest {

    private List<Car> sampleCars() {
        return new ArrayList<>(List.of(
                Car.builder().power(300).model("BMW").year(2020).build(),
                Car.builder().power(250).model("Audi").year(2018).build(),
                Car.builder().power(450).model("Tesla").year(2023).build(),
                Car.builder().power(80).model("Lada").year(2010).build()
        ));
    }

    private List<SortStrategy<Car>> allStrategies() {
        return List.of(
                new BubbleSortStrategy<>(),
                new SelectionSortStrategy<>(),
                new InsertionSortStrategy<>()
        );
    }

    // ============ ПУЗЫРЬКОВАЯ ============

    @Test
    void bubble_byPower() {
        List<Car> cars = sampleCars();
        new BubbleSortStrategy<Car>().sort(cars, CarComparators.BY_POWER);
        Assertions.assertEquals(80, cars.get(0).getPower());
        Assertions.assertEquals(250, cars.get(1).getPower());
        Assertions.assertEquals(300, cars.get(2).getPower());
        Assertions.assertEquals(450, cars.get(3).getPower());
    }

    @Test
    void bubble_byModel() {
        List<Car> cars = sampleCars();
        new BubbleSortStrategy<Car>().sort(cars, CarComparators.BY_MODEL);
        Assertions.assertEquals("Audi", cars.get(0).getModel());
        Assertions.assertEquals("BMW", cars.get(1).getModel());
        Assertions.assertEquals("Lada", cars.get(2).getModel());
        Assertions.assertEquals("Tesla", cars.get(3).getModel());
    }

    @Test
    void bubble_byYear() {
        List<Car> cars = sampleCars();
        new BubbleSortStrategy<Car>().sort(cars, CarComparators.BY_YEAR);
        Assertions.assertEquals(2010, cars.get(0).getYear());
        Assertions.assertEquals(2018, cars.get(1).getYear());
        Assertions.assertEquals(2020, cars.get(2).getYear());
        Assertions.assertEquals(2023, cars.get(3).getYear());
    }

    // ============ ВЫБОР ============

    @Test
    void selection_byPower() {
        List<Car> cars = sampleCars();
        new SelectionSortStrategy<Car>().sort(cars, CarComparators.BY_POWER);
        Assertions.assertEquals(80, cars.get(0).getPower());
        Assertions.assertEquals(250, cars.get(1).getPower());
        Assertions.assertEquals(300, cars.get(2).getPower());
        Assertions.assertEquals(450, cars.get(3).getPower());
    }

    @Test
    void selection_byModel() {
        List<Car> cars = sampleCars();
        new SelectionSortStrategy<Car>().sort(cars, CarComparators.BY_MODEL);
        Assertions.assertEquals("Audi", cars.get(0).getModel());
        Assertions.assertEquals("BMW", cars.get(1).getModel());
        Assertions.assertEquals("Lada", cars.get(2).getModel());
        Assertions.assertEquals("Tesla", cars.get(3).getModel());
    }

    @Test
    void selection_byYear() {
        List<Car> cars = sampleCars();
        new SelectionSortStrategy<Car>().sort(cars, CarComparators.BY_YEAR);
        Assertions.assertEquals(2010, cars.get(0).getYear());
        Assertions.assertEquals(2018, cars.get(1).getYear());
        Assertions.assertEquals(2020, cars.get(2).getYear());
        Assertions.assertEquals(2023, cars.get(3).getYear());
    }

    // ============ ВСТАВКИ ============

    @Test
    void insertion_byPower() {
        List<Car> cars = sampleCars();
        new InsertionSortStrategy<Car>().sort(cars, CarComparators.BY_POWER);
        Assertions.assertEquals(80, cars.get(0).getPower());
        Assertions.assertEquals(250, cars.get(1).getPower());
        Assertions.assertEquals(300, cars.get(2).getPower());
        Assertions.assertEquals(450, cars.get(3).getPower());
    }

    @Test
    void insertion_byModel() {
        List<Car> cars = sampleCars();
        new InsertionSortStrategy<Car>().sort(cars, CarComparators.BY_MODEL);
        Assertions.assertEquals("Audi", cars.get(0).getModel());
        Assertions.assertEquals("BMW", cars.get(1).getModel());
        Assertions.assertEquals("Lada", cars.get(2).getModel());
        Assertions.assertEquals("Tesla", cars.get(3).getModel());
    }

    @Test
    void insertion_byYear() {
        List<Car> cars = sampleCars();
        new InsertionSortStrategy<Car>().sort(cars, CarComparators.BY_YEAR);
        Assertions.assertEquals(2010, cars.get(0).getYear());
        Assertions.assertEquals(2018, cars.get(1).getYear());
        Assertions.assertEquals(2020, cars.get(2).getYear());
        Assertions.assertEquals(2023, cars.get(3).getYear());
    }

    // ============ ГРАНИЧНЫЕ СЛУЧАИ ============

    @Test
    void emptyCollection() {
        for (SortStrategy<Car> strategy : allStrategies()) {
            List<Car> cars = new ArrayList<>();
            strategy.sort(cars, CarComparators.BY_POWER);
            Assertions.assertTrue(cars.isEmpty(), "Список должен остаться пустым: " + strategy.getClass().getSimpleName());
        }
    }

    @Test
    void singleCar() {
        for (SortStrategy<Car> strategy : allStrategies()) {
            Car only = Car.builder().power(300).model("BMW").year(2020).build();
            List<Car> cars = new ArrayList<>(List.of(only));
            strategy.sort(cars, CarComparators.BY_POWER);
            Assertions.assertEquals(1, cars.size());
            Assertions.assertEquals(only, cars.get(0));
        }
    }

    @Test
    void duplicates_bubble() {
        List<Car> cars = new ArrayList<>(List.of(
                Car.builder().power(100).model("A").year(2020).build(),
                Car.builder().power(100).model("A").year(2020).build(),
                Car.builder().power(50).model("B").year(2010).build()
        ));
        new BubbleSortStrategy<Car>().sort(cars, CarComparators.BY_POWER);
        Assertions.assertEquals(50, cars.get(0).getPower());
        Assertions.assertEquals(100, cars.get(1).getPower());
        Assertions.assertEquals(100, cars.get(2).getPower());
    }

    @Test
    void duplicates_selection() {
        List<Car> cars = new ArrayList<>(List.of(
                Car.builder().power(100).model("A").year(2020).build(),
                Car.builder().power(100).model("A").year(2020).build(),
                Car.builder().power(50).model("B").year(2010).build()
        ));
        new SelectionSortStrategy<Car>().sort(cars, CarComparators.BY_POWER);
        Assertions.assertEquals(50, cars.get(0).getPower());
        Assertions.assertEquals(100, cars.get(1).getPower());
        Assertions.assertEquals(100, cars.get(2).getPower());
    }

    @Test
    void duplicates_insertion() {
        List<Car> cars = new ArrayList<>(List.of(
                Car.builder().power(100).model("A").year(2020).build(),
                Car.builder().power(100).model("A").year(2020).build(),
                Car.builder().power(50).model("B").year(2010).build()
        ));
        new InsertionSortStrategy<Car>().sort(cars, CarComparators.BY_POWER);
        Assertions.assertEquals(50, cars.get(0).getPower());
        Assertions.assertEquals(100, cars.get(1).getPower());
        Assertions.assertEquals(100, cars.get(2).getPower());
    }
}