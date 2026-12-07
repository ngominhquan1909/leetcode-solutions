import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        if (num == null || num.isEmpty()) {
            return result;
        }
        backtrack(result, new StringBuilder(), num, target, 0, 0L, 0L);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder path, String num, 
                           int target, int index, long currVal, long prevOperand) {
        // Base case: consumed all digits
        if (index == num.length()) {
            if (currVal == target) {
                result.add(path.toString());
            }
            return;
        }

        int lenBeforeAppend = path.length();
        long currNum = 0;

        // Try all possible splits starting at 'index'
        for (int i = index; i < num.length(); i++) {
            // Prevent multi-digit numbers with leading zeros (e.g., "05")
            if (i != index && num.charAt(index) == '0') {
                break;
            }

            currNum = currNum * 10 + (num.charAt(i) - '0');

            if (index == 0) {
                // First number in the expression has no preceding operator
                path.append(currNum);
                backtrack(result, path, num, target, i + 1, currNum, currNum);
                path.setLength(lenBeforeAppend);
            } else {
                // 1. Addition (+)
                path.append('+').append(currNum);
                backtrack(result, path, num, target, i + 1, currVal + currNum, currNum);
                path.setLength(lenBeforeAppend);

                // 2. Subtraction (-)
                path.append('-').append(currNum);
                backtrack(result, path, num, target, i + 1, currVal - currNum, -currNum);
                path.setLength(lenBeforeAppend);

                // 3. Multiplication (*)
                path.append('*').append(currNum);
                backtrack(result, path, num, target, i + 1, 
                          currVal - prevOperand + (prevOperand * currNum), 
                          prevOperand * currNum);
                path.setLength(lenBeforeAppend);
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna