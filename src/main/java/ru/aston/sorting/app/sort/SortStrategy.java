package ru.aston.sorting.app.sort;

import java.util.Comparator;
import java.util.List;

public interface SortStrategy<T> {

    void sort(
            List<T> collection,
            Comparator<? super T> comparator
    );
}
