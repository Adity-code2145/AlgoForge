class Solution {
    Map<Integer, Stack<Integer>> adj = new HashMap<>();
    Map<Integer, Integer> degree = new HashMap<>();
    List<int[]> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            adj.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(ans);

        return ans.toArray(new int[ans.size()][]);
    }

    public void dfs(int u) {

        Stack<Integer> st = adj.get(u);

        while (st != null && !st.isEmpty()) {

            int v = st.pop();

            dfs(v);

            ans.add(new int[]{u, v});
        }
    }
}
