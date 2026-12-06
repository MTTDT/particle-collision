import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.*;
import java.util.Timer;
public class Panel extends JPanel {
    private ArrayList<Circle> allCircles;
//    private MyPriorityQueueWithHeap<CollisionEvent> collisions;
    private MyPriorityQueue<CollisionEvent> collisions;
    private int frameTime;
    JFrame frame;
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int panelSize = (int) screenSize.getHeight() - 100;
    int test;
    double currentTime = 0;



    public Panel(int frameTime) {
        test = 0;
        frame = new JFrame("Partical collision");
        frame.add(this);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        allCircles = new ArrayList<>();
        collisions = new MyPriorityQueue<>();
//        collisions = new PriorityQueue<>();
        this.frameTime = frameTime;
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                updatePosition();
                repaint();
                currentTime += (double) frameTime / 1000;
            }
        }, 0, frameTime);
    }

    public void add(Circle c) {
        for (int i = 0; i < allCircles.size(); i++) {
            collisions.offer(new CollisionEvent(0, currentTime, c, allCircles.get(i)));
        }
        allCircles.add(c);
        collisions.offer(new CollisionEvent(Double.POSITIVE_INFINITY, currentTime, c, null));

    }
    private void calculateNewCollisions(Circle c1, Circle c2){
        c1.updateCollisionCount();
        if(c2 != null) {
            c2.updateCollisionCount();
            for(int i = 0; i < allCircles.size(); i++) {
                if (allCircles.get(i) != c2 && allCircles.get(i) != c1) {
                    collisions.offer(new CollisionEvent(0, currentTime, c1, allCircles.get(i)));
                    collisions.offer(new CollisionEvent(0, currentTime, c2, allCircles.get(i)));
                }
            }
            collisions.offer(new CollisionEvent(0, currentTime, c1, c2));
            collisions.offer(new CollisionEvent(0, currentTime, c1, null));
            collisions.offer(new CollisionEvent(0, currentTime, c2, null));
        }else{
            for (int i = 0; i < allCircles.size(); i++) {
                if (allCircles.get(i) != c1) {
                    collisions.offer(new CollisionEvent(0, currentTime, c1, allCircles.get(i)));
                }
            }
            collisions.offer(new CollisionEvent(0, currentTime, c1, null));
        }

    }
    private void updatePosition() {
        boolean fewCollisionsAtTheSameTime = true;
        while (fewCollisionsAtTheSameTime) {
            CollisionEvent nextCollision = collisions.peek();
            if (nextCollision != null) {
                if (nextCollision.getTime() + nextCollision.getTimePeriod() < currentTime) {
                    collisions.poll();
                } else if (nextCollision.getTimePeriod() <= currentTime + (double) frameTime / 1000 && nextCollision.getTimePeriod() >= currentTime) {
                    if (nextCollision.valid()) {
                        if (nextCollision.getWall() == 1) {
                            nextCollision.getA().getVector().setX(nextCollision.getA().getVector().getX() * -1);
                        } else if (nextCollision.getWall() == -1) {
                            nextCollision.getA().getVector().setY(nextCollision.getA().getVector().getY() * -1);
                        } else {
                            vectorsAfterCollision(nextCollision);
                        }
                        collisions.poll();
                        if(nextCollision.getB() != null) {
                            calculateNewCollisions(nextCollision.getA(), nextCollision.getB());
                            calculateNewCollisions(nextCollision.getB(), null);
                        }
                        calculateNewCollisions(nextCollision.getA(), null);
                        System.out.println(collisions.size());

                    } else collisions.poll();
                } else {
                    fewCollisionsAtTheSameTime = false;
                }
            } else {
                fewCollisionsAtTheSameTime = false;
            }
        }
        for (Circle c : allCircles) {
            c.setX(c.getX() + (c.getVector().getX() * frameTime / 1000));
            c.setY(c.getY() + (c.getVector().getY() * frameTime / 1000));
        }

    }
    public void vectorsAfterCollision(CollisionEvent cv) {

        Circle a = cv.getA();
        Circle b = cv.getB();

        double m1 = a.getMass();
        double m2 = b.getMass();
        double radius = a.getRadius() + b.getRadius();
        double vx1 = a.getVector().getX();
        double vy1 = a.getVector().getY();
        double vx2 = b.getVector().getX();
        double vy2 = b.getVector().getY();

        double rx1 = a.getX() - (0.004) * a.getVector().getX();
        double ry1 = a.getY() - (0.004) * a.getVector().getY();
        double rx2 = b.getX() - (0.004) * b.getVector().getX();
        double ry2 = b.getY() - (0.004) * b.getVector().getY();

        double deltaRx = rx2 - rx1;
        double deltaRy = ry2 - ry1;

        double deltaVx = vx2 - vx1;
        double deltaVy = vy2 - vy1;

        double rv = (deltaVx * deltaRx + deltaVy * deltaRy);

        double impulse = (2 * m1 * m2 * rv) / (radius * (m1 + m2));
        double impulseX = (impulse * deltaRx) / radius;
        double impulseY = (impulse * deltaRy) / radius;

        double newVX1 = vx1 + impulseX / m1;
        double newVY1 = vy1 + impulseY / m1;
        double newVX2 = vx2 - impulseX / m2;
        double newVY2 = vy2 - impulseY / m2;

        a.getVector().setX(newVX1);
        a.getVector().setY(newVY1);
        b.getVector().setX(newVX2);
        b.getVector().setY(newVY2);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        new ArrayList<>(allCircles).forEach(c -> {  // Create a copy to safely iterate
            g.setColor(Color.RED);
            int x = (int) ((c.getX() - c.getRadius()) * panelSize);
            int y = (int) ((c.getY() - c.getRadius()) * panelSize);
            int diameter = (int) (2 * c.getRadius() * panelSize);
            g.fillOval(x, y, diameter, diameter);
            g.setColor(Color.BLACK);
            g.drawString("( " + c.getVector().getX() + " ; " + c.getVector().getY() + " )", x, y);
            g.drawString("( " + c.getX() + " ; " + c.getY() + " )", x, y + 20);

        });
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(panelSize, panelSize);
    }

}

