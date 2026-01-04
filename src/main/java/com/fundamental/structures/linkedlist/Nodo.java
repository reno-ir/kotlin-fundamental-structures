package com.fundamental.structures.linkedlist;

/**
 * Nodo simple para lista enlazada: contiene un valor y referencia al siguiente nodo.
 */
public class Nodo<T> {
    T value;
    Nodo<T> next;

    public Nodo(T value) {
        this.value = value;
        this.next = null;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public Nodo<T> getNext() {
        return next;
    }

    public void setNext(Nodo<T> next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
