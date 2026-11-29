class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        // Primitive array acting as a stack to store bar indices
        int[] stack = new int[n + 1];
        int top = -1; // Stack pointer (-1 means empty)
        int maxArea = 0;

        // Iterate up to n; i == n acts as a sentinel bar of height 0 to flush the stack
        for (int i = 0; i <= n; i++) {
            int currentHeight = (i == n) ? 0 : heights[i];

            // Pop bars that are taller than the current bar
            while (top != -1 && currentHeight < heights[stack[top]]) {
                int height = heights[stack[top--]];
                // If stack is empty, the popped bar was the shortest seen so far (width = i)
                // Otherwise, width spans from the new stack top + 1 to i - 1
                int width = (top == -1) ? i : i - stack[top] - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            
            stack[++top] = i;
        }

        return maxArea;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna