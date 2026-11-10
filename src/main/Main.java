package main;

import java.util.*;
import java.util.LinkedList;
import java.util.Queue;

public class Main {

    Queue queue = new Queue;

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
    }



}
