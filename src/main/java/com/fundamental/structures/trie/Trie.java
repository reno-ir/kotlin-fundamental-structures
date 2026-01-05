package com.fundamental.structures.trie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Trie (árbol de prefijos) para almacenar palabras y buscar por prefijo.
 */
public class Trie {
    private final TrieNode root;

    public Trie() {
        this.root = new TrieNode();
    }

    /** Inserta una palabra (permito palabra vacía). */
    public void insert(String word) {
        if (word == null) throw new IllegalArgumentException("word cannot be null");
        TrieNode cur = root;
        for (char c : word.toCharArray()) {
            if (!cur.hasChild(c)) {
                cur.setChild(c, new TrieNode());
            }
            cur = cur.getChild(c);
        }
        cur.setEndOfWord(true);
    }

    /** Busca palabra completa (true si existe exactamente). */
    public boolean search(String word) {
        if (word == null) return false;
        TrieNode node = nodeFor(word);
        return node != null && node.isEndOfWord();
    }

    /** Comprueba si existe al menos una palabra con este prefijo. */
    public boolean startsWith(String prefix) {
        if (prefix == null) return false;
        return nodeFor(prefix) != null;
    }

    /** Lista todas las palabras que comienzan con el prefijo dado. */
    public List<String> listByPrefix(String prefix) {
        if (prefix == null) throw new IllegalArgumentException("prefix cannot be null");
        List<String> results = new ArrayList<>();
        TrieNode node = nodeFor(prefix);
        if (node == null) return results;
        collect(node, new StringBuilder(prefix), results);
        return results;
    }

    /** Elimina una palabra; devuelve true si se eliminó. */
    public boolean delete(String word) {
        if (word == null) return false;
        boolean[] deleted = new boolean[1];
        delete(root, word, 0, deleted);
        return deleted[0];
    }

    // --- helpers ---
    private TrieNode nodeFor(String s) {
        TrieNode cur = root;
        for (char c : s.toCharArray()) {
            if (!cur.hasChild(c)) return null;
            cur = cur.getChild(c);
        }
        return cur;
    }

    private void collect(TrieNode node, StringBuilder prefix, List<String> out) {
        if (node.isEndOfWord()) out.add(prefix.toString());
        for (Map.Entry<Character, TrieNode> e : node.getChildren().entrySet()) {
            prefix.append(e.getKey());
            collect(e.getValue(), prefix, out);
            prefix.deleteCharAt(prefix.length() - 1);
        }
    }

    /**
     * Borra recursivamente. Retorna true si el nodo actual debe ser eliminado por su padre.
     * Además marca en deleted[0] si la palabra fue eliminada.
     */
    private boolean delete(TrieNode node, String word, int depth, boolean[] deleted) {
        if (depth == word.length()) {
            if (!node.isEndOfWord()) return false; // no existe
            node.setEndOfWord(false);
            deleted[0] = true;
            return node.getChildren().isEmpty();
        }
        char c = word.charAt(depth);
        TrieNode child = node.getChild(c);
        if (child == null) return false;
        boolean shouldDeleteChild = delete(child, word, depth + 1, deleted);
        if (shouldDeleteChild) {
            node.removeChild(c);
            return !node.isEndOfWord() && node.getChildren().isEmpty();
        }
        return false;
    }
}
