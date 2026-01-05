package com.fundamental.structures.hashmap;

import java.util.Objects;

/**
 * Esqueleto de una tabla hash simple con encadenamiento por listas en cada bucket.
 * Permite null como clave y valor; la clave null se mapea al bucket 0.
 */
public class SimpleHashMap<K, V> {

    /** Entrada en la lista encadenada de cada bucket */
    static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Entry<K, V>[] buckets;
    private int capacity;
    private final float loadFactor;
    private int threshold;
    private int size;

    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    @SuppressWarnings("unchecked")
    public SimpleHashMap(int initialCapacity, float loadFactor) {
        this.capacity = Math.max(1, initialCapacity);
        this.loadFactor = loadFactor;
        this.buckets = (Entry<K, V>[]) new Entry[this.capacity];
        this.threshold = (int) (this.capacity * this.loadFactor);
        this.size = 0;
    }

    public SimpleHashMap(int initialCapacity) {
        this(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    public SimpleHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    /** Calcula hash no negativo para la key (null -> 0) */
    private int hash(Object key) {
        return (key == null) ? 0 : (key.hashCode() & 0x7fffffff);
    }

    /** Devuelve el índice del bucket para una key */
    private int indexFor(Object key) {
        return hash(key) % capacity;
    }

    // --- Firma de métodos públicos ---

    /** Inserta o actualiza un par clave-valor. */
    public V put(K key, V value) {
        // si la clave ya existe, actualizar
        int idx = indexFor(key);
        for (Entry<K, V> e = buckets[idx]; e != null; e = e.next) {
            if (Objects.equals(e.key, key)) {
                V old = e.value;
                e.value = value;
                return old;
            }
        }
        // rehash si fuera necesario antes de insertar
        if (size + 1 > threshold) {
            rehash();
            idx = indexFor(key);
        }
        Entry<K, V> newEntry = new Entry<>(key, value, buckets[idx]);
        buckets[idx] = newEntry;
        size++;
        return null;
    }

    /** Devuelve el valor asociado a la clave, o null si no existe. */
    public V get(K key) {
        int idx = indexFor(key);
        for (Entry<K, V> e = buckets[idx]; e != null; e = e.next) {
            if (Objects.equals(e.key, key)) return e.value;
        }
        return null;
    }

    /** Elimina el par para la clave dada; devuelve el valor anterior o null si no existía. */
    public V remove(K key) {
        int idx = indexFor(key);
        Entry<K, V> prev = null;
        Entry<K, V> cur = buckets[idx];
        while (cur != null) {
            if (Objects.equals(cur.key, key)) {
                V old = cur.value;
                if (prev == null) {
                    buckets[idx] = cur.next;
                } else {
                    prev.next = cur.next;
                }
                size--;
                return old;
            }
            prev = cur;
            cur = cur.next;
        }
        return null;
    }

    /** Comprueba si el mapa contiene la clave indicada. */
    public boolean containsKey(K key) {
        int idx = indexFor(key);
        for (Entry<K, V> e = buckets[idx]; e != null; e = e.next) {
            if (Objects.equals(e.key, key)) return true;
        }
        return false;
    }

    /** Número de entradas en el mapa. */
    public int size() {
        return size;
    }

    /** True si no hay entradas. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Vacía el mapa. */
    @SuppressWarnings("unchecked")
    public void clear() {
        this.buckets = (Entry<K, V>[]) new Entry[this.capacity];
        this.size = 0;
    }

    // Rehash real: duplica capacidad y reubica entradas
    @SuppressWarnings("unchecked")
    private void rehash() {
        int newCapacity = capacity * 2;
        Entry<K, V>[] old = buckets;
        Entry<K, V>[] newBuckets = (Entry<K, V>[]) new Entry[newCapacity];
        // mover entradas
        for (int i = 0; i < old.length; i++) {
            Entry<K, V> e = old[i];
            while (e != null) {
                Entry<K, V> next = e.next;
                int idx = (e.key == null) ? 0 : (e.key.hashCode() & 0x7fffffff) % newCapacity;
                e.next = newBuckets[idx];
                newBuckets[idx] = e;
                e = next;
            }
        }
        this.buckets = newBuckets;
        this.capacity = newCapacity;
        this.threshold = (int) (newCapacity * this.loadFactor);
    }
}
