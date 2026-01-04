package com.fundamental.structures.set;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleSetImplTest {

    @Test
    void testAdd() {
        SimpleSetImpl<String> set = new SimpleSetImpl<>();
        assertEquals(0, set.size());

        set.add("A");
        assertEquals(1, set.size());
        assertTrue(set.contains("A"));

        // agregar duplicado no cambia size
        set.add("A");
        assertEquals(1, set.size());

        // permitir null
        set.add(null);
        assertTrue(set.contains(null));
        assertEquals(2, set.size());
    }

    @Test
    void testRemove() {
        SimpleSetImpl<String> set = new SimpleSetImpl<>();
        set.add("A");
        set.add("B");

        assertTrue(set.remove("A"));
        assertFalse(set.contains("A"));
        assertEquals(1, set.size());

        // eliminar no existente devuelve false
        assertFalse(set.remove("Z"));
    }

    @Test
    void testContains() {
        SimpleSetImpl<Integer> set = new SimpleSetImpl<>();
        set.add(1);
        set.add(2);

        assertTrue(set.contains(1));
        assertFalse(set.contains(3));

        set.add(null);
        assertTrue(set.contains(null));
    }

    @Test
    void testSize() {
        SimpleSetImpl<String> set = new SimpleSetImpl<>();
        assertEquals(0, set.size());
        set.add("X");
        assertEquals(1, set.size());
        set.add("Y");
        assertEquals(2, set.size());
        set.add("X"); // duplicado
        assertEquals(2, set.size());
        set.remove("X");
        assertEquals(1, set.size());
    }

    @Test
    void testIsEmptyAndClear() {
        SimpleSetImpl<String> set = new SimpleSetImpl<>();
        assertTrue(set.isEmpty());
        set.add("A");
        assertFalse(set.isEmpty());
        set.clear();
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }

    @Test
    void testUnion() {
        SimpleSetImpl<String> a = new SimpleSetImpl<>();
        SimpleSetImpl<String> b = new SimpleSetImpl<>();

        a.add("A");
        a.add("B");

        b.add("B");
        b.add("C");

        SimpleSet<String> u = a.union(b);
        assertEquals(3, u.size());
        assertTrue(u.contains("A"));
        assertTrue(u.contains("B"));
        assertTrue(u.contains("C"));
    }

    @Test
    void testIntersection() {
        SimpleSetImpl<String> a = new SimpleSetImpl<>();
        SimpleSetImpl<String> b = new SimpleSetImpl<>();

        a.add("A");
        a.add("B");

        b.add("B");
        b.add("C");

        SimpleSet<String> inter = a.intersection(b);
        assertEquals(1, inter.size());
        assertTrue(inter.contains("B"));
    }
}

