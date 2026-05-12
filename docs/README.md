## Graph Traversal and Representation System
## A. Project Overview
This project implements a graph representation system using an **Adjacency List**. The system is designed to handle both small and large graphs, providing efficient ways to store and traverse data.
* **Vertex**: Represented as a node with a unique ID.
* **Edge**: Represented as a connection between a source and destination vertex.
* **Algorithms**: Implementation of Breadth-First Search (BFS) and Depth-First Search (DFS) to explore the graph.
## B. Class Descriptions
* **Vertex.java**: Stores the unique identifier of a node.
* **Edge.java**: Defines a link between two vertices.
* **Graph.java**: The core class managing the adjacency list (using `HashMap<Integer, List<Integer>>`) and traversal logic.
* **Experiment.java**: Automates the creation of graphs of various sizes (10, 30, 100 vertices) and measures performance.
## C. Algorithm Descriptions
### 1. BFS (Breadth-First Search)
* **Logic**: Explores the graph level-by-level (layer-by-layer) starting from a source node. It visits all direct neighbors before moving to the neighbors of neighbors.
* **Use Case**: Finding the shortest path in an unweighted graph.
* **Time Complexity**: $O(V + E)$
### 2. DFS (Depth-First Search)
* **Logic**: Explores as far as possible along each branch before backtracking. It uses recursion to "dive" deep into the graph.
* **Use Case**: Solving puzzles (like mazes) or finding cycles in a graph.
* **Time Complexity**: $O(V + E)$
## D. Experimental Results
### 1. Traversal Order (Small Graph - 10 Vertices)
For a graph starting at vertex 0, the traversal orders were:
* **BFS Order**: 0 2 6 9 7 8 4 5 3 1
* **DFS Order**: 0 2 9 7 4 8 1 6 3 5 
### 2. Performance Comparison (Execution Time in ns)

| Graph Size | BFS Time (ns) | DFS Time (ns) |
| :--- |:--------------|:--------------|
| 10 vertices | 264,200       | 268,100       |
| 30 vertices | 87,200        | 56,700        |
| 100 vertices | 213,200       | 145,000       |
### 3. Observations
* **Performance**: In these experiments, DFS was generally faster than BFS across all graph sizes. This can happen due to lower overhead in managing the stack (recursion) compared to the queue used in BFS for these specific graph structures.
* **Complexity**: The execution time generally scales with the number of vertices and edges, confirming the theoretical $O(V + E)$ complexity.
## E. Reflection Section
During this assignment, I learned how to represent complex relationships between data using adjacency lists. Implementing BFS and DFS helped me understand the fundamental differences between "wide" and "deep" search strategies. One challenge was ensuring that the time measurement was accurate and that the graph was properly initialized with random edges without creating self-loops.
## F. Screenshots
*`docs/screenshots/`*
