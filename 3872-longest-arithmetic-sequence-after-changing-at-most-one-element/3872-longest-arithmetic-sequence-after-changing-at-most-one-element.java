class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        long[] diff = new long[n];
        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 1; i < n; i++) {
            diff[i] = (long) nums[i] - nums[i - 1];
        }

        // Longest arithmetic subarray ending at i
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            if (i >= 2 && diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // Longest arithmetic subarray starting at i
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && diff[i + 1] == diff[i + 2]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 1;

        for (int len : left) {
            ans = Math.max(ans, len);
        }

        // Try replacing each element
        for (int i = 0; i < n; i++) {

            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            if (i == 0 || i == n - 1) {
                continue;
            }

            int L = left[i - 1];
            int R = right[i + 1];

            long gap = (long) nums[i + 1] - nums[i - 1];

            // Connect the left arithmetic subarray
            // with one element on the right
            if (L >= 2 && gap == 2 * diff[i - 1]) {
                ans = Math.max(ans, L + 2);
            }

            // Connect one element on the left
            // with the right arithmetic subarray
            if (R >= 2 && gap == 2 * diff[i + 2]) {
                ans = Math.max(ans, R + 2);
            }

            // Connect both arithmetic subarrays
            if (L >= 2 && R >= 2 &&
                diff[i - 1] == diff[i + 2] &&
                gap == 2 * diff[i - 1]) {

                ans = Math.max(ans, L + R + 1);
            }

            // Both sides contain only one element.
            // An integer midpoint must exist.
            if (L == 1 && R == 1 && gap % 2 == 0) {
                ans = Math.max(ans, 3);
            }
        }

        return ans;
    }
}