package com.rudurik.mhg.model.world.abstr;



import java.util.*;

import com.rudurik.mhg.model.relationship.Control;
import com.rudurik.mhg.model.world.Point;
import com.rudurik.mhg.model.world.State;

public abstract class HumanSettlement {

    protected String name;
    protected Point coordinates;
    protected double area;
    protected double population;

    // Controls affecting this settlement
    protected final Set<Control> controls = new HashSet<>();

    protected HumanSettlement(String name,
                              Point coordinates,
                              double area,
                              double population) {

        this.name = name;
        this.coordinates = coordinates;
        this.area = area;
        this.population = population;
    }

    public String getName() {
        return name;
    }

    public Point getCoordinates() {
        return coordinates;
    }

    public double getArea() {
        return area;
    }

    public double getPopulation() {
        return population;
    }

    public void addControl(Control control) {
        controls.add(control);
    }

    public Set<Control> getControls() {
        return Collections.unmodifiableSet(controls);
    }

    public Faction getDominantFaction() {
        return controls.stream()
                .max(Comparator.comparingDouble(Control::getPercentage))
                .map(Control::getFaction)
                .orElse(null);
    }

    @Override
    public String toString() {
        return name + " (Pop: " + population + ")";
    }

    public double getInfluenceRadius() {
	return 0;
    }

    public void setParent(State state) {
	// TODO Auto-generated method stub
	
    }
}
