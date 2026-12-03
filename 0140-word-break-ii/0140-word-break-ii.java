import java.util.*;

class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        // Convert wordDict to a HashSet for O(1) lookup time
        Set<String> wordSet = new HashSet<>(wordDict);
        // Memoization map: index -> list of valid sentences starting from that index
        Map<Integer, List<String>> memo = new HashMap<>();
        
        return dfs(s, 0, wordSet, memo);
    }

    private List<String> dfs(String s, int start, Set<String> wordSet, Map<Integer, List<String>> memo) {
        // Return cached result if this starting index has already been computed
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> results = new ArrayList<>();

        // Base case: reached the end of the string
        if (start == s.length()) {
            results.add("");
            return results;
        }

        // Try every possible end index for a substring starting at 'start'
        for (int end = start + 1; end <= s.length(); end++) {
            String prefix = s.substring(start, end);
            
            if (wordSet.contains(prefix)) {
                // Recursively solve for the remaining substring
                List<String> suffixSentences = dfs(s, end, wordSet, memo);
                
                for (String suffix : suffixSentences) {
                    if (suffix.isEmpty()) {
                        results.add(prefix);
                    } else {
                        results.add(prefix + " " + suffix);
                    }
                }
            }
        }

        memo.put(start, results);
        return results;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna