import java.util.Random;

public class GameMap {
    private int width;
    private int height;
    private boolean[][] obstacles; // true = mur, false = vide

    // Constructeur
    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.obstacles = new boolean[width][height];
        generateRandomMap(); // On remplit un peu la carte pour tester
    }

    // Génère des obstacles aléatoires pour commencer
    private void generateRandomMap() {
        Random rand = new Random();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                // On met des murs sur les bords obligatoirement
                if (x == 0 || x == width - 1 || y == 0 || y == height - 1) {
                    obstacles[x][y] = true;
                } else {
                    // 10% de chance d'avoir un obstacle au milieu
                    obstacles[x][y] = rand.nextDouble() < 0.1; 
                }
            }
        }
    }

    // Getters
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    
    public boolean isObstacle(int x, int y) {
        // Sécurité pour ne pas sortir du tableau
        if (x < 0 || x >= width || y < 0 || y >= height) return true;
        return obstacles[x][y];
    }
}