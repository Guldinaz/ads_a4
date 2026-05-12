import java.util.Random;
public class Experiment {
    public void runMultipleTests() {
        int[] sizes = {10, 30, 100}; // [cite: 60, 61, 62]
        System.out.println("Graph Size | BFS Time (ns) | DFS Time (ns)");
        for (int size : sizes) {
            Graph g = new Graph();
            for (int i = 0; i < size; i++) g.addVertex(new Vertex(i));
            Random rand = new Random();
            for (int i = 0; i < size * 2; i++) {
                int u = rand.nextInt(size);
                int v = rand.nextInt(size);
                if (u != v) g.addEdge(u, v);
            }
            if (size == 10) {
                System.out.println("\nSmall Graph Order");
                g.printGraph();
                System.out.print("BFS Order: "); g.bfs(0);
                System.out.print("DFS Order: "); g.dfs(0);
            }
            long startBfs = System.nanoTime();
            g.bfs(0);
            long endBfs = System.nanoTime();
            long startDfs = System.nanoTime();
            g.dfs(0);
            long endDfs = System.nanoTime();
            System.out.printf("%-10d | %-13d | %-13d\n", size, (endBfs - startBfs), (endDfs - startDfs));
        }
    }
    public void printResults() {
        System.out.println("\nExperiments completed.");
    }
}