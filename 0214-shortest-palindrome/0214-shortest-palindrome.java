class Solution {
    public String shortestPalindrome(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }

        String rev = new StringBuilder(s).reverse().toString();
        // Sentinel '#' prevents overlap between s and rev during prefix matching
        String combined = s + "#" + rev;

        int[] lps = computeLPS(combined);
        int longestPalindromicPrefixLen = lps[combined.length() - 1];

        // Reverse only the non-palindromic suffix and prepend it to s
        String suffixToPrepend = rev.substring(0, s.length() - longestPalindromicPrefixLen);
        return suffixToPrepend + s;
    }

    private int[] computeLPS(String pattern) {
        int n = pattern.length();
        int[] lps = new int[n];
        int len = 0; // Length of the previous longest prefix suffix
        int i = 1;

        while (i < n) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna