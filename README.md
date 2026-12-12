# DLSU-M Campus Map Navigator

A Java console program that models a campus as a graph. Places are vertices and walkable connections are edges. It loads the map from a CSV file, lists the places in A-Z order, and finds the path with the fewest stops between two places.

## 1. Features

1. **Load the map file** - reads a CSV of connections (press Enter to use the default map).
2. **Show all places (A-Z)** - prints every place in alphabetical order.
3. **Find a path between 2 places** - uses BFS to find the route with the fewest stops.
4. **Quit**

## 2. How to compile and run

### Requirements

- Java Development Kit (JDK) 17 or newer (`javac` and `java` must work in your terminal).

### Steps to run

Open a terminal in the **project root folder** (the folder that contains `src`). The program must be run from this folder, because the default map path is `src/resources/map.csv`.

Compile:

```
javac -d out src/main/*.java
```

Run:

```
java -cp out main.Main
```

### Running in an IDE (IntelliJ IDEA)

1. Open the project folder.
2. Make sure `src` is set as the source folder.
3. Run `main.Main`, with the working directory set to the project root.

### Example run screenshots

**Unloaded map**

```
===== CAMPUS MAP NAVIGATOR =====
1. Load the map file
2. Show all places in A-to-Z order
3. Find a path between 2 places
4. Quit
Enter choice: 2

No map loaded yet. Choose 1 first.
```

**Load map and display adjacency list**

```
===== CAMPUS MAP NAVIGATOR =====
1. Load the map file
2. Show all places in A-to-Z order
3. Find a path between 2 places
4. Quit
Enter choice: 1

Map file path (press Enter for src/resources/map.csv):
Map loaded: 15 places.
St. La Salle Hall -> [Henry Sy Sr. Hall, Don Enrique Yuchengco Hall]
Don Enrique Yuchengco Hall -> [Henry Sy Sr. Hall, St. La Salle Hall, Br. Connon Hall]
Mutien Marie Hall -> [Miguel Hall, Br. William Hall]
Science and Technology Research Center -> [Velasco Hall, Enrique M. Razon Sports Center, Miguel Hall]
Gokongwei Hall -> [Miguel Hall, Br. Andrew Gonzalez Hall, Velasco Hall]
Miguel Hall -> [Gokongwei Hall, Science and Technology Research Center, Mutien Marie Hall, Br. Bloemen Hall]
Henry Sy Sr. Hall -> [Br. Bloemen Hall, Velasco Hall, St. La Salle Hall, Don Enrique Yuchengco Hall]
Velasco Hall -> [Gokongwei Hall, Br. Andrew Gonzalez Hall, Science and Technology Research Center, Henry Sy Sr. Hall]
Br. Connon Hall -> [Don Enrique Yuchengco Hall]
St. Joseph Hall -> [Br. Bloemen Hall, Br. William Hall, Faculty Center]
Br. William Hall -> [Mutien Marie Hall, St. Joseph Hall, Faculty Center]
Br. Andrew Gonzalez Hall -> [Gokongwei Hall, Velasco Hall, Enrique M. Razon Sports Center]
Enrique M. Razon Sports Center -> [Br. Andrew Gonzalez Hall, Science and Technology Research Center]
Br. Bloemen Hall -> [Miguel Hall, St. Joseph Hall, Henry Sy Sr. Hall]
Faculty Center -> [St. Joseph Hall, Br. William Hall]
```

**Display locations**

```
===== CAMPUS MAP NAVIGATOR =====
1. Load the map file
2. Show all places in A-to-Z order
3. Find a path between 2 places
4. Quit
Enter choice: 2

Places (A-Z):
1. Br. Andrew Gonzalez Hall
2. Br. Bloemen Hall
3. Br. Connon Hall
4. Br. William Hall
5. Don Enrique Yuchengco Hall
6. Enrique M. Razon Sports Center
7. Faculty Center
8. Gokongwei Hall
9. Henry Sy Sr. Hall
10. Miguel Hall
11. Mutien Marie Hall
12. Science and Technology Research Center
13. St. Joseph Hall
14. St. La Salle Hall
15. Velasco Hall
```

**Shortest path between 2 included locations**

```
Enter choice: 3

Start place: Br. Connon Hall
Destination place: Gokongwei Hall
Path: Br. Connon Hall -> Don Enrique Yuchengco Hall -> Henry Sy Sr. Hall -> Velasco Hall -> Gokongwei Hall
Number of stops: 4
```

