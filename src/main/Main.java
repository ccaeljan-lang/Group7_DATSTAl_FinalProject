package main;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    static final String DEFAULT_MAP = "src/resources/map.csv";
    Graph graph = new Graph();
    LinkedList<String> places = new LinkedList<>(); // every place name, used for sort + search
    boolean loaded = false;
    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) { new Main().run(); }

    // MAIN MENU/STARTING MENU
    void run() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("===== CAMPUS MAP NAVIGATOR =====");
            System.out.println("1. Load the map file");
            System.out.println("2. Show all places (A-Z)");
            System.out.println("3. Find a path between 2 places");
            System.out.println("4. Quit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    menuLoad();
                    break;
                case "2":
                    menuShowPlaces();
                    break;
                case "3":
                    menuFindPath();
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3 or 4.");
            }
        }
    }

    // CASE 1: LOAD MAP FILE
    void menuLoad() {
        System.out.print("Map file path (press Enter for " + DEFAULT_MAP + "): ");
        String path = scanner.nextLine().trim();
        if (path.isEmpty()) {
            path = DEFAULT_MAP;
        }

        if (loadMap(path)) {
            System.out.println("Map loaded: " + places.count() + " places.");
            // Prints the graph to check it is correct
            graph.displayGraph();
        }
    }

    // CASE 2: SHOW PLACES (A-Z ORDER)
    void menuShowPlaces() {
        if (!loaded) {
            System.out.println("No map loaded yet. Choose 1 first.");
            return;
        }

        String[] sorted = SortAndSearch.sortAtoZ(places);
        System.out.println("Places (A-Z):");
        for (int i = 0; i < sorted.length; i++) {
            System.out.println((i + 1) + ". " + sorted[i]);
        }
    }

    // CASE 3: FIND PATH (BETWEEN 2 PLACES)
    void menuFindPath() {
        if (!loaded) {
            System.out.println("No map loaded yet. Choose 1 first.");
            return;
        }

        System.out.print("Start place: ");
        String startInput = scanner.nextLine();
        int startIdx = SortAndSearch.linearSearch(places, startInput);
        if (startIdx == -1) {
            System.out.println("Place not found: \"" + startInput.trim() + "\". Use option 2 to see valid places.");
            return;
        }

        System.out.print("Destination place: ");
        String endInput = scanner.nextLine();
        int endIdx = SortAndSearch.linearSearch(places, endInput);
        if (endIdx == -1) {
            System.out.println("Place not found: \"" + endInput.trim() + "\". Use option 2 to see valid places.");
            return;
        }

        // Use the exact spelling stored in the map
        String start = places.get(startIdx);
        String end = places.get(endIdx);

        List<String> path = findPath(start, end);
        if (path == null) {
            System.out.println("There is no path between " + start + " and " + end + ".");
            return;
        }

        System.out.println("Path: " + String.join(" -> ", path));
        System.out.println("Number of stops: " + (path.size() - 1));
    }

    // File Read and Mapping
    boolean loadMap(String path) {
        Graph newGraph = new Graph();
        LinkedList<String> newPlaces = new LinkedList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // Skip blank lines
                }

                // Split CSV file per comma
                String[] vertices = line.split(",");
                if (vertices.length < 2) {
                    System.out.println("Skipped bad line: " + line);
                    continue;
                }

                // Set vertex 1 to source and vertex 2 to destination
                String vertex1 = vertices[0].trim();
                String vertex2 = vertices[1].trim();

                // Creates undirected edges
                graph.addEdge(vertex1, vertex2);

                // Remember each place
                if (!newPlaces.contains(vertex1)) newPlaces.appendNode(vertex1);
                if (!newPlaces.contains(vertex2)) newPlaces.appendNode(vertex2);
            }

            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: map file not found (" + path + ").");
            return false;
        } catch (IOException e) {
            System.out.println("Error reading CSV File.");
            return false;
        }

        graph = newGraph;
        places = newPlaces;
        loaded = true;
        return true;
    }

    // BFS ALGORITHM
    void bfs(String startNode) {
        Set<String> visited = new HashSet<>();
        java.util.Queue<String> queue = new java.util.LinkedList<>();

        visited.add(startNode);
        queue.add(startNode);

        System.out.print("BFS Traversal starting from " + startNode + ": ");

        while (!queue.isEmpty()) {
            String curr = queue.poll();
            System.out.print(curr + " ");

            LinkedList<String> neighbors = graph.getNeighbors(curr);
            if (neighbors != null) {
                List<String> sortedNeighbors = new ArrayList<>();
                for (int i = 0; i < neighbors.count(); i++) {
                    sortedNeighbors.add(neighbors.get(i));
                }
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

    // Rebuilds shortest path. Returns null if no path.
    List<String> findPath(String start, String end) {
        Map<String, String> parent = new HashMap<>();
        java.util.Queue<String> queue = new java.util.LinkedList<>();

        parent.put(start, null);
        queue.add(start);

        while (!queue.isEmpty()) {
            String curr = queue.poll();

            if (curr.equals(end)) {
                LinkedList<String> reversed = new LinkedList<>();
                for (String at = end; at != null; at = parent.get(at)) {
                    reversed.insertNode(at);
                }
                List<String> path = new ArrayList<>();
                for (int i = 0; i < reversed.count(); i++) {
                    path.add(reversed.get(i));
                }
                return path;
            }

            LinkedList<String> neighbors = graph.getNeighbors(curr);
            if (neighbors != null) {
                List<String> sortedNeighbors = new ArrayList<>();
                for (int i = 0; i < neighbors.count(); i++) {
                    sortedNeighbors.add(neighbors.get(i));
                }
                Collections.sort(sortedNeighbors);

                for (String neighbor : sortedNeighbors) {
                    if (!parent.containsKey(neighbor)) {
                        parent.put(neighbor, curr);
                        queue.add(neighbor);
                    }
                }
            }
        }
        return null;
    }
}
