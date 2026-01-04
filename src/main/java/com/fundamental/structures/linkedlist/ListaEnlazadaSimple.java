package com.fundamental.structures.linkedlist;

import java.util.Iterator;

/**
 * Contrato para una lista enlazada simple genérica.
 * Nota: los detalles de implementación (por ejemplo si se permite null o si
 * remove lanza excepción) se documentarán en la implementación concreta.
 */
public interface ListaEnlazadaSimple<T> extends Iterable<T> {

    /**
     * Inserta el elemento al inicio de la lista.
     * Complejidad esperada: O(1).
     */
    void addFirst(T element);

    /**
     * Inserta el elemento al final de la lista.
     * Complejidad esperada: O(1) si la implementación mantiene referencia a tail, O(n) en otro caso.
     */
    void addLast(T element);

    /**
     * Elimina y devuelve el primer elemento de la lista.
     * Si la lista está vacía puede lanzar NoSuchElementException según la implementación.
     * Complejidad esperada: O(1).
     */
    T removeFirst();

    /**
     * Elimina y devuelve el último elemento de la lista.
     * En una lista simple esto puede ser O(n); una implementación doble puede hacerlo O(1).
     */
    T removeLast();

    /**
     * Elimina la primera aparición del elemento dado.
     * Devuelve true si el elemento fue encontrado y removido, false si no existía.
     * Complejidad esperada: O(n).
     */
    boolean remove(T element);

    /**
     * Devuelve el elemento en la posición index (0-based).
     * Lanzará IndexOutOfBoundsException si el índice no es válido.
     * Complejidad esperada: O(n).
     */
    T get(int index);

    /**
     * Devuelve true si la lista contiene el elemento dado (usa equals en la implementación).
     * Complejidad esperada: O(n).
     */
    boolean contains(T element);

    /**
     * Devuelve el número de elementos en la lista. O(1) si la implementación mantiene un contador.
     */
    int size();

    /**
     * Devuelve true si la lista está vacía. O(1).
     */
    boolean isEmpty();

    /**
     * Elimina todos los elementos de la lista y ayuda al recolector de basura desconectando referencias.
     * Complejidad esperada: O(n).
     */
    void clear();

    /**
     * Devuelve un iterador para recorrer la lista en orden desde el head.
     */
    @Override
    Iterator<T> iterator();
}
