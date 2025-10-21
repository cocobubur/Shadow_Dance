import bagel.Input;
import bagel.Keys;

public class SpeedUpNote extends SpecialNote{
    /**
     * constructor for speed up note
     * @param dir
     * @param appearanceFrame
     */
    public SpeedUpNote(String dir, int appearanceFrame) {
        super(dir, appearanceFrame);
        message = "Speed Up";
    }

    /**
     * activates speed up effect on all notes
     * @param lane
     */
    public void speedUp(Lane lane) {
        for (AbstractNote note : lane.getNotes()) {
            note.speed += 1;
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
                        speedUp(lane);
                    }
                    return score + 5;
                } else if (score != Accuracy.NOT_SCORED) {
                    deactivate();
                }


            }

        return 0;
    }
}
