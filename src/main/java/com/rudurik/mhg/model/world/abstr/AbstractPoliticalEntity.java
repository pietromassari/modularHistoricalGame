package com.rudurik.mhg.model.world.abstr;

import com.rudurik.mhg.model.world.Point;
import com.rudurik.mhg.model.world.interfaces.PoliticalEntity;

public abstract class AbstractPoliticalEntity implements PoliticalEntity{
    protected String name;
    protected Point coordinates;
    protected double area;
    protected double population;
    protected PoliticalEntity parent;
    

    protected AbstractPoliticalEntity(String name,Point coordinates,double area,double population) 
    {
        this.name = name;
        this.coordinates = coordinates;
        this.area = area;
        this.population = population;
    }
    
    @Override
    public String getName() {
        return name;
    }

    @Override
    public Point getCoordinates() {
        return coordinates;
    }

    @Override
    public double getArea() {
        return area;
    }

    @Override
    public double getPopulation() {
        return population;
    }

    @Override
    public PoliticalEntity getParent() {
        return parent;
    }

    @Override
    public void setParent(PoliticalEntity parent) {
        this.parent = parent;
    }
}
