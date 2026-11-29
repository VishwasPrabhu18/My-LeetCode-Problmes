class Solution {
    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        // 1. initialize DSU (Disjoint Set Union)
        for(int i=0; i<n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // 2. Process each request
        for(int i=0; i<requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // 3. Already in the same group
            if(rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // 4. Check all restriction
            for(int[] restriction: restrictions) {
                int x = find(restriction[0]);
                int y = find(restriction[1]);

                if((x == rootU && y == rootV) || (x == rootV && y == rootU)) {
                    valid = false;
                    break;
                }
            }

            // 5. Merge if no restriction is valid
            if(valid) {
                parent[rootU] = rootV;
                result[i] = true;
            }
        }

        return result;
    }

    // Find with path compression
    private int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
}