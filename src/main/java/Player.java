
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class Player extends GameObject {

    private boolean[] keysPressed = new boolean[256];
    private ArrayList<Projectile> projectiles = new ArrayList<>();
    private int shootCooldown = 0; // delay between shots

    public Player(int x, int y) {
        // Width/height will update after image is loaded
        super(x, y, 60, 40, 8);
        loadImage("/ufo.png", 60, 40); //Player ship image
    }

    private void shoot() {
        int bulletWidth = 8;
        projectiles.add(new Projectile(x + width / 2 - bulletWidth / 2, y - 10, -8));
    }

    @Override
    public void update() {
        if (keysPressed[KeyEvent.VK_A] || keysPressed[KeyEvent.VK_LEFT]) {
            x = Math.max(0, x - speed);
        }
        if (keysPressed[KeyEvent.VK_D] || keysPressed[KeyEvent.VK_RIGHT]) {
            x = Math.min(800 - width, x + speed);
        }
        if (keysPressed[KeyEvent.VK_W] || keysPressed[KeyEvent.VK_UP]) {
            y = Math.max(0, y - speed);
        }
        if (keysPressed[KeyEvent.VK_S] || keysPressed[KeyEvent.VK_DOWN]) {
            y = Math.min(600 - height, y + speed);
        }

        // Shooting
        if (keysPressed[KeyEvent.VK_SPACE] && shootCooldown == 0) {
            shoot();
            shootCooldown = 15; // frames between shots
        }
        if (shootCooldown > 0) {
            shootCooldown--;
        }

        // Update projectiles
        for (Projectile p : projectiles) {
            p.update();
        }

        for (int i = 0; i < projectiles.size(); i++) {
            Projectile p = projectiles.get(i);
            if (p.getY() < -p.getHeight()) {
                projectiles.remove(i);
                i--;
            }
        }

    }

    @Override
    public void draw(Graphics2D g2d) {
        if (image != null) {
            g2d.drawImage(image, x, y, null);
        } else {
            g2d.setColor(Color.GREEN);
            g2d.fillRect(x, y, width, height);
        }

        for (Projectile p : projectiles) {
            p.draw(g2d);
        }

    }

    public void keyPressed(KeyEvent e) {
        keysPressed[e.getKeyCode()] = true;
    }

    public void keyReleased(KeyEvent e) {
        keysPressed[e.getKeyCode()] = false;
    }

    public ArrayList<Projectile> getProjectiles() {
        return projectiles;
    }

}
