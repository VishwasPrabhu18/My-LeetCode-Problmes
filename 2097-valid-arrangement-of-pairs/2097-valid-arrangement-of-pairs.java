class Solution {
    private final Map<Integer, List<Integer>> graph = new HashMap<>();
    private final List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for(int[] pair: pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];
        for(int node: outdegree.keySet()) {
            if(outdegree.get(node) - indegree.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];
        for(int i=0; i<pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int node) {
        List<Integer> neighbour = graph.get(node);

        while(neighbour != null && !neighbour.isEmpty()) {
            int next = neighbour.removeLast();
            dfs(next);
        }

        path.add(node);
    }
}