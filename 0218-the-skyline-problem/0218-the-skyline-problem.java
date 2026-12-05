import java.util.*;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        if (buildings == null || buildings.length == 0) {
            return Collections.emptyList();
        }
        
        int[][] merged = divideAndConquer(buildings, 0, buildings.length - 1);
        
        // Convert primitive int[][] to List<List<Integer>> once at the end
        List<List<Integer>> result = new ArrayList<>(merged.length);
        for (int[] point : merged) {
            result.add(Arrays.asList(point[0], point[1]));
        }
        return result;
    }

    private int[][] divideAndConquer(int[][] buildings, int left, int right) {
        if (left == right) {
            int[] b = buildings[left];
            return new int[][] {
                { b[0], b[2] },
                { b[1], 0 }
            };
        }

        int mid = left + ((right - left) >>> 1);
        int[][] leftSkyline = divideAndConquer(buildings, left, mid);
        int[][] rightSkyline = divideAndConquer(buildings, mid + 1, right);

        return mergeSkylines(leftSkyline, rightSkyline);
    }

    private int[][] mergeSkylines(int[][] left, int[][] right) {
        int nL = left.length, nR = right.length;
        int[][] temp = new int[nL + nR][2];
        
        int pL = 0, pR = 0, count = 0;
        int leftY = 0, rightY = 0, currY = 0;

        while (pL < nL && pR < nR) {
            int x;
            if (left[pL][0] < right[pR][0]) {
                x = left[pL][0];
                leftY = left[pL][1];
                pL++;
            } else if (left[pL][0] > right[pR][0]) {
                x = right[pR][0];
                rightY = right[pR][1];
                pR++;
            } else {
                // Both skylines have a critical point at the exact same x
                x = left[pL][0];
                leftY = left[pL][1];
                rightY = right[pR][1];
                pL++;
                pR++;
            }

            int maxY = Math.max(leftY, rightY);
            if (maxY != currY) {
                temp[count][0] = x;
                temp[count][1] = maxY;
                count++;
                currY = maxY;
            }
        }

        // Append remaining points from left skyline
        while (pL < nL) {
            if (left[pL][1] != currY) {
                temp[count][0] = left[pL][0];
                temp[count][1] = left[pL][1];
                count++;
                currY = left[pL][1];
            }
            pL++;
        }

        // Append remaining points from right skyline
        while (pR < nR) {
            if (right[pR][1] != currY) {
                temp[count][0] = right[pR][0];
                temp[count][1] = right[pR][1];
                count++;
                currY = right[pR][1];
            }
            pR++;
        }

        return Arrays.copyOf(temp, count);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna