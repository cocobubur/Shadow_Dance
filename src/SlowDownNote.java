import bagel.Input;
import bagel.Keys;

/**
 * Class for Slow Down note
 */
public class SlowDownNote extends SpecialNote{

    /**
     * constructor for slow down note
     * @param dir
     * @param appearanceFrame
     */
    public SlowDownNote(String dir, int appearanceFrame) {
        super(dir, appearanceFrame);
        message = "Slow Down";
    }

    /**
     * activates slow down effect on all notes
     * @param lane
     */
    public void slowDown(Lane lane) {
        for (AbstractNote note : lane.getNotes()) {
            note.speed -= 1;
        }
    }

    @Override
    public int checkScore(Input input, Accuracy accuracy, int targetHeight, Keys relevantKey) {

            if (isActive()) {
                // evaluate accuracy of the key press
                int score = accuracy.evaluateSpecialNoteScore(y, targetHeight, input.wasPressed(relevantKey));

                if (score == Accuracy.GOOD_SCORE) {
                    deactivate();
                    accuracy.setAccuracy(message);
                    for (Lane lane: Level.getLanes()) {
                        slowDown(lane);
                    }
                    return score + 5;
                } else if (score != Accuracy.NOT_SCORED) {
                    deactivate();
                }

            }


        return 0;
    }
}
