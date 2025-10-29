import java.util.*;

public class KruskalAlgorithm {
    static class UnionFind {
        private final Map<String, String> parent = new HashMap<>();

        public String find(String x) {
            if (!parent.containsKey(x)) parent.put(x, x);
            if (!parent.get(x).equals(x))
                parent.put(x, find(parent.get(x)));
            return parent.get(x);
        }

        public void union(String x, String y) {
            parent.put(find(x), find(y));
        }
    }

    public static Map<String, Object> runKruskal(Graph graph) {
        long startTime = System.nanoTime();
        int operations = 0;

        List<Edge> sortedEdges = new ArrayList<>(graph.edges);
        Collections.sort(sortedEdges);

        UnionFind uf = new UnionFind();
        List<Edge> mst = new ArrayList<>();

        for (Edge edge : sortedEdges) {
            String root1 = uf.find(edge.from);
            String root2 = uf.find(edge.to);
            operations++;
            if (!root1.equals(root2)) {
                uf.union(root1, root2);
                mst.add(edge);
            }
        }

        long endTime = System.nanoTime();
        int totalCost = mst.stream().mapToInt(e -> e.weight).sum();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("mst_edges", mst);
        result.put("total_cost", totalCost);
        result.put("operations_count", operations);
        result.put("execution_time_ms", (endTime - startTime) / 1_000_000.0);

        return result;
    }
}
