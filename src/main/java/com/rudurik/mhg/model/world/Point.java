package com.rudurik.mhg.model.world;

public record Point(double x,double y) {
    
    public double distanceTo(Point other)
    {
	double delta_x = this.x - other.x;
	double delta_y = this.y - other.y;
	return Math.sqrt((delta_x*delta_x)+(delta_y*delta_y));
    }

}
