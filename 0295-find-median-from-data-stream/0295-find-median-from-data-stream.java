import java.util.Collections;
import java.util.PriorityQueue;

class MedianFinder {
    // Max-heap for the smaller half of elements
    private final PriorityQueue<Integer> left;
    // Min-heap for the larger half of elements
    private final PriorityQueue<Integer> right;

    public MedianFinder() {
        left = new PriorityQueue<>(Collections.reverseOrder());
        right = new PriorityQueue<>();
    }

    public void addNum(int num) {
        // 1. Push to max-heap, then move its largest element to min-heap
        //    to guarantee every element in 'left' <= every element in 'right'
        left.offer(num);
        right.offer(left.poll());

        // 2. Rebalance so 'left' always has equal or 1 more element than 'right'
        if (right.size() > left.size()) {
            left.offer(right.poll());
        }
    }

    public double findMedian() {
        if (left.size() > right.size()) {
            return left.peek();
        }
        return (left.peek() + right.peek()) / 2.0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna