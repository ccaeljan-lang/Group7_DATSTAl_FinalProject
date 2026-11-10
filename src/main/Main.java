package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    Graph graph = new Graph();

    public void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("src/resources/map.csv"));

            String line;

            while ((line = br.readLine()) != null) {
                String[] vertices = line.split(",");

                String vertex1 = vertices[0].trim();
                String vertex2 = vertices[1].trim();

                graph.addEdge(vertex1, vertex2);
            }

            br.close();
        } catch (IOException e) {
            IO.println("Error reading CSV File.");
        }

        // TINGIN DITO
        // JAMIE ITO YUNG PARA SA DISPLAYING NG GRAPH HEHEHEHEHEHE
        graph.displayGraph();
    }

    // KAY ANGELO TONG PART NA TOH CINOMMENT KO LANG MUNA
    /**
    Queue queue = new Queue();

    void bfs(String startNode) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new java.util.LinkedList<>();

        visited.add(startNode);
        queue.add(startNode);

        System.out.print("BFS Traversal starting from " + startNode + ": ");

        while (!queue.isEmpty()) {
            String curr = queue.poll();
            System.out.print(curr + " ");

            LinkedList<String> neighbors = adjList.get(curr);
            if (neighbors != null) {

                List<String> sortedNeighbors = new ArrayList<>(neighbors);
                Collections.sort(sortedNeighbors);

                for (String neighbor : sortedNeighbors) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }
        }
        System.out.println();
    } **/
}
