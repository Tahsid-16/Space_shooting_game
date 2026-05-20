import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Game extends JPanel implements ActionListener, KeyListener {
    private final Timer gameLoop;
    private boolean isRunning = true;
    private boolean isGameOver = false;
    private boolean isPaused = false; 

    private Player player;
    private WaveManager waveManager;
    private CollisionManager collisionManager;

    private int score = 0;
    private int lives = 5; // 5 lives total

    private BufferedImage backgroundImage;

    public Game() {
        // Load background image
        try {
            backgroundImage = ImageIO.read(getClass().getResource("/bgforspace.jpg"));
        } catch (IOException e) {
            System.err.println("Failed to load background image: " + e.getMessage());
        }

        player = new Player(375, 500);
        waveManager = new WaveManager();
        collisionManager = new CollisionManager();

        setPreferredSize(new Dimension(800, 600));
        setFocusable(true);
        addKeyListener(this);

        gameLoop = new Timer(16, this);
        gameLoop.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isRunning || isPaused) 
        {   
            return;
        }// Don't update if paused
        update();
        repaint();
    }

    private void update() {
        player.update();
        waveManager.update();

        // Lives system: count enemies that escaped
        int escaped = waveManager.removeOffscreenEnemies();
        if (escaped > 0) {
            lives -= escaped;
            if (lives <= 0) {
                isRunning = false;
                isGameOver = true;
                gameLoop.stop();
            }
        }

        // enemy player collision checker
        if (collisionManager.checkEnemyPlayerCollision(player, waveManager.getEnemies())) {
            isRunning = false;
            isGameOver = true;
            gameLoop.stop();
        }

        int destroyed = collisionManager.checkProjectileEnemyCollisions(
                player.getProjectiles(), waveManager.getEnemies()
        );
        if (destroyed > 0) {
            score += destroyed * 10;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Draw background image or if not detected draw blak bg
        if (backgroundImage != null) {
            g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
        } else {
            g2d.setColor(Color.BLACK);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }

        player.draw(g2d);
        waveManager.draw(g2d);

        drawUI(g2d);

        // If game over
        if (isGameOver) {
            g2d.setColor(Color.CYAN);
            g2d.setFont(new Font("Monospaced", Font.BOLD, 36));
            String msg = "GAME OVER";
            int msgWidth = g2d.getFontMetrics().stringWidth(msg);
            g2d.drawString(msg, (getWidth() - msgWidth) / 2, getHeight() / 2 - 20);

            g2d.setFont(new Font("DialogInput", Font.PLAIN, 20));
            String restartMsg = "Press R to Restart";
            int restartWidth = g2d.getFontMetrics().stringWidth(restartMsg);
            g2d.drawString(restartMsg, (getWidth() - restartWidth) / 2, getHeight() / 2 + 20);
        }

        // If paused
        if (isPaused && !isGameOver) {
            g2d.setColor(Color.CYAN);
            g2d.setFont(new Font("Courier New", Font.BOLD, 36));
            String pausedMsg = "PAUSED";
            int pausedWidth = g2d.getFontMetrics().stringWidth(pausedMsg);
            g2d.drawString(pausedMsg, (getWidth() - pausedWidth) / 2, getHeight() / 2);
        }
    }

    private void drawUI(Graphics2D g2d) {
        g2d.setColor(Color.CYAN);
        g2d.setFont(new Font("MV Boli", Font.BOLD, 25));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, 20, 90);
    }
    
    private void togglePause() {
        isPaused = !isPaused;
        repaint();
    }//checks if not paused 

    @Override
    public void keyPressed(KeyEvent e) {
        if (isGameOver && e.getKeyCode() == KeyEvent.VK_R) {
            restartGame();
        } else if (e.getKeyCode() == KeyEvent.VK_P) { // Pausing mechanism
            togglePause();
        } else if (!isPaused) { // using  key pressed  arrray
            player.keyPressed(e);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (!isPaused) { // Only process if not paused
            player.keyReleased(e);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    private void restartGame() {
        isGameOver = false;
        isRunning = true;
        isPaused = false;
        score = 0;
        lives = 5;
        player = new Player(375, 500);
        waveManager = new WaveManager();
        collisionManager = new CollisionManager();
        gameLoop.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Galaxy Defender");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        try {
            URL iconURL = Game.class.getResource("/galaxydefender.png");
            if (iconURL != null) {
                ImageIcon icon = new ImageIcon(iconURL);
                frame.setIconImage(icon.getImage());
            } else {
                System.err.println("Icon not found at: /galaxydefender.png");
            }
        } catch (Exception e) {
            System.err.println("Error loading icon: " + e.getMessage());
        }
        Game g=new Game();
        frame.add(g);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}