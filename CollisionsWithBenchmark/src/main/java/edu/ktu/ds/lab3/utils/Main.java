package edu.ktu.ds.lab3.utils;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Panel panel = new Panel(16);
        panel.add(new Circle(0.2, 0.3, 0.05, 10, new Vector(0.1, 0)));
        panel.add(new Circle(0.4, 0.3, 0.01, 5, new Vector(-0.9, 0.9)));
        panel.add(new Circle(0.2, 0.6, 0.1, 3, new Vector(-0.3, 0.1)));
        panel.add(new Circle(0.2, 0.8, 0.1, 3, new Vector(-0.3, 0.1)));
        panel.add(new Circle(0.6, 0.8, 0.1, 3, new Vector(-0.3, 0.1)));
        panel.add(new Circle(0.8, 0.9, 0.1, 3, new Vector(-0.3, 0.1)));
//        for(double i = 0.1; i < 1; i += 0.2){
//            for(double j = 0.1; j < 0.9; j += 0.2)
//            panel.add(new Circle(i, j, 0.025, 0.5, new Vector(i/5, j/5)));
//        }
//        panel.assignCollisionEvents();
//        panel.add(new Circle(0.4, 0.7, 0.05, 1, new Vector(0.1, 0.3)));
    }
}
