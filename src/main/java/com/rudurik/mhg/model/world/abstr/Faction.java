package com.rudurik.mhg.model.world.abstr;


import java.util.*;
import java.util.stream.Collectors;

import com.rudurik.mhg.model.relationship.Control;

public abstract class Faction {

    protected String name;

    // Controls where this faction has influence
    protected final Set<Control> controls = new HashSet<>();

    protected Faction(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addControl(Control control) {
        controls.add(control);
    }

    public void removeControl(Control control) {
        controls.remove(control);
    }

    public Set<Control> getControls() {
        return Collections.unmodifiableSet(controls);
    }

    public Map<HumanSettlement, Double> getControlledSettlements() {
        return controls.stream()
                .collect(Collectors.toMap(
                        Control::getSettlement,
                        Control::getPercentage
                ));
    }

    public boolean isStateless() {
        return controls.isEmpty();
    }

    @Override
    public String toString() {
        return name;
    }
}
