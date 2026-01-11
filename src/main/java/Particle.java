import java.awt.Color;

public class Particle {
    private int x, y, energy;
    private Color color;
    private static final int MAX_ENERGY = 6; 

    private Particle(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.energy = MAX_ENERGY;
    }

    public static Particle spawn(int x, int y, Color color) {
        return new Particle(x, y, color);
    }

    public void move(IGameModel map) {
        int currentDist = map.getDistance(x, y, this.color);
        int bestDist = currentDist;
        int targetX = x, targetY = y;
        int[] dx = {0, 0, 1, -1}, dy = {1, -1, 0, 0};

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i], ny = y + dy[i];
            if (!map.isObstacle(nx, ny)) { 
                int d = map.getDistance(nx, ny, this.color);
                if (d < bestDist) {
                    bestDist = d; targetX = nx; targetY = ny;
                }
            }
        }

        if (targetX == x && targetY == y) return;
        Particle neighbor = map.getParticle(targetX, targetY);

        if (neighbor == null) {
            map.moveParticleOnGrid(this, x, y, targetX, targetY);
            this.x = targetX; this.y = targetY;
        } else if (!isSameTeam(neighbor)) {
            neighbor.takeDamage(2); 
        } else if (this.energy > (MAX_ENERGY / 2) && neighbor.getEnergy() < MAX_ENERGY) {
            this.energy--;
            neighbor.heal(1);
        }
    }

    private boolean isSameTeam(Particle other) {
        return (this.color.getGreen() > this.color.getBlue()) == (other.color.getGreen() > other.color.getBlue());
    }

    public void takeDamage(int amount) {
        this.energy -= amount;
        if (this.energy <= 0) {
            this.color = this.color.equals(Color.GREEN) ? Color.BLUE : Color.GREEN;
            this.energy = 2; 
        }
    }

    public void heal(int amount) { this.energy = Math.min(this.energy + amount, MAX_ENERGY); }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getEnergy() { return energy; }
    public Color getColor() {
        if (energy < MAX_ENERGY) {
            float ratio = (float) energy / MAX_ENERGY;
            return new Color(
                (int) (color.getRed() * ratio + 255 * (1 - ratio)),
                (int) (color.getGreen() * ratio + 255 * (1 - ratio)),
                (int) (color.getBlue() * ratio + 255 * (1 - ratio))
            );
        }
        return color;
    }
}