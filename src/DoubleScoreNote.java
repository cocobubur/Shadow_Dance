import bagel.*;

public class DoubleScoreNote extends SpecialNote{

    /**
     * constructor for double note
     * @param appearanceFrame
     */
    public DoubleScoreNote(int appearanceFrame) {
        super("2x", appearanceFrame);
        message = "Double Score";
    }

    @Override
    public int checkScore(Input input, Accuracy accuracy, int targetHeight, Keys relevantKey) {

            if (isActive()) {
                // evaluate accuracy of the key press
                int score = accuracy.evaluateSpecialNoteScore(y, targetHeight, input.wasPressed(relevantKey));

                if (score == Accuracy.GOOD_SCORE) {
                    deactivate();
                    accuracy.setAccuracy(message);
                    Level.setDoubledScore(true);
                } else if (score != Accuracy.NOT_SCORED) {
                    deactivate();
                }

            }


        return 0;
    }

}
