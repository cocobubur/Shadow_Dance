import bagel.Input;
import bagel.Keys;

/**
 * class for bomb note
 */

public class BombNote extends SpecialNote{

    /**
     * constructor for bomb note
     * @param dir
     * @param appearanceFrame
     */
    public BombNote(String dir, int appearanceFrame) {
        super(dir, appearanceFrame);
        message = "Lane Clear";
    }

    /**
     * activate bomb lane by deactivating all currently active notes in the same lane
     * @param lane
     */
    public void activateBomb(Lane lane) {
        for (AbstractNote note : lane.getNotes()) {
            if (note.isActive()) {
                note.deactivate();
            }
        }
    }

    /**
     * check score and if a lane contains this bomb also deactivates all active notes in that lane
     * @param input
     * @param accuracy
     * @param targetHeight
     * @param relevantKey
     * @return
     */

    @Override
    public int checkScore(Input input, Accuracy accuracy, int targetHeight, Keys relevantKey) {


            if (isActive()) {
                // evaluate accuracy of the key press
                int score = accuracy.evaluateSpecialNoteScore(y, targetHeight, input.wasPressed(relevantKey));

                if (score == Accuracy.GOOD_SCORE) {
                    deactivate();
                    accuracy.setAccuracy(message);
                    for (Lane lane : Level.lanes) {
                        if (lane.getNotes().contains(this)) {
                            activateBomb(lane);
                        }
                    }
                }  else if (score != Accuracy.NOT_SCORED) {
                    deactivate();
                }

            }

        return 0;
    }
}
