class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] == x)
            return x;

        return parent[x] = find(parent[x]);
    }

    boolean union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py)
            return true;

        parent[py] = px;
        return true;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {

                int x = r[0];
                int y = r[1];

                int px = find(x);
                int py = find(y);

                // Would this request violate a restriction?
                if ((px == pu && py == pv) ||
                    (px == pv && py == pu)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(pu, pv);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}