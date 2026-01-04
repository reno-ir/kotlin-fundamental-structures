package com.fundamental.structures.linkedlist;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

// Implementación paso a paso de la lista enlazada simple.
public class SinglyLinkedList<T> implements ListaEnlazadaSimple<T> {

    // Campos internos para gestionar la lista
    private Nodo<T> head;
    private Nodo<T> tail;
    private int size;
    private int modCount;

    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
        this.modCount = 0;
    }

    @Override
    public void addFirst(T element) {
        Nodo<T> node = new Nodo<>(element);
        node.setNext(head);
        head = node;
        if (tail == null) {
            tail = head;
        }
        size++;
        modCount++;
    }

    @Override
    public void addLast(T element) {
        Nodo<T> node = new Nodo<>(element);
        if (tail == null) {
            // lista vacía
            head = tail = node;
        } else {
            tail.setNext(node);
            tail = node;
        }
        size++;
        modCount++;
    }

    @Override
    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("La lista está vacía");
        T val = head.getValue();
        head = head.getNext();
        if (head == null) {
            tail = null;
        }
        size--;
        modCount++;
        return val;
    }

    @Override
    public T removeLast() {
        if (head == null) throw new NoSuchElementException("La lista está vacía");
        if (head == tail) {
            // un solo elemento
            T val = head.getValue();
            head = tail = null;
            size--;
            modCount++;
            return val;
        }
        // recorrer hasta el penúltimo
        Nodo<T> cur = head;
        while (cur.getNext() != tail) {
            cur = cur.getNext();
        }
        T val = tail.getValue();
        tail = cur;
        tail.setNext(null);
        size--;
        modCount++;
        return val;
    }

    @Override
    public boolean remove(T element) {
        Nodo<T> prev = null;
        Nodo<T> cur = head;
        while (cur != null) {
            if (Objects.equals(cur.getValue(), element)) {
                // encontrado: eliminar
                if (prev == null) {
                    // eliminar head
                    head = cur.getNext();
                } else {
                    prev.setNext(cur.getNext());
                }
                if (cur == tail) {
                    tail = prev;
                }
                size--;
                modCount++;
                return true;
            }
            prev = cur;
            cur = cur.getNext();
        }
        return false; // no encontrado
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Index: " + index);
        Nodo<T> cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.getNext();
        }
        return cur.getValue();
    }

    @Override
    public boolean contains(T element) {
        Nodo<T> cur = head;
        while (cur != null) {
            if (Objects.equals(cur.getValue(), element)) return true;
            cur = cur.getNext();
        }
        return false;
    }

    @Override
    public int size() {
        return size; // implementado
    }

    @Override
    public boolean isEmpty() {
        return size == 0; // implementado
    }

    @Override
    public void clear() {
        Nodo<T> cur = head;
        while (cur != null) {
            Nodo<T> next = cur.getNext();
            cur.setValue(null);
            cur.setNext(null);
            cur = next;
        }
        head = tail = null;
        size = 0;
        modCount++;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> current = head;
            private final int expectedMod = modCount;

            private void checkMod() {
                if (expectedMod != modCount) throw new ConcurrentModificationException();
            }

            @Override
            public boolean hasNext() {
                checkMod();
                return current != null;
            }

            @Override
            public T next() {
                checkMod();
                if (current == null) throw new NoSuchElementException();
                T val = current.getValue();
                current = current.getNext();
                return val;
            }
        };
    }
}
