class Solution {
    public boolean areSimilar(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;

        int shifts = k % n;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                int originalIndex;

                if (i % 2 == 0) {
                    // Even row: left shift
                    originalIndex = (j + shifts) % n;
                } else {
                    // Odd row: right shift
                    originalIndex = (j - shifts + n) % n;
                }

                if (mat[i][j] != mat[i][originalIndex]) {
                    return false;
                }
            }
        }

        return true;
    }
}