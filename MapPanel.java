import javax.swing.*;
import java.awt.*;

public class MapPanel extends JPanel {
    private GameMap map;
    private int pixelSize = 4; // Taille d'un "pixel" du jeu à l'écran

    public MapPanel(GameMap map) {
        this.map = map;
        // Calcul de la taille de la fenêtre selon la taille de la carte
        this.setPreferredSize(new Dimension(map.getWidth() * pixelSize, map.getHeight() * pixelSize));
        this.setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Optimisation : On dessine directement dans le buffer graphique
        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                if (map.isObstacle(x, y)) {
                    g.setColor(Color.BLACK);
                    // On dessine un rectangle plein pour le mur
                    g.fillRect(x * pixelSize, y * pixelSize, pixelSize, pixelSize);
                }
            }
        }
    }
}