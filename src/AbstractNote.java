import bagel.*;

/**
 * Class for abstract normal notes
 */
public abstract class AbstractNote {
    protected final Image image;
    protected final int appearanceFrame;
    protected int speed = 2;

    protected int y;
    protected boolean active = false;
    protected boolean completed = false;

    /**
     * constructor for abstract note
     * @param imagePath
     * @param appearanceFrame
     */
    public AbstractNote(String imagePath, int appearanceFrame) {
        image = new Image(imagePath);
        this.appearanceFrame = appearanceFrame;
    }

    /**
     * checks if note is still active
     * @return
     */
    public boolean isActive() {
        return active;
    }

    /**
     * checks if note is completed
     * @return
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * deactivates note by setting active to false and completed to true
     */
    public void deactivate() {
        active = false;
        completed = true;
    }

    /**
     * updates note by adding speed and setting active to true while still in the screen
     */
    public void update() {
        if (active) {
            y += speed;
        }

        if (Level.getCurrFrame() >= appearanceFrame && !completed) {
            active = true;
        }
    }

    /**
     * draws the note in its coordinate
     * @param x
     */
    public void draw(int x) {
        if (active) {
            image.draw(x, y);
        }
    }

    /**
     * Checks score of note, deactivates it
     * activates special effect if a special note including double score, bomb, speed up, slow down effects
     * @param input
     * @param accuracy
     * @param targetHeight
     * @param relevantKey
     * @return
     */
    public abstract int checkScore(Input input, Accuracy accuracy, int targetHeight, Keys relevantKey);
}