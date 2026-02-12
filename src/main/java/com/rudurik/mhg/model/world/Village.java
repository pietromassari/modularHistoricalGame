package com.rudurik.mhg.model.world;

import com.rudurik.mhg.model.world.abstr.HumanSettlement;

public class Village extends HumanSettlement {

    public Village(String name,
                   Point coordinates,
                   double area,
                   double population) {
        super(name, coordinates, area, population);
    }

    @Override
    public double getInfluenceRadius() {
        return Math.sqrt(area);
    }
}
