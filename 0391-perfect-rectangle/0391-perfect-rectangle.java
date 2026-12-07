import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        if (rectangles == null || rectangles.length == 0) {
            return false;
        }

        // Track the extreme boundaries of the overall bounding box
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        long totalArea = 0;
        Set<String> corners = new HashSet<>();

        for (int[] rect : rectangles) {
            int x1 = rect[0], y1 = rect[1];
            int x2 = rect[2], y2 = rect[3];

            // 1. Update overall bounding box coordinates
            minX = Math.min(minX, x1);
            minY = Math.min(minY, y1);
            maxX = Math.max(maxX, x2);
            maxY = Math.max(maxY, y2);

            // 2. Accumulate individual rectangle areas (use long to prevent overflow)
            totalArea += (long) (x2 - x1) * (y2 - y1);

            // 3. Toggle the 4 corners of the current rectangle in the set
            String[] rectCorners = {
                x1 + " " + y1,
                x1 + " " + y2,
                x2 + " " + y1,
                x2 + " " + y2
            };

            for (String corner : rectCorners) {
                if (!corners.add(corner)) {
                    corners.remove(corner);
                }
            }
        }

        // Check 1: Exactly 4 corners must remain, matching the bounding box corners
        if (corners.size() != 4 ||
            !corners.contains(minX + " " + minY) ||
            !corners.contains(minX + " " + maxY) ||
            !corners.contains(maxX + " " + minY) ||
            !corners.contains(maxX + " " + maxY)) {
            return false;
        }

        // Check 2: Total area must match the bounding box area
        long boundingBoxArea = (long) (maxX - minX) * (maxY - minY);
        return totalArea == boundingBoxArea;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna