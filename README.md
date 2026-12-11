# Flood Evacuation Route Finder
Java 21 / JavaFX 21 / Maven. Open pom.xml in IntelliJ and run flood.Launcher, or use `bash mvnw clean javafx:run` (Windows: `mvnw.cmd clean javafx:run`).

Select a starting location and either a specific evacuation center or the nearest reachable center. Choose A* or Dijkstra. Use the graph editor to add a location (optionally a shelter), add an undirected connection with a positive decimal distance, change a selected connection's weight, or remove a connection. Check a road or click its graph line to toggle flooding. The route and search trace refresh automatically. Edits are in memory only and reset on restart. The circular layout is schematic, not geographic; dense graphs may have overlapping labels.

## Model
Vertices and roads are mutable ArrayLists. Each road has an ACCESSIBLE/BLOCKED two-state FSM. Searches ignore blocked roads. A* uses a scaled Euclidean heuristic based on schematic unit-circle coordinates: scale = minimum weight / geometric road length. This makes the heuristic consistent for arbitrary positive weights; for nearest-center mode use the minimum heuristic to all centers. Dijkstra sets h=0. Both algorithms choose the open vertex with minimum g+h. Distances are in kilometers but are illustrative, not measured; flood reports and shelter availability are not live. Do not use for real emergency navigation.

## Facility references (documented past use, not current availability)
- Baseco: https://newsinfo.inquirer.net/2281587/manila-evacuation-centers-remain-active-amid-habagat-rains
- Delpan: https://pco.gov.ph/presidential-speech/remarks-by-president-ferdinand-r-marcos-jr-during-his-visit-to-delpan-sports-complex-and-delpan-evacuation-center/
- Antonio Regidor: https://www.pna.gov.ph/articles/1254848
- A.C. Herrera: https://mb.com.ph/2026/08/29/manila-opens-evacuation-centers-amid-heavy-rains-flooding
