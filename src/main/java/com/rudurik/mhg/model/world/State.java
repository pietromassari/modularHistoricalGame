package com.rudurik.mhg.model.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.rudurik.mhg.model.world.abstr.AbstractPoliticalEntity;
import com.rudurik.mhg.model.world.abstr.HumanSettlement;

public class State extends AbstractPoliticalEntity {

    private final List<HumanSettlement> settlements = new ArrayList<>();

    public State(String name) {
        super(name, null, 0, 0);
    }

    public void addSettlement(HumanSettlement settlement) {
        settlements.add(settlement);
        settlement.setParent(this);
        recalculateStats();
    }

    public List<HumanSettlement> getSettlements() {
        return Collections.unmodifiableList(settlements);
    }

    private void recalculateStats() {
        this.population = settlements.stream()
                .mapToDouble(HumanSettlement::getPopulation)
                .sum();

        this.area = settlements.stream()
                .mapToDouble(HumanSettlement::getArea)
                .sum();
    }

    @Override
    public double getInfluenceRadius() {
        return Math.sqrt(area) * 3;
    }
}
