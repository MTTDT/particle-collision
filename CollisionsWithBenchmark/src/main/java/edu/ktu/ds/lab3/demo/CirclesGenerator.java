package edu.ktu.ds.lab3.demo;

import edu.ktu.ds.lab3.utils.Circle;
import edu.ktu.ds.lab3.utils.Vector;

import java.util.Random;

public class CirclesGenerator {

    private final Random random = new Random();

    /**
     * Generates an array of Circle objects with random properties.
     *
     * @param count     the number of circles to generate
     * @param maxRadius the maximum radius of the circles
     * @return an array of generated circles
     */
    public Circle[] generateShuffle(int count, double maxRadius) {
        Circle[] circles = new Circle[count];
        for (int i = 0; i < count; i++) {
            double radius = random.nextDouble() * maxRadius;
            double x = random.nextDouble(); // Assuming normalized [0, 1] space for positions
            double y = random.nextDouble();
            double mass = random.nextDouble() * 10 + 1; // Mass between 1 and 10
            Vector vector = new Vector((int) (random.nextDouble() * 2 - 1), (int) (random.nextDouble() * 2 - 1)); // Random direction
            circles[i] = new Circle(x, y, radius, mass, vector);
        }
        return circles;
    }
}
