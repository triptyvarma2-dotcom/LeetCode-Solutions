class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> map = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph
        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            map.putIfAbsent(u, new Stack<>());
            map.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> st = new Stack<>();
        List<int[]> result = new ArrayList<>();

        st.push(start);

        // DFS / Hierholzer's Algorithm
        while (!st.isEmpty()) {

            int node = st.peek();

            if (map.containsKey(node) && !map.get(node).isEmpty()) {

                int next = map.get(node).pop();
                st.push(next);

            } else {

                int v = st.pop();

                if (!st.isEmpty()) {
                    result.add(new int[]{st.peek(), v});
                }
            }
        }

        // Reverse result
        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }
}