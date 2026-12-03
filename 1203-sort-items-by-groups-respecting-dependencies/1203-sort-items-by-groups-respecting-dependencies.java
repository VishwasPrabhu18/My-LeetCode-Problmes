class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<Integer>[] groupGraph = new ArrayList[m];
        List<Integer>[] itemGraph = new ArrayList[n];

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: item dependency
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: group dependency
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 3: Topological sort groups
        List<Integer> sortedGroups =
          topoSort(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 4: Collect items belonging to each group
        List<Integer>[] groupItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        // Step 5: Topological sort items inside each group
        List<Integer> answer = new ArrayList<>();

        for (int g : sortedGroups) {

            List<Integer> items = groupItems[g];

            if (items.isEmpty()) {
                continue;
            }

            List<Integer> sortedItems =
              topoSortSubset(itemGraph, itemIndegree, items);

            if (sortedItems.size() != items.size()) {
                return new int[0];
            }

            answer.addAll(sortedItems);
        }

        return answer.stream()
          .mapToInt(Integer::intValue)
          .toArray();
    }

    // Topological sort for the complete graph
    private List<Integer> topoSort(
      List<Integer>[] graph,
      int[] indegree,
      int size
    ) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }

    // Topological sort only for items in one group
    private List<Integer> topoSortSubset(
      List<Integer>[] graph,
      int[] indegree,
      List<Integer> items
    ) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int item : items) {
            if (indegree[item] == 0) {
                queue.offer(item);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}