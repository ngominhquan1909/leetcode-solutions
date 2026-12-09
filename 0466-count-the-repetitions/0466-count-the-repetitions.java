import java.util.HashMap;
import java.util.Map;

class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        if (n1 == 0) return 0;

        int len1 = s1.length();
        int len2 = s2.length();
        
        // index tracks our current character position in s2
        int index = 0;
        // s2Count tracks how many full s2 strings we have matched so far
        int s2Count = 0;

        // Maps current `index` in s2 -> [s1Count, s2Count] when this state was first seen
        Map<Integer, int[]> seen = new HashMap<>();

        int s1Count = 0;
        while (s1Count < n1) {
            s1Count++;
            
            // Scan through one full copy of s1
            for (int i = 0; i < len1; i++) {
                if (s1.charAt(i) == s2.charAt(index)) {
                    index++;
                    if (index == len2) {
                        s2Count++;
                        index = 0;
                    }
                }
            }

            // Check if we have encountered this exact state (`index` in s2) before
            if (seen.containsKey(index)) {
                int[] prev = seen.get(index);
                int prevS1Count = prev[0];
                int prevS2Count = prev[1];

                // Calculate the length of one cycle in terms of s1 and s2
                int cycleS1 = s1Count - prevS1Count;
                int cycleS2 = s2Count - prevS2Count;

                // Fast-forward through all remaining full cycles
                int remainingS1 = n1 - s1Count;
                int cycles = remainingS1 / cycleS1;

                s1Count += cycles * cycleS1;
                s2Count += cycles * cycleS2;
                
                // Clear the map so we simply finish the remaining tail iterations normally
                seen.clear();
            } else {
                seen.put(index, new int[]{s1Count, s2Count});
            }
        }

        // Each target block requires n2 copies of s2
        return s2Count / n2;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna