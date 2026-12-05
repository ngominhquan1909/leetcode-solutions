class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        int i = 0;

        // 1. In-place cyclic placement without method call overhead
        while (i < n) {
            int val = nums[i];
            if (val > 0 && val <= n && nums[val - 1] != val) {
                // Inline swap using local variable 'val'
                nums[i] = nums[val - 1];
                nums[val - 1] = val;
            } else {
                i++;
            }
        }

        // 2. Scan for the first mismatched index
        for (i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna