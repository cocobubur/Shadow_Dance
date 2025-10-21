import bagel.*;

/**
 * Class for normal notes
 */
public class Note extends AbstractNote{
    /**
     * constructor for note
     * @param dir
     * @param appearanceFrame
     */
    public Note(String dir, int appearanceFrame) {
        super("res/note" + dir + ".png", appearanceFrame);
        y = 100;
    }
    @Override
    public int checkScore(Input input, Accuracy accuracy, int targetHeight, Keys relevantKey) {
        if (isActive()) {
            // evaluate accuracy of the key press
            int score = accuracy.evaluateScore(y, targetHeight, input.wasPressed(relevantKey));

            if (score != Accuracy.NOT_SCORED) {
                deactivate();
                return score;
            }

        }

        return 0;
    }

    /**
     * getter for x coordinate of note
     * @return
     */
    public double getX() { // get x coordinate of note
        for (Lane lane : Level.getLanes()) {
            if (lane.getNotes().contains(this)) {
                return lane.getLocation();
            }
        }
        return 0;
    }

    /**
     * getter for y coordinate of note
     * @return
     */
    public double getY() {
        return y;
    }
}
