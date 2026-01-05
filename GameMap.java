import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;

public class GameMap {
    private int width;
    private int height;
    private boolean[][] obstacles;
    private int[][] distances;
    private Particle[][] particleGrid;
    private List<Particle> particles = new ArrayList<>();

    private int targetX;
    private int targetY;

    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.obstacles = new boolean[width][height];
        this.distances = new int[width][height];
        this.particleGrid = new Particle[width][height];

        generateRandomMap();

        this.targetX = width / 2;
        this.targetY = height / 2;

        while (isObstacle(targetX, targetY)) {
            targetX++;
            if (targetX >= width - 1) {
                targetX = 1;
                targetY = (targetY + 1) % (height - 1);
            }
        }

        updateGradient();
        spawnParticles(500);
    }

    private void generateRandomMap() {
        Random rand = new Random();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (x == 0 || x == width - 1 || y == 0 || y == height - 1) {
                    obstacles[x][y] = true;
                } else {
                    obstacles[x][y] = rand.nextDouble() < 0.1;
                }
            }
        }
    }

    private void spawnParticles(int count) {
        Random rand = new Random();
        for (int i = 0; i < count; i++) {
            int px, py;
            do {
                px = rand.nextInt(width);
                py = rand.nextInt(height);
            } while (isObstacle(px, py) || particleGrid[px][py] != null);

            Particle p = new Particle(px, py, Color.GREEN);
            particles.add(p);
            particleGrid[px][py] = p;
        }
    }

    public void updateParticles() {
        for (Particle p : particles) {
            p.move(this);
        }
    }

    public boolean isFree(int x, int y) {
        if (!isValid(x, y)) return false;
        if (obstacles[x][y]) return false;
        return particleGrid[x][y] == null;
    }

    public void moveParticleOnGrid(Particle p, int oldX, int oldY, int newX, int newY) {
        particleGrid[oldX][oldY] = null;
        particleGrid[newX][newY] = p;
    }

    public void updateGradient() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                distances[x][y] = Integer.MAX_VALUE;
            }
        }

        Queue<Point> queue = new LinkedList<>();

        if (!isObstacle(targetX, targetY)) {
            distances[targetX][targetY] = 0;
            queue.add(new Point(targetX, targetY));
        }

        int[] dx = {0, 0, 1, -1};
        int[] dy = {1, -1, 0, 0};

        while (!queue.isEmpty()) {
            Point p = queue.poll();
            int currentDist = distances[p.x][p.y];

            for (int i = 0; i < 4; i++) {
                int nx = p.x + dx[i];
                int ny = p.y + dy[i];

                if (isValid(nx, ny) && !obstacles[nx][ny]) {
                    if (distances[nx][ny] > currentDist + 1) {
                        distances[nx][ny] = currentDist + 1;
                        queue.add(new Point(nx, ny));
                    }
                }
            }
        }
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public void moveTarget(int x, int y) {
        if (isValid(x, y) && !obstacles[x][y]) {
            this.targetX = x;
            this.targetY = y;
            updateGradient();
        }
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getTargetX() { return targetX; }
    public int getTargetY() { return targetY; }
    public int getDistance(int x, int y) { return distances[x][y]; }
    public List<Particle> getParticles() { return particles; }

    public boolean isObstacle(int x, int y) {
        if (!isValid(x, y)) return true;
        return obstacles[x][y];
    }

    private static class Point {
        int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }
    }
}