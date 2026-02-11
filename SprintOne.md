\# Sprint 1 – Story 7.1: Load and Represent World Map

\*\*Sprint Duration:\*\* 2 weeks  

\*\*Daily Work Estimate:\*\* 2–3 hours/day  

\*\*Total Hours (approx.):\*\* 20–25 hours  

\*\*Sprint Goal:\*\*  

Implement a minimal world map loader that allows cities, terrain, and regions to exist in memory and be displayed in console. This will form the foundation for army movement, tactical battles, and future AI systems.



---

\## Definition of Done

\- Map data loads correctly from JSON/YAML.  

\- Cities, terrain features, and regions exist in memory.  

\- Console output displays cities and terrain.  

\- Queries for terrain at coordinates and nearby cities work.  

\- Basic unit tests validate loader and queries.  

---

\## Tasks / Sub-tasks

\### \*\*T1 – Define Classes \& Coordinate System\*\*  

\*\*Description:\*\* Design foundational classes for the world map and decide on a coordinate system.  

\*\*Sub-tasks:\*\*  

\- Define `WorldMap`, `City`, `Region`, `TerrainFeature` classes.  

\- Decide whether coordinates are integers or doubles (continuous 2D map).  

\- Sketch relationships between classes.  

\*\*Estimated Hours:\*\* 2  

---

\### \*\*T2 – Create Sample Map Data File\*\*  

\*\*Description:\*\* Create a minimal JSON/YAML file to test the loader.  

\*\*Sub-tasks:\*\*  

\- Define 3–5 cities with names, coordinates, and regions.  

\- Define 2–3 terrain features (mountains, rivers, forests) with coordinates.  

\- Define 1–2 regions/factions with boundaries or contained cities.  

\*\*Estimated Hours:\*\* 2  

---

\### \*\*T3 – Implement Map Loader\*\*  

\*\*Description:\*\* Parse the JSON/YAML file and populate objects in memory.  

\*\*Sub-tasks:\*\*  

\- Implement a loader method in `WorldMap` class.  

\- Handle parsing errors and missing data gracefully.  

\- Populate lists of `cities`, `terrainFeatures`, and `regions`.  

\*\*Estimated Hours:\*\* 4  

---

\### \*\*T4 – Implement Map Query Methods\*\*  

\*\*Description:\*\* Allow querying the map for terrain, cities, and distances.  

\*\*Sub-tasks:\*\*  

\- Implement `getTerrainAt(x, y)`.  

\- Implement `getCitiesInArea(x1, y1, x2, y2)`.  

\- Implement `distance(x1, y1, x2, y2)`.  

\*\*Estimated Hours:\*\* 3  

---

\### \*\*T5 – Implement Console Visualization\*\*  

\*\*Description:\*\* Print a simplified ASCII map showing cities and terrain features.  

\*\*Sub-tasks:\*\*  

\- Represent cities with symbols (e.g., `C`).  

\- Represent mountains (`^`), rivers (`~`), forests (`\*`).  

\- Optionally highlight regions with different symbols/colors.  

\*\*Estimated Hours:\*\* 4  

---

\## \*\*T6 – Unit Tests\*\*  

\*\*Description:\*\* Validate that the loader and queries work correctly.  

\*\*Sub-tasks:\*\*  

\- Test loading valid and invalid map files.  

\- Test terrain queries for known coordinates.  

\- Test city queries and distances.  

\- Test console output (optional verification).  

\*\*Estimated Hours:\*\* 3  

---

\### \*\*T7 – Buffer / Refactor / Bug Fixing\*\*  

\*\*Description:\*\* Use remaining time for bug fixing, refactoring, or polishing the map representation.  

\*\*Estimated Hours:\*\* 2–3  



---

\## Sprint Schedule



| Day   | Task(s)                                             |

| ----- | --------------------------------------------------- |

| 1     | T1 – Define classes \& coordinate system             |

| 2     | T2 – Create sample map data file                    |

| 3–4   | T3 – Implement map loader (start parsing JSON/YAML) |

| 5–6   | T3 – Finish loader \& debug                          |

| 7–8   | T4 – Implement map query methods                    |

| 9–10  | T5 – Console visualization                          |

| 11    | T6 – Unit tests                                     |

| 12–14 | T7 – Buffer / refactor / polish / final review      |



---

