class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long leftSum = 0;
        long minAvgDiff = Long.MAX_VALUE;
        int minIdx = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long rightSum = total - leftSum;

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minAvgDiff) {
                minAvgDiff = diff;
                minIdx = i;
            }
        }

        return minIdx;
    }
}