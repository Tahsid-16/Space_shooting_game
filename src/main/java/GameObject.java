import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public abstract class GameObject {
    protected int x, y;
    protected int width, height;
    protected int speed;
    protected BufferedImage image;

    public GameObject(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
    }

  protected void loadImage(String path, int targetWidth, int targetHeight) {
//      try {
//            image = ImageIO.read(getClass().getResource(path));
//        } catch (Exception e) {
//            System.err.println("Failed to image: " + e.getMessage());
//        }dosnt work 
    try {
        BufferedImage original = ImageIO.read(getClass().getResource(path));

        if (original != null) {
            BufferedImage scaled = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = scaled.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2d.drawImage(original, 0, 0, targetWidth, targetHeight, null);
            g2d.dispose();

            image = scaled;
            width = targetWidth;
            height = targetHeight;
        } else {
            System.err.println("Image not found: " + path);
        }
    } catch (IOException e) {
        System.err.println("Failed to load imagw: " + e.getMessage());
    }
}

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);//collision
    }

    public abstract void update();//for behavior of objects
    public abstract void draw(Graphics2D g2d);// to draw object imagge taken from awt.*

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getSpeed() { return speed; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setSpeed(int speed) { this.speed = speed; }
}
