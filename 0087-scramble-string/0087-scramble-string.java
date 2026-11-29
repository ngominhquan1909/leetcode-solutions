class Solution {
    private Boolean[][][] memo;
    private char[] c1, c2;

    public boolean isScramble(String s1, String s2) {
        int n = s1.length();
        if (n != s2.length()) return false;
        if (s1.equals(s2)) return true;

        this.c1 = s1.toCharArray();
        this.c2 = s2.toCharArray();
        // memo[i1][i2][len] caches whether s1[i1..i1+len-1] can scramble to s2[i2..i2+len-1]
        this.memo = new Boolean[n][n][n + 1];

        return dfs(0, 0, n);
    }

    private boolean dfs(int i1, int i2, int len) {
        if (memo[i1][i2][len] != null) {
            return memo[i1][i2][len];
        }

        // Base case: check if substrings are directly equal
        boolean identical = true;
        for (int k = 0; k < len; k++) {
            if (c1[i1 + k] != c2[i2 + k]) {
                identical = false;
                break;
            }
        }
        if (identical) {
            return memo[i1][i2][len] = true;
        }

        // Pruning: if character frequencies differ, s2 cannot be a scramble of s1
        int[] freq = new int[26];
        for (int k = 0; k < len; k++) {
            freq[c1[i1 + k] - 'a']++;
            freq[c2[i2 + k] - 'a']--;
        }
        for (int count : freq) {
            if (count != 0) {
                return memo[i1][i2][len] = false;
            }
        }

        // Try every possible split point k (1 <= k < len)
        for (int k = 1; k < len; k++) {
            // Case 1: Substrings are NOT swapped (x -> x', y -> y')
            if (dfs(i1, i2, k) && dfs(i1 + k, i2 + k, len - k)) {
                return memo[i1][i2][len] = true;
            }
            // Case 2: Substrings ARE swapped (x -> y', y -> x')
            if (dfs(i1, i2 + len - k, k) && dfs(i1 + k, i2, len - k)) {
                return memo[i1][i2][len] = true;
            }
        }

        return memo[i1][i2][len] = false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna