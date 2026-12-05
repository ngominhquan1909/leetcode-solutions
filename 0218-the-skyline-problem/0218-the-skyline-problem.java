import java.util.*;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> events = new ArrayList<>(buildings.length * 2);
        
        // 1. Create start (-height) and end (+height) events
        for (int[] b : buildings) {
            events.add(new int[]{b[0], -b[2]});
            events.add(new int[]{b[1], b[2]});
        }
        
        // 2. Sort by x-coordinate, then by height value ascending
        events.sort((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });
        
        List<List<Integer>> result = new ArrayList<>();
        // TreeMap acts as a Max-Heap with O(log N) arbitrary removal: height -> frequency
        TreeMap<Integer, Integer> activeHeights = new TreeMap<>(Collections.reverseOrder());
        activeHeights.put(0, 1); // Ground level baseline
        
        int prevMaxHeight = 0;
        
        // 3. Sweep through all critical points
        for (int[] event : events) {
            int x = event[0];
            int h = event[1];
            
            if (h < 0) {
                // Start of a building: increment height count
                activeHeights.merge(-h, 1, Integer::sum);
            } else {
                // End of a building: decrement or remove height count
                activeHeights.compute(h, (key, count) -> (count == 1) ? null : count - 1);
            }
            
            int currMaxHeight = activeHeights.firstKey();
            
            // Record key point only when the maximum active height changes
            if (currMaxHeight != prevMaxHeight) {
                result.add(Arrays.asList(x, currMaxHeight));
                prevMaxHeight = currMaxHeight;
            }
        }
        
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna