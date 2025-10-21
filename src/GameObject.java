import bagel.Image;
import bagel.util.Point;

public abstract class GameObject {
    protected Image image;
    protected int x;

    protected int y;
    protected Point coordinate;
    protected boolean active;
    protected boolean completed;

    public GameObject() {

    }

    /**
     * get x coordinate of game object
     * @return x
     */
    public int getX() {
        return x;
    }
    /**
     * get y coordinate of game object
     * @return y
     */
    public int getY() {
        return y;
    }

    /**
     * deactivates game Object
     */
    public void deactivate() {
        active = false;
        completed = true;
    }

    /**
     * checks if game Object still active
     * @return
     */

    public boolean isActive() {
        return active;
    }

    /**
     * get coordinate of game object
     *
     * @return coordinate
     */

    public Point getCoordinate() {
        coordinate = new Point(x, y);
        return coordinate;
    }

    /**
     * updates game object
     */
    public void update() {
        if (isActive()) {
            draw();
        }
    }

    /**
     * draws game object
     */
    public void draw() {
        if (active) {
            image.draw(x, y);
        }
    }

}
