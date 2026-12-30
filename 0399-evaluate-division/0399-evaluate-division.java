class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0), b = equations.get(i).get(1);
            graph.computeIfAbsent(a, k -> new LinkedHashMap<>()).put(b, values[i]);
            graph.computeIfAbsent(b, k -> new LinkedHashMap<>()).put(a, 1.0 / values[i]);
        }
        double[] res = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++)
            res[i] = bfs(graph, queries.get(i).get(0), queries.get(i).get(1));
        return res;
    }

    private double bfs(Map<String, Map<String, Double>> graph, String src, String dst) {
        if (!graph.containsKey(src) || !graph.containsKey(dst))
            return -1.0;
        if (src.equals(dst))
            return 1.0;
        Deque<String> q = new ArrayDeque<>(List.of(src));
        Map<String, Double> acc = new HashMap<>(Map.of(src, 1.0)); // also the visited set
        while (!q.isEmpty()) {
            String curr = q.poll();
            for (Map.Entry<String, Double> e : graph.get(curr).entrySet()) {
                String nb = e.getKey();
                double val = acc.get(curr) * e.getValue();
                if (nb.equals(dst))
                    return val;
                if (!acc.containsKey(nb)) {
                    acc.put(nb, val);
                    q.offer(nb);
                }
            }
        }
        return -1.0;
    }
}