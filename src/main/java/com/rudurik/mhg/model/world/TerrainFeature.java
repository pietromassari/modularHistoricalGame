package com.rudurik.mhg.model.world;

public interface TerrainFeature {
    public String getType();
    public String getName();
    public Point getCoordinates();
    public double getArea();
    public double getMovementCost();
    public double contains(Point p);
}
