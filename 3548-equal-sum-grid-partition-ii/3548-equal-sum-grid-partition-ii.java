class Solution {
    private static final int MAX = 100001;
    
    public boolean canPartitionGrid(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        long totalSum = 0;

        int[] totalFreq = new int[MAX];

        // Calculate total sum and frequencies
        for (int[] row : grid) {
            for (int val : row) {
                totalSum += val;
                totalFreq[val]++;
            }
        }

        // --------------------------------
        // 1. Check horizontal cuts
        // --------------------------------

        int[] topFreq = new int[MAX];
        int[] bottomFreq = totalFreq.clone();

        long topSum = 0;

        for (int r = 1; r < m; r++) {

            // Move current row into top section
            for (int c = 0; c < n; c++) {

                int val = grid[r - 1][c];

                topSum += val;
                topFreq[val]++;
                bottomFreq[val]--;
            }

            long bottomSum = totalSum - topSum;

            if (topSum == bottomSum) {
                return true;
            }

            if (topSum > bottomSum) {

                long diff = topSum - bottomSum;

                if (canRemove(grid, 0, r, 0, n,
                              diff, topFreq)) {
                    return true;
                }

            } else {

                long diff = bottomSum - topSum;

                if (canRemove(grid, r, m, 0, n,
                              diff, bottomFreq)) {
                    return true;
                }
            }
        }

        // --------------------------------
        // 2. Check vertical cuts
        // --------------------------------

        int[] leftFreq = new int[MAX];
        int[] rightFreq = totalFreq.clone();

        long leftSum = 0;

        for (int c = 1; c < n; c++) {

            // Move current column into left section
            for (int r = 0; r < m; r++) {

                int val = grid[r][c - 1];

                leftSum += val;
                leftFreq[val]++;
                rightFreq[val]--;
            }

            long rightSum = totalSum - leftSum;

            if (leftSum == rightSum) {
                return true;
            }

            if (leftSum > rightSum) {

                long diff = leftSum - rightSum;

                if (canRemove(grid, 0, m, 0, c,
                              diff, leftFreq)) {
                    return true;
                }

            } else {

                long diff = rightSum - leftSum;

                if (canRemove(grid, 0, m, c, n,
                              diff, rightFreq)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean canRemove(
        int[][] grid,
        int r1, int r2,
        int c1, int c2,
        long diff,
        int[] freq
    ) {

        if (diff <= 0 || diff >= MAX) {
            return false;
        }

        int height = r2 - r1;
        int width = c2 - c1;

        // Cannot remove the only cell
        if (height == 1 && width == 1) {
            return false;
        }

        // Single row: only endpoints are removable
        if (height == 1) {

            return grid[r1][c1] == diff ||
                   grid[r1][c2 - 1] == diff;
        }

        // Single column: only endpoints are removable
        if (width == 1) {

            return grid[r1][c1] == diff ||
                   grid[r2 - 1][c1] == diff;
        }

        // 2D rectangle: any cell is removable
        return freq[(int) diff] > 0;
    }
}