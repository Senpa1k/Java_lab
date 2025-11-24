package org;

public class PrefTrie {
    private final TrieNode root;

    public PrefTrie() {
        this.root = new TrieNode();
    }

    public TrieNode getRoot() {
        return this.root;
    }

    private int idx(char c) {
        return c - 'a';
    }

    public void insert(String word) {
        TrieNode temp = root;
        for (int i = 0; i < word.length(); i++) {
            try {
                int id = idx(word.charAt(i));
                if (temp.children[id] == null) {
                    temp.children[id] = new TrieNode();
                }
                temp = temp.children[id];
            } catch (ArrayIndexOutOfBoundsException e) {
                // Ignore invalid characters outside a-z range
                System.out.println("Warning: Insert ignored invalid character '" + word.charAt(i) + "'");
                return; // Stop inserting this word on invalid char
            }
        }
        temp.last_char = true;
    }

    public boolean contains(String word) {
        TrieNode temp = root;
        for (int i = 0; i < word.length(); i++) {
            try {
                int id = idx(word.charAt(i));
                if (temp.children[id] == null) {
                    return false;
                }
                temp = temp.children[id];
            } catch (ArrayIndexOutOfBoundsException e) {
                return false;
            }
        }
        return temp.last_char;
    }

    public boolean startsWith(String prefix) {
        TrieNode temp = root;
        for (int i = 0; i < prefix.length(); i++) {
            try {
                int id = idx(prefix.charAt(i));
                if (temp.children[id] == null) {
                    return false;
                }
                temp = temp.children[id];
            } catch (ArrayIndexOutOfBoundsException e) {
                return false;
            }
        }
        return true;
    }

    public Array<String> getByPrefix(String prefix) {
        TrieNode temp = root;

        for (int i = 0; i < prefix.length(); i++) {
            try {
                int id = idx(prefix.charAt(i));
                if (temp.children[id] == null) {
                    return new Array<>();
                }
                temp = temp.children[id];
            } catch (ArrayIndexOutOfBoundsException e) {
                return new Array<>();
            }
        }

        Array<String> result = new Array<>();
        dfs(temp, prefix, result);
        return result;
    }

    private void dfs(TrieNode node, String prefix, Array<String> out) {
        if (node.last_char) {
            out.add(prefix);
        }
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                char next = (char)('a' + i);
                dfs(node.children[i], prefix + next, out);
            }
        }
    }

    public void visualize() {
        visualizeNode(root, 0, "");
    }

    private void visualizeNode(TrieNode node, int depth, String prefix) {
        for (int i = 0; i < node.children.length; i++) {
            TrieNode child = node.children[i];
            if (child != null) {
                char c = (char)(i + 'a');
                StringBuilder indentBuilder = new StringBuilder();
                for (int j = 0; j < depth * 2; j++) {
                    indentBuilder.append(' ');
                }
                String indent = indentBuilder.toString();
                String suffix;
                if (child.last_char) {
                    suffix = " word";
                } else {
                    suffix = "";
                }
                System.out.println(indent + c + suffix);
                visualizeNode(child, depth + 1, prefix + c);
            }
        }
    }
}
