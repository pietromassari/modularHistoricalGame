package com.rudurik.mhg.model.world;

public interface PoliticalEntity {
    public String getName();
    public Point getCoordinates();
    public double getArea();
    public double getPopolation();
    public PoliticalEntity getParent();
    public double getInfluenceRadius();
}
