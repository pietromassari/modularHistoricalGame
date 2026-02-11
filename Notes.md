# Overview
In our **MVC / modular architecture**, we separate **human settlements / political entities** from **natural terrain features**.  
This design allows clear, scalable expansion for tactical battles, AI, GUI rendering, and mod support.

---

# Political Entities
## Interface: `PoliticalEntity`
All settlements, states, regions, and points of interest share common properties:

```java
public interface PoliticalEntity {
    String getName();
    Point getCoordinates();
    double getArea();
    double getPopolation();           // Population of the entity
    PoliticalEntity getParent();      // Parent entity (e.g., City → State)
    double getInfluenceRadius();      // Optional influence area
}
```
Implementations
Village, Town, City
Have coordinates (Point), population, and area
Can belong to a parent (State or Region)
Represent small- to mid-level human settlements

State / Region
Aggregates multiple settlements
Maintains total population and combined area
Serves as a political or administrative entity

Notes
Using PoliticalEntity allows polymorphic queries across all settlements and states.

Hierarchy (via getParent()) supports influence areas, governance, and strategic calculations.

Terrain Features
Interface: TerrainFeature
Natural geographic features are kept separate from political entities:

public interface TerrainFeature {
    String getType();                 // e.g., "Mountain", "Hill", "Sea", "River"
    String getName();                 // Optional name
    Point getCoordinates();           // Single coordinate or central point
    double getArea();                 // Optional for spread of feature
    double getMovementCost();         // Affects movement and combat
    double contains(Point p);         // Check if point lies within feature
}
Implementations
Mountains, Hills, Rivers, Seas, Oceans, Forests

Features impact movement, combat, and strategy but have no population or governance

Can be extended easily for new terrain types

Notes
Separating terrain features from political entities ensures modular and flexible world modeling.

Future features like modifiers, bonuses, or environmental effects can attach to TerrainFeature without affecting settlements.

World Map
The WorldMap acts as the main container for all entities:

class WorldMap {
    List<PoliticalEntity> politicalEntities; // Villages, Towns, Cities, States, Regions
    List<TerrainFeature> terrainFeatures;    // Mountains, Hills, Rivers, Seas

    // Queries
    List<PoliticalEntity> getEntitiesInArea(double x1, double y1, double x2, double y2);
    List<TerrainFeature> getTerrainFeaturesInArea(double x1, double y1, double x2, double y2);
    TerrainFeature getTerrainAt(double x, double y);
}
Notes
Hierarchy: States contain settlements, Regions may contain multiple States

Queries are polymorphic and can operate on any PoliticalEntity or TerrainFeature

This foundation allows us to incrementally add tactical layers, AI, and rendering

Next Steps
Add abstract base classes for PoliticalEntity and TerrainFeature

Implement concrete examples: City, Town, State, Mountain, River, Sea

Connect WorldMap to loader / JSON data

Start ASCII map visualization for console MVP

