package org;

public class TrieNode {
    TrieNode[] children;
    boolean last_char;

    public TrieNode() {
        this.children = new TrieNode[256];
        this.last_char = false;
    }
}
