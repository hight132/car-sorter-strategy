package ru.aston.sorting.app.sort;

import java.util.Comparator;
import java.util.List;

public class InsertionSortStrategy<T> implements SortStrategy<T> {

    @Override
    public void sort(List<T> collection, Comparator<? super T> comparator) {
        for (int i = 1; i < collection.size(); i++) {
            T key = collection.get(i);
            int j = i - 1;

            while (j >= 0 && comparator.compare(collection.get(j), key) > 0) {
                collection.set(j + 1, collection.get(j));
                j--;
            }

            collection.set(j + 1, key);
        }
    }
}