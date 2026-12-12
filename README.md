# DLSU-M Campus Map Navigator

**Section:** DATSTAL E41  
**Group:** 7  
**De La Salle University - Manila**

### Developers

- CHUANG, James David K.
- CRISTOBAL, Caeljan D.
- JAGONAP, Angelo Mikhail M.

---

A Java console program that models a campus as a graph. Places are vertices and walkable connections are edges. It loads the map from a CSV file, lists the places in A-Z order, and finds the path with the fewest stops between two places.

## 1. Features

1. **Load the map file** - reads a CSV of connections (press Enter to use the default map).
2. **Show all places (A-Z)** - prints every place in alphabetical order.
3. **Find a path between 2 places** - uses BFS to find the route with the fewest stops.
4. **Quit**

## 2. How to compile and run

### Requirements

- Java Development Kit (JDK) 17 or newer
- IntelliJ IDEA (optional)
- Git (optional)

### Download the project

Clone the repository using Git:

```bash
git clone https://github.com/ccaeljan-lang/Group7_DATSTAl_FinalProject.git
cd Group7_DATSTAl_FinalProject
```

Alternatively, download the repository as a ZIP file through GitHub and extract it.

### Option 1: Run using IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Open the downloaded project folder.

### Option 2: Compile and run using the terminal

Open a terminal in the project root folder containing `src`.

**macOS / Linux**

```bash
javac -d out -sourcepath src src/main/Main.java
java -cp out main.Main
```

**Windows (Command Prompt)**

```cmd
javac -d out -sourcepath src src\main\Main.java
java -cp out main.Main
```

### Using the program

1. Select option `1` to load the map file.
2. Press Enter to use the default map or enter a custom CSV file path.
3. Select option `2` to display all available campus locations.
4. Select option `3` to find the shortest path between two locations.
5. Select option `4` to quit the program.

> **Note:** Run the program from the project root folder because the default map is located at `src/resources/map.csv`.

### Example run screenshots

**Unloaded map**
<br>
<img width="703" height="145" alt="image" src="https://github.com/user-attachments/assets/616c66fc-b37f-4478-97dc-3e2fca1a9291" />


**Load map and display adjacency list**
<br>
<img width="702" height="417" alt="image" src="https://github.com/user-attachments/assets/b9fa2c89-33b4-443b-8634-5777b220c890" />


**Display locations**
<br>
<img width="707" height="392" alt="image" src="https://github.com/user-attachments/assets/03920936-4809-48e1-8073-0362f5a52417" />


**Shortest path between 2 included locations**
<br>
<img width="708" height="192" alt="image" src="https://github.com/user-attachments/assets/7fe5443f-e95f-4095-a9ce-5045187a81e8" />
<img width="705" height="192" alt="image" src="https://github.com/user-attachments/assets/8372a412-72ac-420c-bc78-0351c2538c35" />


**Same location**
<br>
<img width="708" height="198" alt="image" src="https://github.com/user-attachments/assets/2b7ce534-1810-4029-b047-5af09f54f0e4" />


**Invalid location**
<br>
<img width="707" height="163" alt="image" src="https://github.com/user-attachments/assets/0328f738-9ab4-4010-9147-0c8742fd81a9" />


**Disconnected graph (no path)**
<br>
<img width="706" height="400" alt="image" src="https://github.com/user-attachments/assets/cd18437e-04e0-4cd6-bc8e-67ed8d090f7a" />
<br>
Note: Created an example disconnected graph map to demonstrate no path (not committed).


**Quit**
<br>
<img width="707" height="146" alt="image" src="https://github.com/user-attachments/assets/f08e41b9-2311-456b-b763-ea7f10143d54" />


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
