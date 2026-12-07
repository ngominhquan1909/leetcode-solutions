class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int n = rectangles.length;
        if (n == 0) return false;

        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        long totalArea = 0;

        // Capacity >= 8 * n guarantees at least 50% of slots remain untouched (state == 0),
        // so tombstone probing always terminates quickly without needing deletion shifts.
        int cap = 16;
        while (cap < (n << 3)) {
            cap <<= 1;
        }
        int mask = cap - 1;
        long[] table = new long[cap];
        byte[] state = new byte[cap]; // 0 = empty, 1 = occupied, 2 = deleted (tombstone)
        int activeCorners = 0;

        for (int i = 0; i < n; i++) {
            int[] r = rectangles[i];
            int x1 = r[0], y1 = r[1], x2 = r[2], y2 = r[3];

            if (x1 < minX) minX = x1;
            if (y1 < minY) minY = y1;
            if (x2 > maxX) maxX = x2;
            if (y2 > maxY) maxY = y2;

            totalArea += (long) (x2 - x1) * (y2 - y1);

            activeCorners += toggle(table, state, mask, encode(x1, y1));
            activeCorners += toggle(table, state, mask, encode(x1, y2));
            activeCorners += toggle(table, state, mask, encode(x2, y1));
            activeCorners += toggle(table, state, mask, encode(x2, y2));
        }

        if (totalArea != (long) (maxX - minX) * (maxY - minY)) {
            return false;
        }

        if (activeCorners != 4) {
            return false;
        }

        return contains(table, state, mask, encode(minX, minY)) &&
               contains(table, state, mask, encode(minX, maxY)) &&
               contains(table, state, mask, encode(maxX, minY)) &&
               contains(table, state, mask, encode(maxX, maxY));
    }

    private static long encode(int x, int y) {
        return (((long) x) << 32) | (y & 0xFFFFFFFFL);
    }

    private static int hash(long key, int mask) {
        key ^= (key >>> 33);
        key *= 0xff51afd7ed558ccdL;
        key ^= (key >>> 33);
        return (int) key & mask;
    }

    private static int toggle(long[] table, byte[] state, int mask, long key) {
        int idx = hash(key, mask);
        int firstTombstone = -1;

        while (state[idx] != 0) {
            if (state[idx] == 1 && table[idx] == key) {
                state[idx] = 2; // Mark deleted
                return -1;
            }
            if (state[idx] == 2 && firstTombstone == -1) {
                firstTombstone = idx;
            }
            idx = (idx + 1) & mask;
        }

        // Reuse the first tombstone encountered along the probe chain if available
        int insertIdx = (firstTombstone != -1) ? firstTombstone : idx;
        table[insertIdx] = key;
        state[insertIdx] = 1;
        return 1;
    }

    private static boolean contains(long[] table, byte[] state, int mask, long key) {
        int idx = hash(key, mask);
        while (state[idx] != 0) {
            if (state[idx] == 1 && table[idx] == key) {
                return true;
            }
            idx = (idx + 1) & mask;
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna