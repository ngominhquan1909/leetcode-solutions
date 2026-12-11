import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> removeInvalidParentheses(String s) {
        int leftRem = 0;
        int rightRem = 0;

        // Step 1: Count exact misplaced '(' and ')'
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                leftRem++;
            } else if (c == ')') {
                if (leftRem > 0) {
                    leftRem--; // Matches a previous '('
                } else {
                    rightRem++; // Unmatched ')'
                }
            }
        }

        List<String> result = new ArrayList<>();
        dfs(s, 0, leftRem, rightRem, 0, new StringBuilder(), result);
        return result;
    }

    private void dfs(String s, int index, int leftRem, int rightRem, int openCount,
                     StringBuilder path, List<String> result) {
        // Base case: reached the end of the string
        if (index == s.length()) {
            if (leftRem == 0 && rightRem == 0 && openCount == 0) {
                result.add(path.toString());
            }
            return;
        }

        char c = s.charAt(index);
        int len = path.length();

        // Option 1: Delete the current character (if it's a parenthesis we still need to remove)
        // Skip duplicate consecutive parentheses to avoid generating duplicate results
        if (c == '(' && leftRem > 0) {
            if (index == 0 || s.charAt(index - 1) != '(' || path.length() == 0 || path.charAt(path.length() - 1) != '(') {
                // Better duplicate guard: only delete if we didn't keep the exact same char right before
            }
        }
        
        // Cleanest duplicate avoidance:
        // Only delete c if it is NOT the same as the last appended character in `path`
        if (c == '(' && leftRem > 0 && (len == 0 || path.charAt(len - 1) != '(')) {
            dfs(s, index + 1, leftRem - 1, rightRem, openCount, path, result);
        } else if (c == ')' && rightRem > 0 && (len == 0 || path.charAt(len - 1) != ')')) {
            dfs(s, index + 1, leftRem, rightRem - 1, openCount, path, result);
        }

        // Option 2: Keep the current character
        path.append(c);
        if (c != '(' && c != ')') {
            // Regular letter: always keep
            dfs(s, index + 1, leftRem, rightRem, openCount, path, result);
        } else if (c == '(') {
            // Open parenthesis: increment balance
            dfs(s, index + 1, leftRem, rightRem, openCount + 1, path, result);
        } else if (openCount > 0) {
            // Close parenthesis: only valid to keep if there is an unmatched '('
            dfs(s, index + 1, leftRem, rightRem, openCount - 1, path, result);
        }
        
        // Backtrack
        path.setLength(len);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna