package com.rudurik.mhg.model.world.interfaces;

import com.rudurik.mhg.model.world.Point;

public interface PoliticalEntity {
    public String getName();
    public Point getCoordinates();
    public double getArea();
    public double getPopulation();
    public PoliticalEntity getParent();
    public double getInfluenceRadius();
    void setParent(PoliticalEntity parent);
}
