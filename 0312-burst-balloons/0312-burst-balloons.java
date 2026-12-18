class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        // Pad nums with 1 at the beginning and end
        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        // dp[left][right] = max coins from bursting all balloons strictly between left and right
        int[][] dp = new int[n + 2][n + 2];

        // len is the distance between left and right
        for (int len = 2; len < n + 2; len++) {
            for (int left = 0; left < n + 2 - len; left++) {
                int right = left + len;
                // Try every balloon k strictly between left and right as the LAST one to burst
                for (int k = left + 1; k < right; k++) {
                    int coins = arr[left] * arr[k] * arr[right]
                              + dp[left][k]
                              + dp[k][right];
                    if (coins > dp[left][right]) {
                        dp[left][right] = coins;
                    }
                }
            }
        }

        return dp[0][n + 1];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna