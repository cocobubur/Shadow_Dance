import bagel.Input;
import bagel.Keys;

import java.util.ArrayList;
public class Level3 extends Level {
    private static ArrayList<Enemy> enemies;
    private final Guardian guardian;
    private static ArrayList<GameObject> gameObjects;
    private int enemyCreateDuration = 600;

    public Level3() {
        super();
        super.setCSVFile("res/level3.csv");
        super.setClearScore(350);
        gameObjects = new ArrayList<>();
        guardian = new Guardian();
        gameObjects.add(guardian);
        readCsv();
    }

    @Override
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
            for (GameObject gameObject : gameObjects) {
                gameObject.draw();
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

            //spawn new enemy if duration decreases to 0
            if (enemyCreateDuration == 0) {
                Enemy enemy = new Enemy();
                gameObjects.add(enemy);
                enemyCreateDuration = 600;
            }
            enemyCreateDuration--;

            for (GameObject gameObject : gameObjects) {
                gameObject.update();
            }

            // shoot projectile
            if (input.wasPressed(Keys.LEFT_SHIFT)) {
                Projectile projectile = guardian.fireProjectile(gameObjects);
                if (projectile != null) {
                    gameObjects.add(projectile);
                }
            }

            accuracy.update();
            finished = checkFinished();

            if (input.wasPressed(Keys.TAB)) {
                paused = true;
            }
        }
    }
}
