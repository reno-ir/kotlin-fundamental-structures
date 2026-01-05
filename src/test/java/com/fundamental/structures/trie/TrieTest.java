package com.fundamental.structures.trie;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrieTest {

    @Test
    void testInsertAndSearchExisting() {
        Trie trie = new Trie();
        trie.insert("apple");
        assertTrue(trie.search("apple"));
    }

    @Test
    void testSearchNonExisting() {
        Trie trie = new Trie();
        trie.insert("banana");
        assertFalse(trie.search("band"));
        assertFalse(trie.search("" + "b"));
    }

    @Test
    void testStartsWith() {
        Trie trie = new Trie();
        trie.insert("car");
        trie.insert("cat");
        assertTrue(trie.startsWith("c"));
        assertTrue(trie.startsWith("ca"));
        assertFalse(trie.startsWith("d"));
    }

    @Test
    void testListByPrefix() {
        Trie trie = new Trie();
        trie.insert("test");
        trie.insert("team");
        trie.insert("toast");
        List<String> t = trie.listByPrefix("te");
        assertTrue(t.contains("test"));
        assertTrue(t.contains("team"));
        assertFalse(t.contains("toast"));
    }

    @Test
    void testDeleteMaintainsPrefixes() {
        Trie trie = new Trie();
        trie.insert("bear");
        trie.insert("be");
        assertTrue(trie.search("be"));
        assertTrue(trie.search("bear"));
        assertTrue(trie.delete("bear"));
        assertFalse(trie.search("bear"));
        // 'be' should still exist
        assertTrue(trie.search("be"));
    }

    @Test
    void testEdgeCasesEmptyWordAndPrefixSubset() {
        Trie trie = new Trie();
        // empty word
        trie.insert("");
        assertTrue(trie.search(""));
        assertTrue(trie.startsWith(""));

        // prefix that is subset of another word
        trie.insert("a");
        trie.insert("ab");
        assertTrue(trie.search("a"));
        assertTrue(trie.search("ab"));
        // delete 'ab' shouldn't remove 'a'
        assertTrue(trie.delete("ab"));
        assertTrue(trie.search("a"));
        assertFalse(trie.search("ab"));
    }
}

