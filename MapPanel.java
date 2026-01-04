import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.*;

public class MapPanel extends JPanel {
    private GameMap map;
    private int pixelSize = 4; 

    public MapPanel(GameMap map) {
        this.map = map;
        Timer timer = new Timer(16, e -> {
            map.updateParticles(); 
            repaint();
        });
        timer.start();

        this.setPreferredSize(new Dimension(map.getWidth() * pixelSize, map.getHeight() * pixelSize));
        this.setBackground(Color.WHITE);
        this.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int xGrille = e.getX() / pixelSize;
                int yGrille = e.getY() / pixelSize;

           
                map.moveTarget(xGrille, yGrille);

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
                    g.setColor(Color.BLACK); 
                } else {
                    
                    int dist = map.getDistance(x, y);
                    
                    if (dist == Integer.MAX_VALUE) {
                        g.setColor(Color.DARK_GRAY);
                    } else {
                        
                        int colorValue = 255 - (dist * 2 % 255); 
                        g.setColor(new Color(colorValue, colorValue, 255)); 
                    }
                }
                g.fillRect(x * pixelSize, y * pixelSize, pixelSize, pixelSize);
            }
        }

        
        g.setColor(Color.RED);
        g.fillOval(map.getTargetX() * pixelSize, map.getTargetY() * pixelSize, pixelSize, pixelSize);
        for (Particle p : map.getParticles()) {
            g.setColor(p.getColor());
            g.fillRect(p.getX() * pixelSize, p.getY() * pixelSize, pixelSize, pixelSize);
        }
    }
}