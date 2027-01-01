package ru.aston.sorting.app.sort;

import java.util.Comparator;
import java.util.List;

public class SelectionSortStrategy<T> implements SortStrategy<T> {
    @Override
    public void sort(List<T> cars, Comparator<? super T> comparator) {
        for (int i = 0; i < cars.size(); i++) {
            for (int j = i + 1; j < cars.size(); j++) {
                T x = cars.get(i);
                T y = cars.get(j);

                int result = comparator.compare(x, y);

                if (result > 0) {
                    cars.set(i, y);
                    cars.set(j, x);
                }
            }
        }
    }
}
