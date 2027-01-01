package ru.aston.sorting.app.sort;

import java.util.Comparator;
import java.util.List;

public class SortingContext<T> {

    private SortStrategy<T> strategy;

    public void setStrategy(SortStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public void sort(List<T> collection, Comparator<? super T> comparator) {
        strategy.sort(collection, comparator);
    }
}
