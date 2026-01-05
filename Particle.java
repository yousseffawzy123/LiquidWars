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
        // La distance actuelle (si on ne bouge pas)
        int currentDistance = map.getDistance(x, y);
        
        int bestX = x;
        int bestY = y;
        int bestDistFound = currentDistance;

        // Les 4 directions possibles
        int[] dx = {0, 0, 1, -1};
        int[] dy = {1, -1, 0, 0};

        // On regarde les voisins pour trouver le meilleur LIBRE
        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            // On utilise la nouvelle méthode isFree qui vérifie Murs + Particules
            if (map.isFree(nx, ny)) {
                int dist = map.getDistance(nx, ny);
                
                // Si cette case nous rapproche de la cible mieux que notre position actuelle
                // ET mieux que le meilleur candidat trouvé jusqu'ici
                if (dist < bestDistFound) {
                    bestDistFound = dist;
                    bestX = nx;
                    bestY = ny;
                }
            }
        }

        // Si on a trouvé une meilleure case libre, on bouge
        if (bestX != x || bestY != y) {
            // Important : on met à jour la grille dans GameMap
            map.moveParticleOnGrid(this, x, y, bestX, bestY);
            
            // Puis on met à jour nos coordonnées
            this.x = bestX;
            this.y = bestY;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public Color getColor() { return color; }
}