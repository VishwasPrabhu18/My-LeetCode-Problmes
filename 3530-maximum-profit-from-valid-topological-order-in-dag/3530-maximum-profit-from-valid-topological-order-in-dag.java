class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] preMask = new int[n];

        // Store prerequisites for every node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            preMask[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        long[] dp = new long[totalMasks];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Next available position
            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {

                int bit = 1 << node;

                // Already processed
                if ((mask & bit) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((preMask[node] & mask) != preMask[node]) {
                    continue;
                }

                int newMask = mask | bit;

                long profit = dp[mask] +
                  (long) score[node] * position;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return (int) dp[totalMasks - 1];
    }
}