```
Enter choice: 3

Start place: St. La Salle Hall
Destination place: Gokongwei Hall
Path: St. La Salle Hall -> Henry Sy Sr. Hall -> Velasco Hall -> Gokongwei Hall
Number of stops: 3
```

**Same location**

```
Enter choice: 3

Start place: Velasco Hall
Destination place: velasco hall
Path: Velasco Hall
Number of stops: 0
```

**Invalid location**

```
Enter choice: 3

Start place: Invalid building
Place not found: "Invalid building". Use option 2 to see valid places.
```

**Disconnected graph (no path)**

```
Enter choice: 3

Start place: Research Center
Destination place: Gate
There is no path between Research Center and Gate.
```

Note: an example disconnected graph map was created to demonstrate "no path" (not committed).

**Quit**

```
Enter choice: 4

Goodbye!
```

## 3. Project structure

### Files and description

| Files | Function Description |
|---|---|
| `Main.java` | Entry point of the program. Displays the main menu, reads the map file, lists places A-Z, and finds the shortest path between two places using BFS. |
| `Graph.java` | Implements the campus map as an adjacency list using a HashMap. Provides methods to add vertices, add undirected edges, display the graph, and retrieve a vertex's neighbors. |
| `LinkedList.java` | Generic singly linked list used to store places and adjacency lists. Supports insert at front, append, delete from head, traversal, search, and counting nodes. |
| `Queue.java` | Custom FIFO queue implemented with linked nodes. Provides enqueue, dequeue, and isEmpty operations used for breadth-first traversal. |
| `SortAndSearch.java` | Utility class containing the linear search algorithm (looks up a place name, case-insensitive) and insertion sort (sorts all places alphabetically A-Z). |
| `map.csv` | Input data file storing the campus map as pairs of connected places per line (e.g., Gate,Admin), which is parsed to build the graph. |

### Data structures and algorithms

**Data structures**

- **Graph:** The program uses an undirected, unweighted graph to represent campus locations and their connections. An adjacency list stores the neighbors of each vertex, allowing BFS to find the shortest path based on the number of edges.
- **Linked List:** A singly linked list stores unique campus locations and their neighboring vertices. It allows dynamic insertion of locations and is used in searching, sorting preparation, and path reconstruction.
- **Queue:** The queue follows the First-In, First-Out (FIFO) principle and is used in BFS to process neighboring locations level by level, allowing the program to find the path with the fewest edges.
- **Hash Map:** The HashMap associates each campus location with its neighboring vertices for efficient retrieval. It also stores the parent of each visited vertex during BFS to prevent repeated visits and reconstruct the shortest path.
- **Array:** Arrays temporarily store campus locations for alphabetical sorting using Insertion Sort. They provide direct access through indices.
- **ArrayList:** The ArrayList temporarily stores neighboring locations for alphabetical arrangement during BFS. It also stores the reconstructed shortest path before displaying it to the user.
- **Hash Set:** The HashSet keeps track of visited locations during BFS, preventing repeated visits and unnecessary graph traversal.

**Algorithms**

- **Breadth-First Search (BFS):** Finds the shortest path between two campus locations by exploring neighboring locations level by level using a queue. It determines the route with the fewest connections.
- **Insertion Sort:** Arranges campus locations alphabetically by comparing each element with previous elements and shifting them into their correct positions.
- **Linear Search:** Validates the starting location and destination entered by the user by checking each stored location until a match is found. Returns -1 if the location does not exist.

## 4. Member contributions

| Member Responsible | Assigned Tasks and Contributions |
|---|---|
| CHUANG, James David K. | Insertion Sort and Linear Search (`SortAndSearch.java`), Main Menu options (`menuLoad`, `menuShowPlaces`, `menuFindPath`), refactored BFS (`findPath`), wrote the README file, and helped with the creation of the PPT. |
| CRISTOBAL, Caeljan D. | Spearheaded the workflow of the program, Queue linked list implementation and its methods, Graph data structure and its methods using a hashmap, testing of the initial map file with querying, created final CSV map using DLSU buildings, testing of the map, final report documentation, created the PPT, and README file. |
| JAGONAP, Angelo Mikhail M. | Program testing with querying from the map CSV file and evaluating pathfinding accuracy using Queue, LinkedList, and BFS algorithm implementations, Graph printing implementation, final demo, testing, creating the PPT for the presentation, and BFS algorithm usage and explanation. |
