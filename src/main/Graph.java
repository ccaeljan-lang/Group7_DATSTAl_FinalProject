package main;

import java.util.HashMap;

public class Graph {
    HashMap<String, LinkedList> graph = new HashMap<>();

    public Graph() {

    }

    public void addVertex(String vertex) {
        graph.putIfAbsent(vertex, new LinkedList());
    }

    public void addEdge(String vertex1, String vertex2) {
        addVertex(vertex1);
        addVertex(vertex2);

        if (!graph.get(vertex1).contains(vertex2)) {
            graph.get(vertex1).insertNode(vertex2);
            graph.get(vertex2).insertNode(vertex1);
        }
    }

    public void displayGraph() {
        for (String vertex : graph.keySet()) {
            System.out.print(vertex + " -> ");
            graph.get(vertex).traverse();
            IO.println();
        }
    }
}
