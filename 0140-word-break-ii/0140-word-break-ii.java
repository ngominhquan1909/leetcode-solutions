import java.util.*;

class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
    }

    public List<String> wordBreak(String s, List<String> wordDict) {
        TrieNode root = new TrieNode();
        for (String word : wordDict) {
            TrieNode curr = root;
            for (int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.isWord = true;
        }

        List<String> results = new ArrayList<>();
        backtrack(s, 0, root, root, new StringBuilder(), results);
        return results;
    }

    private void backtrack(String s, int index, TrieNode root, TrieNode curr, 
                           StringBuilder path, List<String> results) {
        if (index == s.length()) {
            // Only valid if we just completed a word at the very end of s
            if (curr == root) {
                // Remove the trailing space before adding to results
                results.add(path.substring(0, path.length() - 1));
            }
            return;
        }

        int charIdx = s.charAt(index) - 'a';
        TrieNode next = curr.children[charIdx];
        if (next == null) {
            return; // Dead end: no word in dictionary matches this prefix
        }

        int prevLen = path.length();
        path.append(s.charAt(index));

        // Option 1: Complete the current word here and start a new word from root
        if (next.isWord) {
            path.append(' ');
            backtrack(s, index + 1, root, root, path, results);
            path.setLength(prevLen + 1); // Backtrack the space
        }

        // Option 2: Keep extending the current word deeper into the Trie
        backtrack(s, index + 1, root, next, path, results);

        // Backtrack the appended character
        path.setLength(prevLen);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna