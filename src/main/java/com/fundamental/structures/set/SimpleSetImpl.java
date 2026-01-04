package com.fundamental.structures.set;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * Implementación simple de SimpleSet usando ArrayList como almacenamiento.
 * Permite {@code null} como elemento y usa Objects.equals para comparaciones.
 */
public class SimpleSetImpl<T> implements SimpleSet<T> {

    private final List<T> elements;

    public SimpleSetImpl() {
        this.elements = new ArrayList<>();
    }

    @Override
    public void add(T element) {
        if (!contains(element)) {
            elements.add(element);
        }
    }

    @Override
    public boolean remove(T element) {
        for (int i = 0; i < elements.size(); i++) {
            if (Objects.equals(elements.get(i), element)) {
                elements.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(T element) {
        for (T e : elements) {
            if (Objects.equals(e, element)) return true;
        }
        return false;
    }

    @Override
    public int size() {
        return elements.size();
    }

    @Override
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public void clear() {
        elements.clear();
    }

    @Override
    public SimpleSet<T> union(SimpleSet<T> other) {
        SimpleSetImpl<T> result = new SimpleSetImpl<>();
        for (T e : this) result.add(e);
        for (T e : other) result.add(e);
        return result;
    }

    @Override
    public SimpleSet<T> intersection(SimpleSet<T> other) {
        SimpleSetImpl<T> result = new SimpleSetImpl<>();
        for (T e : this) {
            if (other.contains(e)) result.add(e);
        }
        return result;
    }

    @Override
    public Iterator<T> iterator() {
        return elements.iterator();
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}
