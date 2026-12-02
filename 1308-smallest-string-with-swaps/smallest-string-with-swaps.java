class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        Map<Integer, List<Integer>> adj = new HashMap<>();

        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }

        Set<Integer> visited = new HashSet<>();
        char[] result = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (visited.contains(i)) continue;

            List<Integer> indices = new ArrayList<>();
            dfs(i, adj, visited, indices);

            List<Character> chars = new ArrayList<>();

            for (int idx : indices) {
                chars.add(s.charAt(idx));
            }

            Collections.sort(indices);
            Collections.sort(chars);

            for (int j = 0; j < indices.size(); j++) {
                result[indices.get(j)] = chars.get(j);
            }
        }

        return new String(result);
    }

    private void dfs(int node, Map<Integer, List<Integer>> adj,
                     Set<Integer> visited, List<Integer> indices) {
        visited.add(node);
        indices.add(node);

        for (int neighbor : adj.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, adj, visited, indices);
            }
        }
    }
}