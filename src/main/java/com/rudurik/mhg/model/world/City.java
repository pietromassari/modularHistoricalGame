package com.rudurik.mhg.model.world;

import com.rudurik.mhg.model.world.abstr.HumanSettlement;

public class City extends HumanSettlement {

    public City(String name,
                Point coordinates,
                double area,
                double population) {
        super(name, coordinates, area, population);
    }

    @Override
    public double getInfluenceRadius() {
        return Math.sqrt(area) * 2;  
    }
}

