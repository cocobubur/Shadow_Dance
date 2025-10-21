import bagel.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public abstract class Level {
    protected final static String FONT_FILE = "res/FSO8BITR.TTF";
    protected static String CSV_FILE = null;
    protected static final ArrayList<Lane> lanes = new ArrayList<>();
    protected boolean finished = false;
    protected boolean paused = false;
    protected static boolean doubledScore = false;
    protected static int doubledDuration;
    protected int score = 0;
    protected static int currFrame = 0;
    protected int CLEAR_SCORE = 0;
    protected final Font SCORE_FONT = new Font(FONT_FILE, 30);
    protected final Accuracy accuracy = new Accuracy();
    protected final static int SCORE_LOCATION = 35;

    /**
     * constructor for level
     */
    public Level() {
        currFrame = 0;
    }

    protected void readCsv() {
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String textRead;
            while ((textRead = br.readLine()) != null) {
                String[] splitText = textRead.split(",");

                if (splitText[0].equals("Lane")) {
                    // reading lanes
                    String laneType = splitText[1];
                    int pos = Integer.parseInt(splitText[2]);
                    Lane newLane = new Lane(laneType, pos);
                    lanes.add(newLane);
                } else {
                    // reading notes
                    String dir = splitText[0];
                    Lane lane = null;
                    for (Lane newLane : lanes) {
                        if (newLane.getType().equals(dir)) {
                            lane = newLane;
                        }
                    }

                    if (lane != null) {
                        switch (splitText[1]) {
                            case "Normal":
                                AbstractNote note = new Note(dir, Integer.parseInt(splitText[2]));
                                lane.addNote(note);
                                break;
                            case "Hold":
                                AbstractNote holdNote = new HoldNote(dir, Integer.parseInt(splitText[2]));
                                lane.addNote(holdNote);
                                break;
                            case "DoubleScore":
                                AbstractNote doubleScoreNote = new DoubleScoreNote(Integer.parseInt(splitText[2]));
                                lane.addNote(doubleScoreNote);
                                break;
                            case "SpeedUp":
                                AbstractNote speedUpNote = new SpeedUpNote(splitText[1],Integer.parseInt(splitText[2]));
                                lane.addNote(speedUpNote);
                                break;
                            case "SlowDown":
                                AbstractNote slowDownNote = new SlowDownNote(splitText[1],Integer.parseInt(splitText[2]));
                                lane.addNote(slowDownNote);
                                break;
                            case "Bomb":
                                AbstractNote bombNote = new BombNote(splitText[1],Integer.parseInt(splitText[2]));
                                lane.addNote(bombNote);
                                break;

                        }
                    }


                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(-1);
        }

    }

    /**
     * getter for current frame
     * @return
     */
    public static int getCurrFrame() {
        return currFrame;
    }

    protected boolean checkFinished() {
        for (Lane lane : lanes) {
            if (!lane.isFinished()) {
                return false;
            }
        }
        return true;
    }

    /**
     * checks if doubled score effect is active
     * @return
     */

    public boolean isDoubledScore() {
        return doubledScore;
    }

    /**
     * setter for double score effect
     * @param isEnabled
     */
    public static void setDoubledScore(boolean isEnabled) {
        doubledScore = isEnabled;
        setDoubledDuration(480);
    }

    /**
     * setter for double score duration
     * @param duration
     */
    public static void setDoubledDuration(int duration) {
        doubledDuration = duration;
    }

    /**
     * getter for lanes
     * @return lanes
     */
    public static ArrayList<Lane> getLanes() {
        return lanes;
    }

    /**
     * Performs a state update.
     * Allows the game to exit when the escape key is pressed.
     */
    protected void update(Input input) {
            // gameplay

            SCORE_FONT.drawString("Score " + score, SCORE_LOCATION, SCORE_LOCATION);

            if (paused) {
                if (input.wasPressed(Keys.TAB)) {
                    paused = false;
                }

                for (Lane lane : lanes) {
                    lane.draw();
                }

            } else {
                currFrame++;
                for (Lane lane : lanes) {
                    if (isDoubledScore() && (doubledDuration > 0)) {//doubledScore active
                        score += lane.update(input, accuracy) * 2;
                    } else {
                        score += lane.update(input, accuracy);
                    }
                }
                doubledDuration--;

                accuracy.update();
                finished = checkFinished();

                if (input.wasPressed(Keys.TAB)) {
                    paused = true;
                }
            }
        }


    /**
     * clears all lanes of previous notes and lanes
     */
    public void clearLane() {
        for (Lane lane : lanes) {
            // clear notes
            ArrayList<AbstractNote> notes = lane.getNotes();
            notes.clear();
        }
        // clear lanes
        lanes.clear();
    }

    /**
     * Current score getter
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Clear score getter, different for every level
     * @return clear score
     */
    public int getClearScore() {
        return CLEAR_SCORE;
    }

    /**
     * Current state of the game, is finished or not
     * @return TRUE or FALSE
     */
    public boolean isFinished() {
        return finished;
    }

    /**
     * CSV file setter
     * @param csv_file
     */
    protected void setCSVFile(String csv_file) {
        CSV_FILE = csv_file;
    }

    /**
     * Clear score setter, different for each level
     * @param clear_score
     */
    protected void setClearScore(int clear_score) {
        CLEAR_SCORE = clear_score;
    }

}


