class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        int idx = m;

        // Step 1: Assign new groups to ungrouped items
        for(int i = 0; i < n; i++) {
            if(group[i] == -1) {
                group[i] = idx++;
            }
        }

        // Step 2: Store items group-wise
        List<Integer>[] groupItems = new ArrayList[n + m];

        for(int i = 0; i < n + m; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for(int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        // Step 3: Create two graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[n + m];

        for(int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for(int i = 0; i < n + m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemDegree = new int[n];
        int[] groupDegree = new int[n + m];

        // Step 4: Build graphs
        for(int i = 0; i < n; i++) {

            for(int j : beforeItems.get(i)) {

                if(group[i] == group[j]) {

                    itemGraph[j].add(i);
                    itemDegree[i]++;

                } else {

                    groupGraph[group[j]].add(group[i]);
                    groupDegree[group[i]]++;

                }
            }
        }

        // Step 5: Topological sort groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupDegree, n + m);

        if(groupOrder.size() != n + m) {
            return new int[0];
        }

        // Step 6: Topological sort items inside each group
        List<Integer> ans = new ArrayList<>();

        for(int g : groupOrder) {

            List<Integer> items = groupItems[g];

            List<Integer> itemOrder =
                topoSort(itemGraph, itemDegree, items);

            if(itemOrder.size() != items.size()) {
                return new int[0];
            }

            ans.addAll(itemOrder);
        }

        // Step 7: Convert ArrayList to int[]
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }


    // Topological Sort using BFS (Kahn's Algorithm)
    private List<Integer> topoSort(
        List<Integer>[] graph,
        int[] degree,
        int total
    ) {

        List<Integer> nodes = new ArrayList<>();

        for(int i = 0; i < total; i++) {
            if(degree[i] == 0) {
                nodes.add(i);
            }
        }

        return bfs(graph, degree, nodes);
    }


    private List<Integer> topoSort(
        List<Integer>[] graph,
        int[] degree,
        List<Integer> items
    ) {

        List<Integer> nodes = new ArrayList<>();

        for(int item : items) {
            if(degree[item] == 0) {
                nodes.add(item);
            }
        }

        return bfs(graph, degree, nodes);
    }


    private List<Integer> bfs(
        List<Integer>[] graph,
        int[] degree,
        List<Integer> nodes
    ) {

        Queue<Integer> q = new LinkedList<>(nodes);

        List<Integer> result = new ArrayList<>();

        while(!q.isEmpty()) {

            int curr = q.poll();

            result.add(curr);

            for(int next : graph[curr]) {

                degree[next]--;

                if(degree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}