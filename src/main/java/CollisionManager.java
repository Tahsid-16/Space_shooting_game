import java.util.ArrayList;

public class CollisionManager {

    // Check if any enemy hits the player
    public boolean checkEnemyPlayerCollision(Player player, ArrayList<Enemy> enemies) {
        for (Enemy e : enemies) {
            if (player.getBounds().intersects(e.getBounds())) {
                return true; // collision detected
            }
        }
        return false; // no collision
    }

    // Check collisions between projectiles and enemies
    public int checkProjectileEnemyCollisions(ArrayList<Projectile> projectiles, ArrayList<Enemy> enemies) {
    int destroyed = 0;

    // Loop backwards over projectiles
    for (int i = projectiles.size() - 1; i >= 0; i--) {
        Projectile p = projectiles.get(i);
        boolean hit = false;

        // Loop backwards over enemies
        for (int j = enemies.size() - 1; j >= 0; j--) {
            Enemy e = enemies.get(j);
            if (p.getBounds().intersects(e.getBounds())) {
                e.damage(1);           // reduce enemy health
                projectiles.remove(i); // remove projectile
                hit = true;

                if (e.isDead()) {
                    enemies.remove(j); // remove enemy if dead
                    destroyed++;
                }

                break; // projectile hits only one enemy
            }
        }

        if (hit) {
            continue; // move to next projectile
        }
    }

    return destroyed;
}

}
