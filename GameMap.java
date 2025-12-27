import java.util.Random;

public class GameMap {
    private int width;
    private int height;
    private boolean[][] obstacles; // true = mur, false = vide
    
    // --- NOUVEAU : Variables pour la cible ---
    private int targetX;
    private int targetY;

    // Constructeur
    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.obstacles = new boolean[width][height];
        generateRandomMap(); 
        
        // --- NOUVEAU : On initialise la cible au centre par défaut ---
        this.targetX = width / 2;
        this.targetY = height / 2;
    }

    // Génère des obstacles aléatoires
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

    // Getters existants
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    
    public boolean isObstacle(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) return true;
        return obstacles[x][y];
    }

    // --- NOUVEAU : Méthodes pour gérer la cible ---

    // Permet de déplacer la cible (vérifie qu'on reste dans la carte)
    public void moveTarget(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            this.targetX = x;
            this.targetY = y;
        }
    }

    public int getTargetX() { return targetX; }
    public int getTargetY() { return targetY; }
}