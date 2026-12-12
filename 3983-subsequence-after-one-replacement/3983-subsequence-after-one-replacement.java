class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];

        // Initialize invalid positions
        Arrays.fill(prefix, -2);
        Arrays.fill(suffix, -2);

        // Prefix: earliest ending positions
        prefix[0] = -1;

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) break;

            prefix[i + 1] = j;
            j++;
        }

        // Already a subsequence without replacement
        if (prefix[n] != -2) {
            return true;
        }

        // Suffix: latest starting positions
        suffix[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) break;

            suffix[i] = j;
            j--;
        }

        // Try every possible replacement index
        for (int i = 0; i < n; i++) {
            if (prefix[i] != -2 &&
                suffix[i + 1] != -2 &&
                prefix[i] + 1 < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}