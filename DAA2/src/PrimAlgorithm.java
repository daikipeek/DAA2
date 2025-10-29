import java.util.*;

public class PrimAlgorithm {
    public static Map<String, Object> runPrim(Graph graph) {
        long startTime = System.nanoTime();
        int operations = 0;

        Map<String, List<Edge>> adj = new HashMap<>();
        for (String node : graph.nodes) adj.put(node, new ArrayList<>());
        for (Edge e : graph.edges) {
            adj.get(e.from).add(e);
            adj.get(e.to).add(new Edge(e.to, e.from, e.weight));
        }

        Set<String> visited = new HashSet<>();
        List<Edge> mst = new ArrayList<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        String start = graph.nodes.get(0);
        visited.add(start);
        pq.addAll(adj.get(start));

        while (!pq.isEmpty() && visited.size() < graph.nodes.size()) {
            Edge edge = pq.poll();
            operations++;

            if (visited.contains(edge.to)) continue;
            visited.add(edge.to);
            mst.add(edge);
            for (Edge next : adj.get(edge.to)) {
                if (!visited.contains(next.to)) pq.add(next);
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
