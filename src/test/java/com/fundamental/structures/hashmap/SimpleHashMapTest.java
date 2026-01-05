package com.fundamental.structures.hashmap;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleHashMapTest {

    @Test
    void testPutAndGet() {
        SimpleHashMap<String, String> map = new SimpleHashMap<>();
        map.put("A", "1");
        assertEquals("1", map.get("A"));
    }

    @Test
    void testGetNonExistentReturnsNull() {
        SimpleHashMap<String, String> map = new SimpleHashMap<>();
        assertNull(map.get("NOPE"));
    }

    @Test
    void testUpdateExistingKey() {
        SimpleHashMap<String, String> map = new SimpleHashMap<>();
        map.put("K", "v1");
        String old = map.put("K", "v2");
        assertEquals("v1", old);
        assertEquals("v2", map.get("K"));
    }

    @Test
    void testRemoveKey() {
        SimpleHashMap<String, String> map = new SimpleHashMap<>();
        map.put("X", "10");
        assertTrue(map.containsKey("X"));
        String removed = map.remove("X");
        assertEquals("10", removed);
        assertNull(map.get("X"));
        assertFalse(map.containsKey("X"));
    }

    @Test
    void testCollisionHandling() {
        SimpleHashMap<KeyWithHash, String> map = new SimpleHashMap<>();
        KeyWithHash k1 = new KeyWithHash("k1", 1);
        KeyWithHash k2 = new KeyWithHash("k2", 1); // same hash as k1

        map.put(k1, "v1");
        map.put(k2, "v2");

        assertEquals("v1", map.get(k1));
        assertEquals("v2", map.get(k2));

        // remove one, the other must remain
        map.remove(k1);
        assertNull(map.get(k1));
        assertEquals("v2", map.get(k2));
    }

    @Test
    void testLoadFactorAndRehashing() {
        SimpleHashMap<Integer, String> map = new SimpleHashMap<>(2, 0.75f);
        int N = 20;
        for (int i = 0; i < N; i++) {
            map.put(i, "v" + i);
        }
        assertEquals(N, map.size());
        for (int i = 0; i < N; i++) {
            assertEquals("v" + i, map.get(i));
        }
    }

    @Test
    void testNullKeyAndValue() {
        SimpleHashMap<String, String> map = new SimpleHashMap<>();
        map.put(null, "NULL");
        assertTrue(map.containsKey(null));
        assertEquals("NULL", map.get(null));

        map.put("K", null);
        assertTrue(map.containsKey("K"));
        assertNull(map.get("K"));
    }

    // Helper key with controllable hashCode to force collisions
    static class KeyWithHash {
        private final String id;
        private final int hash;

        KeyWithHash(String id, int hash) {
            this.id = id;
            this.hash = hash;
        }

        @Override
        public int hashCode() {
            return hash;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            KeyWithHash that = (KeyWithHash) obj;
            return id.equals(that.id);
        }

        @Override
        public String toString() {
            return id;
        }
    }
}

