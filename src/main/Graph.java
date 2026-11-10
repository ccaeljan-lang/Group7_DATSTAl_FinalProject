package main;

import java.util.HashMap;

public class Graph {
    HashMap<String, LinkedList<String>> graph = new HashMap<>();

    // GRAPH CONSTRUCTOR
    public Graph() {

    }

    // ADD VERTEX METHOD
    public void addVertex(String vertex) {

        // Add a vertex only if it does not already exist
        graph.putIfAbsent(vertex, new LinkedList<>());
    }

    // ADD EDGE METHOD
    public void addEdge(String vertex1, String vertex2) {

        // Add both vertices to the graph
        addVertex(vertex1);
        addVertex(vertex2);

        // Check if the edge already exists
        if (!graph.get(vertex1).contains(vertex2)) {

            // Connect the two vertices
            graph.get(vertex1).insertNode(vertex2);
            graph.get(vertex2).insertNode(vertex1);
        }
    }

    // DISPLAY GRAPH METHOD
    public void displayGraph() {

        // Traverse each vertex in the graph
        for (String vertex : graph.keySet()) {

            System.out.print(vertex + " -> ");

            // Display the adjacent vertices
            graph.get(vertex).traverse();

            System.out.println();
        }
    }

    // Get the adjacency list for a given vertex
    public LinkedList<String> getNeighbors(String vertex) {
        return graph.get(vertex);
    }
}
