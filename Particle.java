import java.awt.Color;

public class Particle {
    private int x;
    private int y;
    private Color color;

    public Particle(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public void move(GameMap map) {
        int bestX = x;
        int bestY = y;
        int minDistance = map.getDistance(x, y);

        int[] dx = {0, 0, 1, -1};
        int[] dy = {1, -1, 0, 0};

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];


            if (!map.isObstacle(nx, ny)) {
                int dist = map.getDistance(nx, ny);
                if (dist < minDistance) {
                    minDistance = dist;
                    bestX = nx;
                    bestY = ny;
                }
            }
        }

        this.x = bestX;
        this.y = bestY;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public Color getColor() { return color; }
}