package com.rudurik.mhg.model.world.abstr;

import com.rudurik.mhg.model.world.Point;
import com.rudurik.mhg.model.world.interfaces.TerrainFeature;

public abstract class AbstractTerrainFeature implements TerrainFeature {
    protected String name;
    protected String type;
    protected Point center;
    protected double area;
    protected double movementCost;

}
