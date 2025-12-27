import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.*;

public class MapPanel extends JPanel {
    private GameMap map;
    private int pixelSize = 4; // Taille d'un "pixel"

    public MapPanel(GameMap map) {
        this.map = map;
        // Calcul de la taille de la fenêtre
        this.setPreferredSize(new Dimension(map.getWidth() * pixelSize, map.getHeight() * pixelSize));
        this.setBackground(Color.WHITE);

        // --- NOUVEAU : On écoute la souris ---
        this.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                // On convertit la position de la souris (pixels) en position grille (cases)
                int xGrille = e.getX() / pixelSize;
                int yGrille = e.getY() / pixelSize;

                // On met à jour le modèle
                map.moveTarget(xGrille, yGrille);

                // On demande à redessiner l'écran immédiatement
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // 1. Dessiner les murs (Noir)
        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                if (map.isObstacle(x, y)) {
                    g.setColor(Color.BLACK);
                    g.fillRect(x * pixelSize, y * pixelSize, pixelSize, pixelSize);
                }
            }
        }

        // --- NOUVEAU : 2. Dessiner la cible (Rouge) ---
        g.setColor(Color.RED);
        // On récupère les coords depuis la map
        int targetX = map.getTargetX(); 
        int targetY = map.getTargetY();
        
        // On dessine un rond rouge
        g.fillOval(targetX * pixelSize, targetY * pixelSize, pixelSize, pixelSize);
    }
}