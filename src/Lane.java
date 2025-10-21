import java.util.ArrayList;
import bagel.*;

public class Lane {
    private static final int HEIGHT = 384;
    private static final int TARGET_HEIGHT = 657;
    private final String type;
    private final Image image;
    private final ArrayList<AbstractNote> notes = new ArrayList<>();
    private Keys relevantKey;
    private final int location;
    private int currNote = 0;

    /**
     * constructor for lane
     * @param dir
     * @param location
     */
    public Lane(String dir, int location) {
        this.type = dir;
        this.location = location;
        image = new Image("res/lane" + dir + ".png");
        switch (dir) {
            case "Left":
                relevantKey = Keys.LEFT;
                break;
            case "Right":
                relevantKey = Keys.RIGHT;
                break;
            case "Up":
                relevantKey = Keys.UP;
                break;
            case "Down":
                relevantKey = Keys.DOWN;
                break;
            case "Special":
                relevantKey = Keys.SPACE;
                break;
        }
    }

    /**
     * gets type of lane
     * @return
     */
    public String getType() {
        return type;
    }

    /**
     * gets location of lane
     * @return loc
     */
    public int getLocation() {
        return location;
    }

    /**
     * updates state of lane by drawing all the notes and lanes and checking the scores
     * @param input
     * @param accuracy
     * @return score
     */

    public int update(Input input, Accuracy accuracy) {
        draw();

        for (AbstractNote note : notes) {
            note.update();
        }

        if (currNote < notes.size()) {
            AbstractNote note = notes.get(currNote);
            int score = note.checkScore(input, accuracy, TARGET_HEIGHT, relevantKey);
            if (note.isCompleted()) {
                currNote++;
                return score;
            }
        }

        return Accuracy.NOT_SCORED;
    }

    /**
     * add note to lane
     * @param n
     */
    public void addNote(AbstractNote n) {
        notes.add(n);
    }


    /**
     * Finished when all the notes have been pressed or missed
     */
    public boolean isFinished() {
        for (AbstractNote note : notes) {
            if (!note.isCompleted()) {
                return false;
            }
        }

        return true;
    }

    /**
     * Draw the lanes and notes of lane
     */
    public void draw() {
        image.draw(location, HEIGHT);

        for (AbstractNote note : notes) {
            note.draw(location);
        }

    }

    /**
     * getter for notes of lane
     * @return
     */
    public ArrayList<AbstractNote> getNotes() {
        return notes;
    }
}
