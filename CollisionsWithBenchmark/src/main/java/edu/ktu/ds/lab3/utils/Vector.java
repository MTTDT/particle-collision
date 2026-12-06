package edu.ktu.ds.lab3.utils;

public class Vector {
    private double x, y, storedX, storedY;
    public Vector(double x, double y){
        this.x = x;
        this.y = y;
    }
    public double getX(){return x;}
    public double getY(){return y;}
    public void setX(double x){this.x = x;}
    public void setY(double y){this.y = y;}
    public void storeXY(){this.storedX = x; this.storedY = y; x = 0; y = 0;}
    public void loadXY(){x = this.storedX; y = this.storedY;}
}
