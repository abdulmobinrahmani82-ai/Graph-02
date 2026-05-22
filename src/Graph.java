import java.util.*;

public class Graph {

    private Map<Integer, List<Integer>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    // add vertex
    public void addVertex(int vertex) {
        adjList.putIfAbsent(vertex, new ArrayList<>());
    }

    // add edge Undirected Graph
    public void addEdge(int source, int destination) {
        adjList.get(source).add(destination);
        adjList.get(destination).add(source);
    }

    // main cycle detection method
    public boolean hasCycle() {

        Set<Integer> visited = new HashSet<>();

        for (int node : adjList.keySet()) {

            if (!visited.contains(node)) {

                if (dfs(node, visited, -1)) {
                    return true;
                }
            }
        }

        return false;
    }

    // DFS method
    private boolean dfs(int current,
                        Set<Integer> visited,
                        int parent) {

        visited.add(current);

        for (int neighbor : adjList.get(current)) {

            // if not visited
            if (!visited.contains(neighbor)) {

                if (dfs(neighbor, visited, current)) {
                    return true;
                }
            }

            //  if visited and not parent => cycle
            else if (neighbor != parent) {
                return true;
            }
        }

        return false;
    }
}
