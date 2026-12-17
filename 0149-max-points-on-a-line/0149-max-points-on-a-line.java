import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) return n;

        int max = 2;

        for (int i = 0; i < n; i++) {
            Map<Long, Integer> slopes = new HashMap<>();
            int localMax = 0;

            // Only check j > i to avoid duplicate pairs
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;

                // Canonicalize sign so (-1, 2) and (1, -2) produce the same key
                if (dx < 0) {
                    dx = -dx;
                    dy = -dy;
                } else if (dx == 0) {
                    dy = 1; // Vertical line
                } else if (dy == 0) {
                    dx = 1; // Horizontal line
                }

                // Pack (dy, dx) into a single long to avoid String allocation overhead
                long key = (((long) dy) << 32) | (dx & 0xffffffffL);
                int count = slopes.getOrDefault(key, 0) + 1;
                slopes.put(key, count);

                localMax = Math.max(localMax, count);
            }

            // +1 to include the anchor point points[i]
            max = Math.max(max, localMax + 1);
        }

        return max;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna