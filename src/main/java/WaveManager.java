import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Random;

public class WaveManager {
    private final ArrayList<Enemy> enemies = new ArrayList<>();
    private final Random random = new Random();
     // Create a new Enemy object
    private void spawnEnemy() {
        int x = random.nextInt(800 - 40); // random x position (screen width - enemy width)
        int y = -50; // spawn above the screen
        int width = 40;
        int height = 40;
        int speed = 2; // vertical speed
        int health = 1; // enemy health

        Enemy enemy = new Enemy(x, y, width, height, speed, health);
        enemies.add(enemy);
    }


    // Update all enemies and spawn new ones occasionally
    public void update() {
        for (Enemy enemy : enemies) {
            enemy.update(); // moves enemy down automatically
        }

        if (random.nextInt(90) == 0) {
            spawnEnemy();
        }
    }

    // Draw all enemies on screen
    public void draw(Graphics2D g2d) {
        for (Enemy enemy : enemies) {
            enemy.draw(g2d); // uses the image if loaded
        }
    }

    // Remove enemies that go offscreen and return how many were removed
    public int removeOffscreenEnemies() {
    int count = 0;
    ArrayList<Enemy> toRemove = new ArrayList<>();

    // First, collect enemies that are offscreen
    for (Enemy enemy : enemies) {
        if (enemy.getY() > 600) {
            toRemove.add(enemy);
        }
    }

    // Remove them from the main list
    for (Enemy enemy : toRemove) {
        enemies.remove(enemy);
        count++;
    }

    return count;
}


    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }
}
