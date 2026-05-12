import java.util.*;
public class Graph {
    private Map<Integer, List<Integer>> adjList;
    public Graph() {
        adjList = new HashMap<>();
    }
    public void addVertex(Vertex v) {
        adjList.putIfAbsent(v.getId(), new ArrayList<>());
    }
    public void addEdge(int from, int to) {
        adjList.get(from).add(to);
        adjList.get(to).add(from);
    }
    public void printGraph() {
        for (int v : adjList.keySet()) {
            System.out.print(v + ": ");
            for (int neighbor : adjList.get(v)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }
    public void bfs(int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        boolean shouldPrint = adjList.size() <= 10;
        visited.add(start);
        queue.add(start);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            if (shouldPrint) System.out.print(v + " ");
            for (int neighbor : adjList.get(v)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        if (shouldPrint) System.out.println();
    }
    public void dfs(int start) {
        Set<Integer> visited = new HashSet<>();
        boolean shouldPrint = adjList.size() <= 10;
        dfsRecursive(start, visited, shouldPrint);
        if (shouldPrint) System.out.println();
    }
    private void dfsRecursive(int v, Set<Integer> visited, boolean shouldPrint) {
        visited.add(v);
        if (shouldPrint) System.out.print(v + " ");
        for (int neighbor : adjList.get(v)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, shouldPrint);
            }
        }
    }
}