package com.rudurik.mhg.model.world.interfaces;

import com.rudurik.mhg.model.world.Point;

public interface TerrainFeature {
    public String getType();
    public String getName();
    public Point getCoordinates();
    public double getArea();
    public double getMovementCost();
    public boolean contains(Point p);
}
