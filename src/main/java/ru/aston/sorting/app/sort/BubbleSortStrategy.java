package ru.aston.sorting.app.sort;

import java.util.Comparator;
import java.util.List;

public class BubbleSortStrategy<T> implements SortStrategy<T> {

    @Override
    public void sort(List<T> cars, Comparator<? super T> comparator) {
        for (int i = 0; i < cars.size() - 1; i++) {
            for (int j = 0; j < cars.size() - 1 - i; j++) {
                if (comparator.compare(cars.get(j), cars.get(j + 1)) > 0) {
                    T tmp = cars.get(j);
                    cars.set(j, cars.get(j + 1));
                    cars.set(j + 1, tmp);
                }
            }
        }
    }
}
