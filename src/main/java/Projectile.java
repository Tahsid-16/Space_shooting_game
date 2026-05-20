import java.awt.*;

public class Projectile extends GameObject {
    private int bs; // how fast bullet moves

    public Projectile(int x, int y, int bs) {
        super(x, y, 5, 10, Math.abs(bs));
        this.bs = bs;
        loadImage("/bullet2.png",20,30); //Projectile bullet image
    }

    @Override
    public void update() {
        y =y+bs; //increase bullet position upward
    }

    @Override
    public void draw(Graphics2D g2d) {
        if (image != null) {
            g2d.drawImage(image, x, y, null);}
//        } else {
//            g2d.setColor(Color.RED);
//            g2d.fillRect(x, y, width, height);
//        }
    }
}