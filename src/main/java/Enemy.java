
import java.awt.Color;
import java.awt.Graphics2D;

public class Enemy extends GameObject {
    private int health;

    public Enemy(int x, int y, int width, int height, int speed, int health) {
        super(x, y, width, height, speed);
        this.health = health;
        loadImage("/enemy2.png",50,40); // Uses GameObjects method to load enemy image
    }

    public int getHealth() { return health; }
    public void damage(int amount) { health -= amount; }
    public boolean isDead() { return health <= 0; }

    @Override
    public void update() {
        y += speed;
    }

    @Override
    public void draw(Graphics2D g2d) {
        if (image != null) {//uses gameobjects image 
            g2d.drawImage(image, x, y, null);
        } else {
            g2d.setColor(Color.RED);
            g2d.fillRect(x, y, width, height);
        }
    }
}
