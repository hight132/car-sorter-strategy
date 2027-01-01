package ru.aston.sorting.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class CarTest {

    @Test
    void shouldCreateValidCar(){
        Car car = Car.builder().power(150).model("BMW").year(2020).build();

        assertEquals(150, car.getPower());
        assertEquals("BMW", car.getModel());
        assertEquals(2020, car.getYear());
    }

    @Test
    void shouldRejectNegativePower() {
        assertThrows(IllegalArgumentException.class, () -> Car.builder()
                .power(-10)
                .model("BMW")
                .year(2020)
                .build());
    }

    @Test
    void shouldRejectMissingModel() {
        assertThrows(IllegalArgumentException.class, () -> Car.builder()
                .power(150)
                .model(null)
                .year(2020)
                .build());
    }

    @Test
    void shouldRejectInvalidModelCharacters() {
        assertThrows(IllegalArgumentException.class, () -> Car.builder()
                .power(150)
                .model("BMW;X5")
                .year(2020)
                .build());

        assertThrows(IllegalArgumentException.class, () -> Car.builder()
                .power(150)
                .model("BMW\nX5")
                .year(2020)
                .build());

        assertThrows(IllegalArgumentException.class, () -> Car.builder()
                .power(150)
                .model("BMW\rX5")
                .year(2020)
                .build());
    }

    @Test
    void shouldRejectInvalidYear() {
        assertThrows(IllegalArgumentException.class, () -> Car.builder()
                .power(150)
                .model("BMW")
                .year(1885)
                .build());
    }

    @Test
    void shouldConsiderIdenticalCarsEqual() {
        Car car1 = Car.builder().power(150).model("BMW").year(2020).build();
        Car car2 = Car.builder().power(150).model("BMW").year(2020).build();
        assertEquals(car1, car2);
        assertEquals(car1.hashCode(), car2.hashCode());
    }

    @Test
    void shouldConsiderDifferentCarsNotEqual() {
        Car car1 = Car.builder().power(150).model("BMW").year(2020).build();
        Car car2 = Car.builder().power(150).model("Toyota").year(2020).build();
        assertNotEquals(car1, car2);
    }
}
