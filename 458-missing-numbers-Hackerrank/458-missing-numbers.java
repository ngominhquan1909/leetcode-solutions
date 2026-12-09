import java.io.*;
import java.util.*;

class Result {

    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
        Map<Integer, Integer> counts = new TreeMap<Integer, Integer>();

        for (int num : brr) {
            Integer current = counts.get(num);
            counts.put(num, current == null ? 1 : current + 1);
        }

        for (int num : arr) {
            Integer current = counts.get(num);
            if (current != null) {
                counts.put(num, current - 1);
            }
        }

        List<Integer> missing = new ArrayList<Integer>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 0) {
                missing.add(entry.getKey());
            }
        }

        return missing;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());
        String[] arrItems = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");
        List<Integer> arr = new ArrayList<Integer>();
        for (int i = 0; i < n; i++) {
            arr.add(Integer.parseInt(arrItems[i]));
        }

        int m = Integer.parseInt(bufferedReader.readLine().trim());
        String[] brrItems = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");
        List<Integer> brr = new ArrayList<Integer>();
        for (int i = 0; i < m; i++) {
            brr.add(Integer.parseInt(brrItems[i]));
        }

        List<Integer> result = Result.missingNumbers(arr, brr);

        for (int i = 0; i < result.size(); i++) {
            bufferedWriter.write(String.valueOf(result.get(i)));
            if (i != result.size() - 1) {
                bufferedWriter.write(" ");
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