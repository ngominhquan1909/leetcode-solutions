class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> combinations = new ArrayList<>();
        char[] current = new char[n * 2];
        dfs(combinations, current, 0, 0, 0, n);
        return combinations;
    }

    private void dfs(List<String> combinations, char[] current, int pos, int left, int right, int pairs) {
        if (pos == current.length) {
            combinations.add(new String(current));
            return;
        }

        if (left < pairs) {
            current[pos] = '(';
            dfs(combinations, current, pos + 1, left + 1, right, pairs);
        }

        if (right < left) {
            current[pos] = ')';
            dfs(combinations, current, pos + 1, left, right + 1, pairs);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna