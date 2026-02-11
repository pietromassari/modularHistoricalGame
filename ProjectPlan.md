\## Project Vision:  



Create a modular, historical strategy and RPG game system in Java. The system allows building different games in historical settings, with features inspired by Mount \& Blade, Solo Levelling-style progression, and deep strategic/tactical layers like Total War or Europa Universalis. The project will start with a console-based MVP before expanding to full tactical/strategic gameplay.



---

\## Table of Contents

1\. \[Epics](#epics)  

2\. \[MVP Scope](#mvp-scope)  

3\. \[MVP Stories](#mvp-stories)  

4\. \[Story 7.1 – Load and Represent World Map (Detailed)](#story-71---load-and-represent-world-map-detailed)  

5\. \[Sprint 1 Plan](#sprint-1-plan)  

6\. \[Technology Stack](#technology-stack)  

7\. \[Class Design Suggestions](#class-design-suggestions)  

8\. \[Development Strategy](#development-strategy)  

---

\## Epics

\### Epic 1: World \& Map System

\*\*Description:\*\*  

Creation and management of the historical game world. Supports continuous 2D maps with terrain, rivers, cities, and regions. Includes loading maps from external data files, representing geographical features, and allowing armies and units to move freely.

\*\*Key Features:\*\*  

\- Load historical maps from JSON/YAML files.  

\- Represent cities, terrain, and rivers with coordinates.  

\- Support continuous movement for armies and units.  

\- Provide interfaces for querying terrain effects on movement and combat.  

---

\### Epic 2: Units, Armies \& Entities

\*\*Description:\*\*  

Model all in-game entities including individual units, armies, and characters. Units have stats (health, attack, morale, movement). Armies are collections of units. Characters are persistent entities with abilities and titles.

\*\*Key Features:\*\*  

\- Define individual units with core stats and behaviors.  

\- Group units into armies with shared commands.  

\- Model characters with persistent progression and abilities.  

\- Support AI-controlled entities for autonomous behavior.  

---

\### Epic 3: Tactical Combat

\*\*Description:\*\*  

Implement real-time tactical battles corresponding spatially to the strategic map. Simulate Mount \& Blade-style combat with unit movement, attacks, terrain modifiers, and character abilities.

\*\*Key Features:\*\*  

\- Real-time unit movement and attacks.  

\- Terrain effects on movement and combat outcomes.  

\- Quick-time events and character abilities.  

\- Persistent battle results integrated with the strategic map.  

---

\### Epic 4: Strategic Layer (Cities \& Economy)

\*\*Description:\*\*  

Overarching strategy layer with cities, resources, armies, and diplomacy. Cities produce units and resources. AI manages factions autonomously.

\*\*Key Features:\*\*  

\- City management (population, buildings, resources).  

\- Army recruitment and reinforcement.  

\- Faction AI for diplomacy, trade, and expansion.  

\- Integration with tactical combat results.  

---

\### Epic 5: Character Progression \& RPG System

\*\*Description:\*\*  

Player and NPC characters gain XP, titles, and abilities based on actions. Persistent generals and heroes influence both tactical battles and strategic decisions.

\*\*Key Features:\*\*  

\- Action-based experience system.  

\- Titles and achievements unlock based on milestones.  

\- Ability scaling with repeated use.  

\- Persistent character stats across battles and the strategic map.

---

\### Epic 6: Event \& Campaign System

\*\*Description:\*\*  

Historical campaigns, scripted events, and dynamic world changes. Events are triggered by time, locations, or player actions. Supports multiple historical eras via data-driven scripts.

\*\*Key Features:\*\*  

\- Scripted historical events and campaigns.  

\- Triggering conditions based on time, location, or player actions.  

\- Support for multiple eras with interchangeable datasets.  

\- Influence on both tactical and strategic gameplay.  

---

\### Epic 7: MVP Simulation \& Console Framework

\*\*Description:\*\*  

First minimum viable prototype for the system. Enables simulation of the world map, units, armies, tactical battles, and simple city management in console output.

\*\*Key Features:\*\*  

\- Basic world map and army movement simulation.  

\- Tactical combat simulation in console.  

\- Simple city management and unit recruitment.  

\- Basic AI for autonomous faction behavior.  

\- Player character progression and ability system.  

---

\## MVP Scope

\*\*Goal:\*\*  

Simulate a small world with these features:

\- \*\*World Map:\*\* Continuous 2D map with a few cities/regions.  

\- \*\*Units \& Armies:\*\* Individual units with basic stats, grouped into armies.  

\- \*\*Tactical Combat:\*\* Simple Mount \& Blade-style skirmishes.  

\- \*\*Strategic Layer:\*\* Cities produce units; armies move and fight.  

\- \*\*Character:\*\* Player character with basic abilities and progression.

---

\## MVP Stories

1\. \*\*Story 7.1 – Load and Represent World Map\*\*  

2\. \*\*Story 7.2 – Create Units and Armies\*\*  

3\. \*\*Story 7.3 – Trigger Battles\*\*  

4\. \*\*Story 7.4 – Basic Tactical Combat Simulation\*\*  

5\. \*\*Story 7.5 – Implement Basic AI\*\*  

6\. \*\*Story 7.6 – Basic Character Progression\*\*  

7\. \*\*Story 7.7 – Console Output for Simulation\*\*  

---

\## Story 7.1 – Load and Represent World Map (Detailed)

\*\*User Story:\*\*  

As a developer, I want to load a historical map from a data file so that regions, cities, and terrain features exist in the game world and can be used by armies and units for movement and battles.

\*\*Acceptance Criteria:\*\*  

1\. Map data loads from JSON/YAML.  

2\. Cities represented with coordinates and names.  

3\. Terrain features represented with coordinates and types.  

4\. Regions/factions defined.  

5\. Map prints in console (ASCII) with cities and terrain.  

6\. Queries available: terrain at coordinate, distance between coordinates, cities in area.

\*\*Tasks / Sub-tasks:\*\*  

\- T1 – Define classes (`WorldMap`, `City`, `Region`, `TerrainFeature`) and coordinate system.  

\- T2 – Create sample JSON/YAML map file.  

\- T3 – Implement map loader to parse JSON/YAML and populate objects.  

\- T4 – Implement query methods: `getTerrainAt(x,y)`, `getCitiesInArea()`, `distance()`.  

\- T5 – Implement console visualization (ASCII map).  

\- T6 – Unit tests for loader, queries, and console output.  

\- T7 – Buffer/refactor for bugs and clean-up.

