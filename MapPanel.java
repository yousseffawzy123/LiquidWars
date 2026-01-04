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
        // --- NOUVEAU : La Boucle de Jeu (Game Loop) ---
        // Ceci va appeler "actionPerformed" environ 60 fois par seconde
        Timer timer = new Timer(16, e -> {
            map.updateParticles(); // On déplace les particules
            repaint();             // On redessine l'écran
        });
        timer.start();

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
        
        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                if (map.isObstacle(x, y)) {
                    g.setColor(Color.BLACK); // Mur
                } else {
                    // --- VISUALISATION DU GRADIENT ---
                    // On récupère la distance
                    int dist = map.getDistance(x, y);
                    
                    if (dist == Integer.MAX_VALUE) {
                        // Zone inaccessible
                        g.setColor(Color.DARK_GRAY);
                    } else {
                        // On crée une couleur qui s'éclaircit avec la distance
                        // Modulo 255 pour faire un effet de vague cyclique sympa
                        int colorValue = 255 - (dist * 2 % 255); 
                        g.setColor(new Color(colorValue, colorValue, 255)); // Dégradé de bleu
                    }
                }
                g.fillRect(x * pixelSize, y * pixelSize, pixelSize, pixelSize);
            }
        }

        // Dessiner la cible (Rouge)
        g.setColor(Color.RED);
        g.fillOval(map.getTargetX() * pixelSize, map.getTargetY() * pixelSize, pixelSize, pixelSize);
        for (Particle p : map.getParticles()) {
            g.setColor(p.getColor());
            g.fillRect(p.getX() * pixelSize, p.getY() * pixelSize, pixelSize, pixelSize);
        }
    }
}