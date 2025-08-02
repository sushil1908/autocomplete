package com.example.autocomplete.ranking;

import com.example.autocomplete.trie.TrieNode;
import java.util.Comparator;
import java.util.PriorityQueue;

public class TopKHeap {
    private final PriorityQueue<TrieNode> minHeap;
    private final int k;

    public TopKHeap(int k) {
        this.k = k;
        // Comparator: higher frequency first, then more recent
        this.minHeap = new PriorityQueue<>(k, Comparator
                .comparingInt(TrieNode::getFrequency)
                .thenComparingLong(TrieNode::getLastUsedTimestamp));
    }

    public void offer(TrieNode node) {
        minHeap.offer(node);
        if (minHeap.size() > k) {
            minHeap.poll();
        }
    }

    public PriorityQueue<TrieNode> getHeap() {
        return minHeap;
    }
}
