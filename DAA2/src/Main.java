import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            InputStream is = new FileInputStream("input_example.json");
            JSONObject input = new JSONObject(new JSONTokener(is));
            JSONArray graphsArray = input.getJSONArray("graphs");

            JSONArray results = new JSONArray();

            for (int i = 0; i < graphsArray.length(); i++) {
                JSONObject graphObj = graphsArray.getJSONObject(i);
                int id = graphObj.getInt("id");

                List<String> nodes = new ArrayList<>();
                JSONArray nodesArr = graphObj.getJSONArray("nodes");
                for (int j = 0; j < nodesArr.length(); j++)
                    nodes.add(nodesArr.getString(j));

                List<Edge> edges = new ArrayList<>();
                JSONArray edgesArr = graphObj.getJSONArray("edges");
                for (int j = 0; j < edgesArr.length(); j++) {
                    JSONObject e = edgesArr.getJSONObject(j);
                    edges.add(new Edge(e.getString("from"), e.getString("to"), e.getInt("weight")));
                }

                Graph graph = new Graph(nodes, edges);

                Map<String, Object> primResult = PrimAlgorithm.runPrim(graph);
                Map<String, Object> kruskalResult = KruskalAlgorithm.runKruskal(graph);

                JSONObject resultObj = new JSONObject();
                resultObj.put("graph_id", id);
                resultObj.put("input_stats", new JSONObject()
                        .put("vertices", nodes.size())
                        .put("edges", edges.size()));
                resultObj.put("prim", mapToJSON(primResult));
                resultObj.put("kruskal", mapToJSON(kruskalResult));

                results.put(resultObj);
            }

            JSONObject output = new JSONObject().put("results", results);
            try (FileWriter file = new FileWriter("output.json")) {
                file.write(output.toString(4));
            }

            System.out.println("✅ Results saved to output.json");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static JSONObject mapToJSON(Map<String, Object> map) {
        JSONObject obj = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof List<?>) {
                JSONArray arr = new JSONArray();
                for (Object o : (List<?>) entry.getValue()) {
                    if (o instanceof Edge e) {
                        arr.put(new JSONObject()
                                .put("from", e.from)
                                .put("to", e.to)
                                .put("weight", e.weight));
                    }
                }
                obj.put(entry.getKey(), arr);
            } else {
                obj.put(entry.getKey(), entry.getValue());
            }
        }
        return obj;
    }
}
