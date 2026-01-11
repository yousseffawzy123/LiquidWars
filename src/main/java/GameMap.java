import java.awt.Color;
import java.awt.Point;
import java.util.*;

public class GameMap implements IGameModel {
    private int width, height;
    private boolean[][] obstacles;
    private int[][] distancesGreen, distancesBlue;
    private Point targetGreen, targetBlue;
    private Particle[][] particleGrid;
    private List<Particle> particles = new ArrayList<>();
    private EntityFactory factory;

    public GameMap(int width, int height, EntityFactory factory) {
        this.width = width;
        this.height = height;
        this.factory = factory;
        this.obstacles = new boolean[width][height];
        this.distancesGreen = new int[width][height];
        this.distancesBlue = new int[width][height];
        this.particleGrid = new Particle[width][height];
        generateRandomMap();
        this.targetGreen = new Point(width / 4, height / 4);
        this.targetBlue = new Point(3 * width / 4, 3 * height / 4);
        updateAllGradients();
        spawnParticles(500);
    }

    private void generateRandomMap() {
        Random rand = new Random();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (x == 0 || x == width - 1 || y == 0 || y == height - 1) obstacles[x][y] = true;
                else obstacles[x][y] = rand.nextDouble() < 0.1;
            }
        }
    }

    private void spawnParticles(int count) {
        Random rand = new Random();
        for (int i = 0; i < count; i++) {
            Color c;
            int startX, startY;
            
            if (i < count / 2) {
                c = Color.GREEN;
                startX = 5; startY = 5;
            } else {
                c = Color.BLUE;
                startX = width - 20; startY = height - 20;
            }

            int px, py;
            int attempt = 0;
            do {
                px = startX + rand.nextInt(15);
                py = startY + rand.nextInt(15);
                attempt++;
            } while ((isObstacle(px, py) || getParticle(px, py) != null) && attempt < 100);
            
            if (attempt < 100) {
                Particle p = factory.createParticle(px, py, c);
                particles.add(p);
                particleGrid[px][py] = p;
            }
        }
    }

    @Override public void updateParticles() { for (Particle p : particles) p.move(this); }
    @Override 
    public void updateAllGradients() {
        // Lancement des calculs en parallèle (Threads Virtuels)
        Thread tacheVerte = Thread.ofVirtual().start(() -> {
            computeBFS(distancesGreen, targetGreen);
        });

        Thread tacheBleue = Thread.ofVirtual().start(() -> {
            computeBFS(distancesBlue, targetBlue);
        });

        // On attend que les deux aient fini (Join)
        try {
            tacheVerte.join();
            tacheBleue.join();
        } catch (InterruptedException e) {
            // Gestion d'interruption basique
            e.printStackTrace();
        }
    }

    private void computeBFS(int[][] distMap, Point target) {
        for (int[] row : distMap) Arrays.fill(row, Integer.MAX_VALUE);
        Queue<Point> q = new LinkedList<>();
        if (!isObstacle(target.x, target.y)) {
            distMap[target.x][target.y] = 0; q.add(target);
        }
        int[] dx = {0, 0, 1, -1}, dy = {1, -1, 0, 0};
        while (!q.isEmpty()) {
            Point p = q.poll();
            for (int i = 0; i < 4; i++) {
                int nx = p.x + dx[i], ny = p.y + dy[i];
                if (nx >= 0 && nx < width && ny >= 0 && ny < height && !obstacles[nx][ny]) {
                    if (distMap[nx][ny] > distMap[p.x][p.y] + 1) {
                        distMap[nx][ny] = distMap[p.x][p.y] + 1; q.add(new Point(nx, ny));
                    }
                }
            }
        }
    }

    @Override public int getDistance(int x, int y, Color c) {
        if (x < 0 || x >= width || y < 0 || y >= height) return Integer.MAX_VALUE;
        return (c.getGreen() > c.getBlue()) ? distancesGreen[x][y] : distancesBlue[x][y];
    }

    @Override public void moveTarget(int x, int y) { if (!isObstacle(x, y)) { targetGreen.x = x; targetGreen.y = y; } }
    
  @Override public void moveBlueAI() {
    Random r = new Random();
    int nextX = targetBlue.x + (r.nextInt(3) - 1);
    int nextY = targetBlue.y + (r.nextInt(3) - 1);

    if (!isObstacle(nextX, nextY)) {
        targetBlue.x = nextX;
        targetBlue.y = nextY;
    }
}

    @Override public void moveParticleOnGrid(Particle p, int ox, int oy, int nx, int ny) {
        if (ox >= 0) particleGrid[ox][oy] = null;
        particleGrid[nx][ny] = p;
    }
    @Override public Particle getParticle(int x, int y) { return (x >= 0 && x < width && y >= 0 && y < height) ? particleGrid[x][y] : null; }
    @Override public boolean isObstacle(int x, int y) { return x < 0 || x >= width || y < 0 || y >= height || obstacles[x][y]; }
    @Override public int getWidth() { return width; }
    @Override public int getHeight() { return height; }
    @Override public List<Particle> getParticles() { return particles; }
    @Override public Point getTargetGreen() { return targetGreen; }
    @Override public Point getTargetBlue() { return targetBlue; }

    @Override 
    public void moveBlue(int x, int y) {
        //bouge seulement si ce nest pas un obstacle
        if (!isObstacle(x, y)) {
            targetBlue.x = x;
            targetBlue.y = y;
        }
    }
}