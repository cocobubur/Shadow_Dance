import bagel.*;
/**
 *
 * @author David Oloan Sitorus
 */
public class ShadowDance extends AbstractGame {
    private final static int WINDOW_WIDTH = 1024;
    private final static int WINDOW_HEIGHT = 768;
    private final static String GAME_TITLE = "SHADOW DANCE";
    private final Image BACKGROUND_IMAGE = new Image("res/background.png");
    private final static String FONT_FILE = "res/FSO8BITR.TTF";
    private final static int TITLE_X = 220;
    private final static int TITLE_Y = 250;
    private final static int INS_X_OFFSET = 100;
    private final static int INS_Y_OFFSET = 190;
    private final Font TITLE_FONT = new Font(FONT_FILE, 64);
    private final Font INSTRUCTION_FONT = new Font(FONT_FILE, 24);
    private static final String INSTRUCTIONS = "SELECT LEVELS WITH\nNUMBER KEYS\n1 2 3";
    private static final String CLEAR_MESSAGE = "CLEAR!";
    private static final String TRY_AGAIN_MESSAGE = "TRY AGAIN";
    private static final String END_INSTRUCTION = "PRESS SPACE TO RETURN TO LEVEL SELECTION";
    private boolean started = false;
    private boolean finished = false;
    private Level currentLevel = null;


    /**
     * initialize window's width, height and game title
     */
    public ShadowDance() {
        super(WINDOW_WIDTH, WINDOW_HEIGHT, GAME_TITLE);
    }


    /**
     * The entry point for the program.
     */
    public static void main(String[] args) {
        ShadowDance game = new ShadowDance();
        game.run();
    }


    /**
     * Update the state of the game
     * @param input
     */
    @Override
    protected void update(Input input) {
        if (input.wasPressed(Keys.ESCAPE)) {
            Window.close();
        }

        BACKGROUND_IMAGE.draw(Window.getWidth() / 2.0, Window.getHeight() / 2.0);

            if (!started) {
                // starting screen
                TITLE_FONT.drawString(GAME_TITLE, TITLE_X, TITLE_Y);
                INSTRUCTION_FONT.drawString(INSTRUCTIONS,
                        TITLE_X + INS_X_OFFSET, TITLE_Y + INS_Y_OFFSET);

                if (input.wasPressed(Keys.NUM_1)) {
                    currentLevel = new Level1();
                    started = true;
                } else if (input.wasPressed(Keys.NUM_2)) {
                    currentLevel = new Level2();
                    started = true;
                } else if (input.wasPressed(Keys.NUM_3)) {
                    currentLevel = new Level3();
                    started = true;
                }
            } else if (finished) {
                int clear_score = currentLevel.getClearScore();
                int finaL_score = currentLevel.getScore();
                // end screen
                if (finaL_score >= clear_score) {
                    TITLE_FONT.drawString(CLEAR_MESSAGE,
                            WINDOW_WIDTH / 2 - TITLE_FONT.getWidth(CLEAR_MESSAGE) / 2,
                            WINDOW_HEIGHT / 2);
                    INSTRUCTION_FONT.drawString(END_INSTRUCTION,
                            WINDOW_WIDTH/2 - INSTRUCTION_FONT.getWidth(END_INSTRUCTION)/2,
                            500);
                    // return to level selection
                    if (input.wasPressed(Keys.SPACE)) {
                        started = false;
                        finished = false;
                        currentLevel = null;
                    }
                } else {
                    TITLE_FONT.drawString(TRY_AGAIN_MESSAGE,
                            WINDOW_WIDTH / 2 - TITLE_FONT.getWidth(TRY_AGAIN_MESSAGE) / 2,
                            WINDOW_HEIGHT / 2);
                    INSTRUCTION_FONT.drawString(END_INSTRUCTION,
                            WINDOW_WIDTH/2 - INSTRUCTION_FONT.getWidth(END_INSTRUCTION)/2,
                            500);
                    // return to level selection
                    if (finished && input.wasPressed(Keys.SPACE)) {
                        started = false;
                        finished = false;
                        currentLevel = null;
                    }
                }
            } else {
                currentLevel.update(input);
                if (currentLevel.isFinished()) {
                    finished = true;
                    currentLevel.clearLane();
                }
            }

        }
    }







