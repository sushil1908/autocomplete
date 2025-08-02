package com.example.autocomplete.trie;

import java.util.*;

public class Trie {
    private final TrieNode root;

    public Trie() {
        this.root = new TrieNode();
    }

    // Insert a word or update its frequency/recency
    public void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            node = node.getChildren().computeIfAbsent(ch, c -> new TrieNode());
        }
        node.setEndOfWord(true);
        node.setFrequency(node.getFrequency() + 1);
        node.setLastUsedTimestamp(System.currentTimeMillis());
        node.setWord(word);
    }

    // Search for a prefix in the trie and return the node
    public TrieNode searchNode(String prefix) {
        TrieNode node = root;
        for (char ch : prefix.toCharArray()) {
            node = node.getChildren().get(ch);
            if (node == null) return null;
        }
        return node;
    }

    // Check if a word exists
    public boolean contains(String word) {
        TrieNode node = searchNode(word);
        return node != null && node.isEndOfWord();
    }

    // Get root node (for traversal)
    public TrieNode getRoot() {
        return root;
    }
}
