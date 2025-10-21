import bagel.Image;
import bagel.util.Point;

import java.awt.font.GlyphMetrics;
import java.util.ArrayList;

public class Guardian extends GameObject{
    private final Image image = new Image ("res/guardian.PNG");
    private final int x = 800;
    private final int y = 600;
    private final Point guardianCoordinate = new Point(x, y);

    /**
     * constructor for Guardian
     */
    public Guardian() {
        super.x = x;
        super.y = y;
        super.image = image;
        super.active = true;
    }

    /**
     * fires projectile to nearest enemy
     * @param gameObjects
     * @return projectile
     */
    public Projectile fireProjectile(ArrayList<GameObject> gameObjects) {
        // Check if there are no enemies to target
        ArrayList<Enemy> enemies = getEnemies(gameObjects);
        if (!enemies.isEmpty()) {// Find the nearest enemy to the guardian
            Enemy nearestEnemy = findNearestEnemy(enemies);
            // Create a new projectile and add it to the list if a target is found
            if (nearestEnemy != null) {
                Projectile projectile = createProjectile(nearestEnemy);
                return projectile;
            }
        }
        return null;
    }

    /**
     * finds nearest enemy by calculating distance
     * @param enemies
     * @return nearestEnemy
     */
    private Enemy findNearestEnemy(ArrayList<Enemy> enemies) {
        Enemy nearestEnemy = null;
        double nearestDistance = Double.MAX_VALUE;
        for (Enemy enemy : enemies) {
            if (enemy.isActive()) {
                double distance = enemy.getCoordinate().distanceTo(guardianCoordinate);
                if (distance < nearestDistance) {
                    nearestDistance = distance;
                    nearestEnemy = enemy;
                }
            }
        }
        return nearestEnemy;
    }

    /**
     * create new projectile
     * @param targetEnemy
     * @return
     */
    private Projectile createProjectile(Enemy targetEnemy) {
        Projectile projectile = new Projectile();
        projectile.setTargetEnemy(targetEnemy);
        return projectile;
    }

    /**
     * get ArrayList for enemies from gameObjects
     * @param gameObjects
     * @return
     */
    private ArrayList<Enemy> getEnemies(ArrayList<GameObject> gameObjects) {
        ArrayList<Enemy> enemies = new ArrayList<>();
        for (GameObject gameObject : gameObjects) {
            if (gameObject instanceof Enemy) {
                enemies.add((Enemy) gameObject);
            }
        }
        return enemies;

    }

}
