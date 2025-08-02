package com.example.autocomplete.service;

import com.example.autocomplete.trie.Trie;
import com.example.autocomplete.trie.TrieNode;
import com.example.autocomplete.ranking.TopKHeap;
import com.example.autocomplete.cache.MRUCache;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class AutocompleteService {
    private final Trie trie;
    private final int topK;
    private final MRUCache<String, TrieNode> mruCache;

    public AutocompleteService() {
        this.trie = new Trie();
        this.topK = 5;
        this.mruCache = new MRUCache<>(100);
    }

    // For dynamic top-k suggestions
    public List<String> getSuggestions(String prefix, int k) {
        TrieNode node = trie.searchNode(prefix);
        if (node == null) return Collections.emptyList();

        TopKHeap heap = new TopKHeap(k);
        dfs(prefix, node, heap);

        List<TrieNode> resultNodes = new ArrayList<>(heap.getHeap());
        resultNodes.sort((a, b) -> {
            int freqCmp = Integer.compare(b.getFrequency(), a.getFrequency());
            if (freqCmp != 0) return freqCmp;
            return Long.compare(b.getLastUsedTimestamp(), a.getLastUsedTimestamp());
        });

        List<String> results = new ArrayList<>();
        for (TrieNode n : resultNodes) {
            if (n.getWord() != null) {
                results.add(n.getWord());
            }
        }
        return results;
    }

    // Insert or update a word
    public void insertOrUpdate(String word) {
        trie.insert(word);
        TrieNode node = trie.searchNode(word);
        if (node != null) {
            mruCache.put(word, node);
        }
    }

    // Get top-k autocomplete suggestions for a prefix
    public List<String> getSuggestions(String prefix) {
        TrieNode node = trie.searchNode(prefix);
        if (node == null) return Collections.emptyList();

        TopKHeap heap = new TopKHeap(topK);
        dfs(prefix, node, heap);

        // Extract and sort results by frequency desc, then recency desc
        List<TrieNode> resultNodes = new ArrayList<>(heap.getHeap());
        resultNodes.sort((a, b) -> {
            int freqCmp = Integer.compare(b.getFrequency(), a.getFrequency());
            if (freqCmp != 0) return freqCmp;
            return Long.compare(b.getLastUsedTimestamp(), a.getLastUsedTimestamp());
        });

        List<String> results = new ArrayList<>();
        for (TrieNode n : resultNodes) {
            if (n.getWord() != null) {
                results.add(n.getWord());
            }
        }
        return results;
    }

    // Helper DFS to traverse trie and collect top-k nodes
    private void dfs(String current, TrieNode node, TopKHeap heap) {
        if (node.isEndOfWord()) {
            heap.offer(node);
        }
        for (Map.Entry<Character, TrieNode> entry : node.getChildren().entrySet()) {
            dfs(current + entry.getKey(), entry.getValue(), heap);
        }
    }

    // Check if a word exists
    public boolean contains(String word) {
        return trie.contains(word);
    }

    // For testing: expose MRU cache
    public MRUCache<String, TrieNode> getMruCache() {
        return mruCache;
    }
}
