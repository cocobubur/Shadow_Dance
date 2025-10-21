/**
 * Class for special note
 */
public abstract class SpecialNote extends AbstractNote{

    protected String message = null;

    /**
     * constructor for special note
     * @param dir
     * @param appearanceFrame
     */
    public SpecialNote(String dir, int appearanceFrame) {
        super("res/note" + dir + ".png", appearanceFrame);
        y = 100;
    }


}
