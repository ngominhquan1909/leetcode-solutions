import java.io.*;
import java.util.*;

class Result {

    public static List<Double> runningMedian(List<Integer> a) {
        PriorityQueue<Integer> lowerHalf = new PriorityQueue<Integer>(11, Collections.reverseOrder());
        PriorityQueue<Integer> upperHalf = new PriorityQueue<Integer>();
        List<Double> medians = new ArrayList<Double>();

        for (int num : a) {
            if (lowerHalf.isEmpty() || num <= lowerHalf.peek()) {
                lowerHalf.add(num);
            } else {
                upperHalf.add(num);
            }

            if (lowerHalf.size() > upperHalf.size() + 1) {
                upperHalf.add(lowerHalf.poll());
            } else if (upperHalf.size() > lowerHalf.size()) {
                lowerHalf.add(upperHalf.poll());
            }

            if (lowerHalf.size() == upperHalf.size()) {
                double median = ((double) lowerHalf.peek() + (double) upperHalf.peek()) / 2.0;
                medians.add(median);
            } else {
                medians.add((double) lowerHalf.peek());
            }
        }

        return medians;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int aCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> a = new ArrayList<Integer>();

        for (int i = 0; i < aCount; i++) {
            int aItem = Integer.parseInt(bufferedReader.readLine().trim());
            a.add(aItem);
        }

        List<Double> result = Result.runningMedian(a);

        for (int i = 0; i < result.size(); i++) {
            bufferedWriter.write(String.format(Locale.US, "%.1f", result.get(i)));

            if (i != result.size() - 1) {
                bufferedWriter.write("\n");
            }
        }

        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna