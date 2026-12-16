class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Calculate non-decreasing lengths from left
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Calculate non-decreasing lengths from right
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Initially, consider no replacement
        int ans = 1;

        for (int i = 0; i < n; i++) {
            // Replace current element and extend left
            int leftLength = (i > 0) ? left[i - 1] + 1 : 1;

            // Replace current element and extend right
            int rightLength = (i < n - 1) ? right[i + 1] + 1 : 1;

            ans = Math.max(ans, Math.max(leftLength, rightLength));

            // Check whether both sides can be connected
            if (i > 0 && i < n - 1 &&
              nums[i - 1] <= nums[i + 1]) {

                int combined = left[i - 1] + 1 + right[i + 1];

                ans = Math.max(ans, combined);
            }
        }

        return ans;
    }
}