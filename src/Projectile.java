import bagel.DrawOptions;
import bagel.Image;
import bagel.util.Point;
import bagel.util.Vector2;

/**
 * Class for Projectile
 */
public class Projectile extends GameObject{
    private final static int WINDOW_WIDTH = 1024;
    private final static int WINDOW_HEIGHT = 768;
    int speed = 6;
    private final Image image = new Image ("res/arrow.PNG");
    private DrawOptions drawOptions = null;
    private Enemy targetEnemy = null;
    private Vector2 velocity;


    public Projectile() {
        super();
        super.image = image;
        super.x = 800;
        super.y = 600;
        super.active = true;
    }
    /**
     * gets angle of enemy to projectile and sets a velocity
     * @param enemy
     */
    public void getAngle(GameObject enemy) {
        double xDifference = enemy.getX() - x;
        double yDifference = enemy.getY() - y;
        double angle = Math.atan2(yDifference, xDifference);
        drawOptions = new DrawOptions();
        drawOptions.setRotation(angle);
        velocity = new Vector2(speed * Math.cos(angle), speed * Math.sin(angle));
    }


    /**
     * detect if projectile hit enemy
     * @param projectile
     * @param enemy
     */
    public void Collide(Projectile projectile, Enemy enemy) {
        Point projectileCoordinate = new Point(projectile.getX(),projectile.getY());
        Point enemyCoordinate = new Point(enemy.getX(), enemy.getY());
        double distance = projectileCoordinate.distanceTo(enemyCoordinate); // Calculate the distance

        if (distance <= 62) { // deactivate both enemy and projectile
            enemy.deactivate();
            projectile.deactivate();
        }
    }


    @Override
    /**
     * updates projectile by drawing and changing position, also deactivates it if out of bounds or hits enemy
     */
    public void update() {
        draw();
        if (active) {
            super.x += velocity.x;
            super.y += velocity.y;
        }
        // if out of bounds stops showing
        if (super.x < 0 || super.x > WINDOW_WIDTH || super.y > WINDOW_HEIGHT || super.y < 0) {
            deactivate();
        } else if (targetEnemy != null && active) {
            Collide(this, targetEnemy);
        }

    }

    @Override
    /**
     * draws projectile
     */

    public void draw() {
        if (active) {
            image.draw(x, y, drawOptions);
        }
    }

    /**
     * finds enemy to target and sets the angle to it
     * @param enemy
     */
    public void setTargetEnemy(Enemy enemy) {
        this.targetEnemy = enemy;
        getAngle(enemy);
    }

}
