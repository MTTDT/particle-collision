package edu.ktu.ds.lab3.utils;

public class Circle {
    private Vector vector;
    private double x, y, radius, mass;
    private int collisionCount = 0;

    public Circle(double x, double y, double radius, double mass, Vector vector) {
        this.x = x;
        this.y = y;
        this.vector = vector;
        this.radius = radius;

        this.mass = mass;

    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }
    public double getMass(){return this.mass;}
    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
    public double getRadius() {
        return radius;
    }
    public Vector getVector(){return vector;}
    public void updateCollisionCount(){collisionCount+=1;}
    public int getCollisionCount(){return collisionCount;}

//    public Circle compareTime(){}
}
