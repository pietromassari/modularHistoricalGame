Here is your updated architecture note, reflecting what we have actually implemented:

✅ HumanSettlement (abstract)

✅ City, Town, Village

✅ Faction (abstract + concrete examples)

✅ Control relationship entity

✅ Separation of political power from territory

✅ Relationship-based control (not simple ownership)

You can use this as your updated project tracking document.

Overview

In our MVC / modular architecture, we separate:

Human settlements (geographic population centers)

Political power groups (Factions)

Control relationships (who controls what, and by how much)

Natural terrain features

This separation ensures:

Clean domain modeling

Scalable AI systems

Support for partial control and civil conflict

Stateless factions (rebels, mercenaries, noble houses)

Dynamic conquest systems

Future diplomacy and influence mechanics

The system is designed to support deep strategy similar to Mount & Blade, Total War, and grand strategy games.

Political Domain

The political system is now divided into three independent components:

HumanSettlement → geographic + demographic entity

Faction → political power entity

Control → relationship between them

Human Settlements
Abstract Class: HumanSettlement

Represents any inhabited location with population and coordinates.

public abstract class HumanSettlement {

    protected String name;
    protected Point coordinates;
    protected double area;
    protected double population;

    protected Set<Control> controls;
}

Responsibilities

Holds demographic and geographic data

Maintains a set of Control relationships

Determines dominant faction via control percentage

Implementations

City

Town

Village

These are concrete types of settlements and may later differ in:

Recruitment capacity

Economy

Influence radius

Defensive strength

Factions
Abstract Class: Faction

Represents a political power group.

A faction:

May control settlements

May be stateless

May be military-only

May represent internal political groups

public abstract class Faction {

    protected String name;
    protected Set<Control> controls;
}

Key Features

Stores Control relationships (not raw percentages)

Can query which settlements it influences

Can exist without territory

Implementations (Current Examples)

KingdomFaction

MercenaryFaction

NobleHouseFaction

This allows:

Territorial kingdoms

Rebel groups

Mercenary bands

Internal political factions

Civil war scenarios

Control (Relationship Entity)
Class: Control

Represents the relationship between a Faction and a HumanSettlement.

public class Control {

    private final Faction faction;
    private final HumanSettlement settlement;
    private double percentage; // 0–100
}

Why Control is a Separate Entity

Control is not a property of:

The settlement alone

The faction alone

It is a relationship between them.

This allows:

Partial control (70% / 30%)

Multi-faction presence

Civil unrest modeling

Occupation vs legitimacy systems

Future expansion (military vs political control)

Relationship Model
Faction  ←→  Control  ←→  HumanSettlement


Both sides store references to Control, but the percentage exists only once inside the Control object.

This avoids duplicated data and synchronization bugs.

States (Administrative Layer)

States now act as:

Geographic groupings of settlements

Administrative units

Aggregators of population and area

States do not directly own territory.

Control exists at the HumanSettlement level.

State-level dominance can be derived from settlement control.

This allows:

Partial rebellion inside a state

Mixed control

Internal political fragmentation

Terrain Features
Interface: TerrainFeature

Natural geographic features are separate from political entities.

public interface TerrainFeature {
    String getType();
    String getName();
    Point getCoordinates();
    double getArea();
    double getMovementCost();
    boolean contains(Point p);
}

Implementations (Planned)

Mountain

Hill

River

Forest

Sea

Ocean

Terrain:

Affects movement

Affects combat

Has no population

Has no governance

This separation keeps geography independent from politics.

World Map
Class: WorldMap

Acts as the main container of the simulation.

class WorldMap {

    List<HumanSettlement> settlements;
    List<Faction> factions;
    List<Control> controls;
    List<TerrainFeature> terrainFeatures;

    // Spatial queries
    List<HumanSettlement> getSettlementsInArea(...);
    List<TerrainFeature> getTerrainFeaturesInArea(...);
}

Responsibilities

Stores all domain objects

Provides spatial queries

Serves as foundation for AI and simulation logic

Maintains single source of truth for the world

Architectural Principles Achieved

✔ Separation of territory and power
✔ Stateless factions supported
✔ Partial control supported
✔ No duplicated relationship data
✔ Extensible control mechanics
✔ Compatible with AI and tactical systems
✔ Clean domain modeling

What We Have Completed

✅ Abstract Faction
✅ Concrete faction examples
✅ Abstract HumanSettlement
✅ City, Town, Village
✅ Control relationship entity
✅ Relationship-based control system
✅ Clear package structure

Next Logical Steps

Integrate this into WorldMap

Add helper methods for:

Transfer control

Normalize percentages

Query dominant faction per state

Implement TerrainFeature concrete classes

Connect to JSON loader

Begin ASCII visualization