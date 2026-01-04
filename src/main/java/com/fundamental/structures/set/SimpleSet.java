package com.fundamental.structures.set;

import java.util.Iterator;

/**
 * Contrato para un Set simple (colección de elementos únicos).
 *
 * Nota: esta interfaz permite {@code null} como elemento válido. Las implementaciones
 * deben usar {@link java.util.Objects#equals(Object, Object)} para comparaciones seguras.
 */
public interface SimpleSet<T> extends Iterable<T> {

    /**
     * Añade el elemento al conjunto si no existe aún. Si el elemento ya existe, no hace nada.
     * Permite {@code null} como elemento.
     * Complejidad esperada: O(n) en implementación basada en lista.
     */
    void add(T element);

    /**
     * Elimina el elemento del conjunto si existe.
     * @return true si el elemento fue eliminado, false si no existía.
     * Complejidad esperada: O(n).
     */
    boolean remove(T element);

    /**
     * Comprueba si el elemento está presente en el conjunto.
     * Permite {@code null}.
     * Complejidad esperada: O(n).
     */
    boolean contains(T element);

    /**
     * Devuelve el número de elementos en el conjunto. O(1) si la implementación mantiene un contador.
     */
    int size();

    /**
     * True si el conjunto está vacío.
     */
    boolean isEmpty();

    /**
     * Elimina todos los elementos del conjunto.
     */
    void clear();

    /**
     * Devuelve un nuevo conjunto que es la unión de este conjunto y {@code other}.
     * Complejidad esperada en implementación ingenua: O(n*m).
     */
    SimpleSet<T> union(SimpleSet<T> other);

    /**
     * Devuelve un nuevo conjunto que es la intersección de este conjunto y {@code other}.
     * Complejidad esperada en implementación ingenua: O(n*m).
     */
    SimpleSet<T> intersection(SimpleSet<T> other);

    @Override
    Iterator<T> iterator();
}

