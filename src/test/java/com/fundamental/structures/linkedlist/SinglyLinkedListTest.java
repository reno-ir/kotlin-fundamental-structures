package com.fundamental.structures.linkedlist;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ConcurrentModificationException;

import static org.junit.jupiter.api.Assertions.*;

class SinglyLinkedListTest {

    @Test
    void testAddFirst() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addFirst("A");
        assertEquals(1, list.size());
        assertEquals("A", list.get(0));

        list.addFirst("B");
        assertEquals(2, list.size());
        assertEquals("B", list.get(0));
        assertEquals("A", list.get(1));
    }

    @Test
    void testAddLast() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("X");
        list.addLast("Y");
        assertEquals(2, list.size());
        assertEquals("X", list.get(0));
        assertEquals("Y", list.get(1));
    }

    @Test
    void testRemoveFirst() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        String removed = list.removeFirst();
        assertEquals("A", removed);
        assertEquals(2, list.size());
        assertEquals("B", list.get(0));

        list.clear();
        assertThrows(NoSuchElementException.class, list::removeFirst);
    }

    @Test
    void testRemoveLast() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        String removed = list.removeLast();
        assertEquals("C", removed);
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));

        list.clear();
        assertThrows(NoSuchElementException.class, list::removeLast);
    }

    @Test
    void testRemoveByValue() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        assertTrue(list.remove("B"));
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("C", list.get(1));

        assertFalse(list.remove("Z"));
        assertEquals(2, list.size());
    }

    @Test
    void testGet() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        assertEquals("B", list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(list.size()));
    }

    @Test
    void testContains() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A");
        list.addLast("B");

        assertTrue(list.contains("B"));
        assertFalse(list.contains("Z"));

        list.addFirst(null);
        assertTrue(list.contains(null));
    }

    @Test
    void testSize() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        assertEquals(0, list.size());
        list.addFirst(1);
        assertEquals(1, list.size());
        list.addLast(2);
        assertEquals(2, list.size());
        list.removeFirst();
        assertEquals(1, list.size());
        list.removeLast();
        assertEquals(0, list.size());
    }

    @Test
    void testIsEmptyAndClear() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertTrue(list.isEmpty());
        list.addFirst("A");
        assertFalse(list.isEmpty());
        list.clear();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void testIterator() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        List<String> seen = new ArrayList<>();
        var it = list.iterator();
        while (it.hasNext()) {
            seen.add(it.next());
        }
        assertEquals(List.of("A", "B", "C"), seen);

        assertThrows(NoSuchElementException.class, it::next);

        // fail-fast behaviour
        var it2 = list.iterator();
        list.addFirst("Z");
        assertThrows(ConcurrentModificationException.class, it2::hasNext);
    }
}

