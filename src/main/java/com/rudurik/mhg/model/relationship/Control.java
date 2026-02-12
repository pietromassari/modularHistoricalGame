package com.rudurik.mhg.model.relationship;

import com.rudurik.mhg.model.world.abstr.Faction;
import com.rudurik.mhg.model.world.abstr.HumanSettlement;

import java.util.Objects;

public class Control {

    private final Faction faction;
    private final HumanSettlement settlement;

    private double percentage; // 0 - 100

    public Control(Faction faction,
                   HumanSettlement settlement,
                   double percentage) {

        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Control must be between 0 and 100.");
        }

        this.faction = Objects.requireNonNull(faction);
        this.settlement = Objects.requireNonNull(settlement);
        this.percentage = percentage;
    }

    public Faction getFaction() {
        return faction;
    }

    public HumanSettlement getSettlement() {
        return settlement;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Control must be between 0 and 100.");
        }
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return faction.getName() +
                " controls " +
                settlement.getName() +
                " (" + percentage + "%)";
    }
}
