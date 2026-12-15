import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) {
            return n;
        }

        int maxPoints = 1;

        for (int i = 0; i < n; i++) {
            // If remaining points can't beat our current max, stop early
            if (maxPoints >= n - i) {
                break;
            }

            Map<Long, Integer> slopeCounts = new HashMap<>();
            int localMax = 0;

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                int gcd = gcd(dx, dy);
                dx /= gcd;
                dy /= gcd;

                // Normalize the sign so equivalent slopes share the exact same representation
                if (dx < 0) {
                    dx = -dx;
                    dy = -dy;
                } else if (dx == 0) {
                    // Vertical line: standardize to (0, 1)
                    dy = 1;
                } else if (dy == 0) {
                    // Horizontal line: standardize to (1, 0)
                    dx = 1;
                }

                // Pack (dx, dy) into a single 64-bit Long to avoid String allocation overhead
                long key = ((long) dx << 32) | (dy & 0xFFFFFFFFL);
                int count = slopeCounts.getOrDefault(key, 0) + 1;
                slopeCounts.put(key, count);

                localMax = Math.max(localMax, count);
            }

            // Add 1 to include the anchor point points[i] itself
            maxPoints = Math.max(maxPoints, localMax + 1);
        }

        return maxPoints;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna