Cycle Detection in Graph using DFS
name: abdul Mobin Rahmani
GROUP: IT-2503

 Description
This project implements a cycle detection algorithm for an undirected graph using Depth-First Search (DFS).

The program checks whether the graph contains at least one cycle.

 Features
- DFS traversal
- Visited node tracking
- Parent tracking
- Cycle detection in an undirected graph

 Methods
 hasCycle()
Returns:
- true → if the graph contains a cycle
- false → if the graph is acyclic

 How It Works
The algorithm uses DFS to traverse the graph.

A cycle exists if:
- A node is visited again
- And the visited node is not the parent of the current node

 Files
- Graph.java
- Main.java

cycle Output:
 <img width="543" height="94" alt="image" src="https://github.com/user-attachments/assets/1c95983c-7478-4e34-92a6-a7690d8295ab" />

Note: witheout cycle the output will be like this: Graph does not contain a cycle.

 Time Complexity
O(V + E)

Where:
- V = number of vertices
- E = number of edges
