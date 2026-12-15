class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {
                    int bottomRow = i;
                    int rightCol = j;

                    // Find bottom row
                    while (bottomRow + 1 < m &&
                           land[bottomRow + 1][j] == 1) {
                        bottomRow++;
                    }

                    // Find rightmost column
                    while (rightCol + 1 < n &&
                           land[i][rightCol + 1] == 1) {
                        rightCol++;
                    }

                    result.add(new int[]{
                        i, j, bottomRow, rightCol
                    });

                    // Mark the entire rectangle as visited
                    for (int r = i; r <= bottomRow; r++) {
                        for (int c = j; c <= rightCol; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}