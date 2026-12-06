package edu.ktu.ds.lab3.utils;

public class CollisionEvent implements Time, Comparable<CollisionEvent> {
    private double time, diameter, currentTime, collisionsA, collisionsB;
    private Circle a, b;
    private int wall;

    public CollisionEvent(double collisionTime, double currentTime, Circle a, Circle b) {
        this.time = collisionTime;
        this.a = a;
        this.b = b;
        this.currentTime = currentTime;
        this.collisionsA = a.getCollisionCount();
        if(b!=null) this.collisionsB = b.getCollisionCount();
        updateCollisionTime();
    }

    public double getTime() {
        return time + 0.016;
    }
    public double getTimePeriod(){
        return getTime() + currentTime;
    }

    public void setTime(double t) {
        time -= t;
    }

    public void updateCollisionTime() {
        double Ycollision = Double.POSITIVE_INFINITY;
        double Xcollision = Double.POSITIVE_INFINITY;
        double ObjectCollision = Double.POSITIVE_INFINITY;
        if(a == null) return;
        if(b == null) {
            if (a.getVector().getY() > 0) {
                Ycollision = (1 - a.getRadius() - a.getY()) / a.getVector().getY();
            } else if (a.getVector().getY() < 0) {
                Ycollision = (a.getRadius() - a.getY()) / a.getVector().getY();
            }
            if (a.getVector().getX() > 0) {
                Xcollision = (1 - a.getRadius() - a.getX()) / a.getVector().getX();
            } else if (a.getVector().getX() < 0) {
                Xcollision = (a.getRadius() - a.getX()) / a.getVector().getX();
            }
            if (Ycollision > Xcollision) {
                wall = 1;
            } else {
                wall = -1;
            }
        }
        else {
            ObjectCollision = ObjectCollisionTime();
            wall = 0;
        }
        time = Math.min(Xcollision, Math.min(Ycollision, ObjectCollision));
    }
    public boolean valid(){
        if(b!= null) return (a.getCollisionCount() == collisionsA && b.getCollisionCount() == collisionsB);
        return (a.getCollisionCount() == collisionsA);
    }

    public Circle getA() {
        return a;
    }
    public Circle getB() {
        return b;
    }

    public int getWall() {
        return wall;
    }
    public double getDiameter(){return diameter;}

    private double ObjectCollisionTime() {

        double radius = a.getRadius() + b.getRadius();
        double vx1 = a.getVector().getX();
        double vy1 = a.getVector().getY();
        double vx2 = b.getVector().getX();
        double vy2 = b.getVector().getY();

        double rx1 = a.getX();
        double ry1 = a.getY();
        double ry2 = b.getY();
        double rx2 = b.getX();

        double deltaRx = rx2 - rx1;
        double deltaRy = ry2 - ry1;

        double deltaVx = vx2 - vx1;
        double deltaVy = vy2 - vy1;

        double rv = (deltaVx * deltaRx + deltaVy * deltaRy);

        diameter = Math.pow(rv, 2) - (deltaVx * deltaVx + deltaVy * deltaVy) * (deltaRx * deltaRx + deltaRy * deltaRy - Math.pow(radius, 2));

        if (rv <= 0 && diameter > 0) {
            return -((rv + Math.sqrt(diameter)) / (deltaVx * deltaVx + deltaVy * deltaVy));
        }
        return Double.POSITIVE_INFINITY;
    }
    @Override
    public int compareTo(CollisionEvent other) {
        return Double.compare(this.getTimePeriod(), other.getTimePeriod());
    }


}
