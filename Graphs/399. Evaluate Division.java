/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved LeetCode 399 using weighted adjacency lists and DFS with backtracking to evaluate division queries.
/* "This problem is a weighted graph traversal problem. Each equation creates two directed edges with reciprocal weights. DFS finds a path between variables, multiplying edge weights along that path." */

class Solution {
    // DFS to find a path from src to dst and calculate the product.
    private void dfs(Map<String, List<Pair<String, Double>>> adj,String src,String dst,Set<String> visited,double product,double[] ans) {
        // Avoid revisiting an already visited node.
        if (visited.contains(src)) {
            return;
        }
        visited.add(src);
        // Destination found: store the calculated product.
        if (src.equals(dst)) {
            ans[0] = product;
            return;
        }
        // Explore all neighboring nodes.
        for (Pair<String, Double> p : adj.getOrDefault(src, new ArrayList<>())) {
            String v = p.key;
            double val = p.value;
            dfs(adj, v, dst, visited, product * val, ans);
        }
    }
    public double[] calcEquation(List<List<String>> equations,double[] values,List<List<String>> queries) {
        int n = equations.size();
        // Build the adjacency list.
        Map<String, List<Pair<String, Double>>> adj = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String u = equations.get(i).get(0);
            String v = equations.get(i).get(1);
            double val = values[i];
            // u / v = val
            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(new Pair<>(v, val));
            // v / u = 1 / val
            adj.computeIfAbsent(v, k -> new ArrayList<>()).add(new Pair<>(u, 1.0 / val));
        }
        double[] result = new double[queries.size()];
        // Process each query independently.
        for (int i = 0; i < queries.size(); i++) {
            String src = queries.get(i).get(0);
            String dst = queries.get(i).get(1);
            double[] ans = {-1.0};
            double product = 1.0;
            if (adj.containsKey(src)) {
                Set<String> visited = new HashSet<>();
                dfs(adj, src, dst, visited, product, ans);
            }
            result[i] = ans[0];
        }
        return result;
    }
    // Helper class to store a neighboring node and its weight.
    static class Pair<K, V> {
        K key;
        V value;
        Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}


// Time Complexity :- O(Q * (V + E).
// Space Complexity :- O(V + E).
