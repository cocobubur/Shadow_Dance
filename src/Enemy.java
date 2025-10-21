import bagel.Image;
import bagel.util.Point;

import java.util.Random;
public class Enemy extends GameObject{
    private final Image image = new Image("res/enemy.PNG");;
    private final int speed = 1;
    private int direction; // -1 for left, 1 for right
    private final int leftBound = 100;
    private final int rightBound = 900;

    /**
     * constructor for enemy
     */
    public Enemy() {
        super();
        super.image = image;
        super.active = true;

        Random random = new Random();

        super.x = random.nextInt(801) + 100; // get a random number between 100 and 900;
        super.y = random.nextInt(401) + 100; // get a random number between 100 and 500;

        direction = random.nextBoolean() ? -1 : 1; // Randomly choose left or right direction
    }

    /**
     * checks if a note and enemy collide by checking distance
     * @param note
     */
    public void Collide(Note note) {
        coordinate = getCoordinate();
        Point noteCoordinate = new Point(note.getX(), note.getY());
        if (noteCoordinate.distanceTo(coordinate) <= 104){
            note.deactivate();
        }
    }


    @Override
    /**
     * updates enemy to move left or right and checks collisions with notes
     */
    public void update() {
        draw();
        super.x += speed * direction; // move left or right depending on direction
        if (super.x <= leftBound || super.x >= rightBound) { // reverse direction if reaches a boundary
            direction *= -1;
        }

        for (Lane lane : Level.getLanes()) {
            for (AbstractNote note : lane.getNotes()) {
                if (note instanceof Note && note.isActive() && isActive()) { // only check normal notes
                    Collide((Note) note);
                }
            }
        }
    }

}

