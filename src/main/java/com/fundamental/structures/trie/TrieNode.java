package com.fundamental.structures.trie;

import java.util.HashMap;
import java.util.Map;

/**
 * Nodo de un Trie (árbol de prefijos).
 * Cada nodo mantiene un mapa de hijos por carácter y una marca si termina una palabra.
 */
public class TrieNode {
    private final Map<Character, TrieNode> children;
    private boolean endOfWord;

    public TrieNode() {
        this.children = new HashMap<>();
        this.endOfWord = false;
    }

    public Map<Character, TrieNode> getChildren() {
        return children;
    }

    public boolean hasChild(char c) {
        return children.containsKey(c);
    }

    public TrieNode getChild(char c) {
        return children.get(c);
    }

    public void setChild(char c, TrieNode node) {
        children.put(c, node);
    }

    public void removeChild(char c) {
        children.remove(c);
    }

    public boolean isEndOfWord() {
        return endOfWord;
    }

    public void setEndOfWord(boolean endOfWord) {
        this.endOfWord = endOfWord;
    }
}

