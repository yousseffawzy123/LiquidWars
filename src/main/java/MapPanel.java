import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MapPanel extends JPanel {
    private IGameModel map;
    private int pixelSize = 4;
    private boolean isGameOver = false;
    private String endMessage = "";
    private Color messageColor = Color.WHITE;
    private volatile boolean jeuEnCours = true;
    private boolean isAIMode = true; // Mode par defaut
    private boolean upPressed = false;
    private boolean downPressed = false;
    private boolean leftPressed = false;
    private boolean rightPressed = false;

    public MapPanel(IGameModel map) {
        this.map = map;
        int barHeight = 40; 
        int totalWidth = map.getWidth() * pixelSize;
        int totalHeight = (map.getHeight() * pixelSize) + barHeight;
        
        this.setPreferredSize(new Dimension(totalWidth, totalHeight));
        this.setBackground(Color.WHITE);
        this.setFocusable(true);
        this.requestFocusInWindow();

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (isGameOver || isAIMode) return;
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:    upPressed = true; break;
                    case KeyEvent.VK_DOWN:  downPressed = true; break;
                    case KeyEvent.VK_LEFT:  leftPressed = true; break;
                    case KeyEvent.VK_RIGHT: rightPressed = true; break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:    upPressed = false; break;
                    case KeyEvent.VK_DOWN:  downPressed = false; break;
                    case KeyEvent.VK_LEFT:  leftPressed = false; break;
                    case KeyEvent.VK_RIGHT: rightPressed = false; break;
                }
            }
        });
        
        lancerBoucle();
        this.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (!isGameOver) {
                    map.moveTarget(e.getX() / pixelSize, e.getY() / pixelSize);
                }
            }
        });
    }

    public void setAIMode(boolean active) {
        this.isAIMode = active;
        if (active) {
            upPressed = downPressed = leftPressed = rightPressed = false;
        }
    }

    private void updateBlueMovement() {
        if (isAIMode || isGameOver) return;
        Point current = map.getTargetBlue();
        int x = current.x;
        int y = current.y;
        int speed = 1;
        if (upPressed) y -= speed;
        if (downPressed) y += speed;
        if (leftPressed) x -= speed;
        if (rightPressed) x += speed;
        // On envoie la commande seulement si on a bouger
        if (x != current.x || y != current.y) {
            map.moveBlue(x, y);
        }
    }

    private void lancerBoucle() {
        Thread.ofVirtual().start(() -> {
            while (jeuEnCours) {
                long debut = System.currentTimeMillis();
                if (!isGameOver) {
                    // 1. Calculs (Sur le thread virtuel)
                    if (isAIMode) {
                        map.moveBlueAI();
                    } else {
                        updateBlueMovement();
                    }
                    map.updateAllGradients();
                    map.updateParticles();

                    // 2. Affichage (On demande au thread Swing de dessiner)
                    SwingUtilities.invokeLater(() -> repaint());
                }
                // 3. Gestion des FPS (60 images par seconde)
                long tempsCalcul = System.currentTimeMillis() - debut;
                long attente = 16 - tempsCalcul; // 16ms env. pour 60fps
                if (attente > 0) {
                    try {
                        Thread.sleep(attente);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Utilisation du patron Template Method
        
        // 1. DESSIN DES OBSTACLES (Murs)
        g.setColor(Color.BLACK);
        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                if (map.isObstacle(x, y)) {
                    g.fillRect(x * pixelSize, y * pixelSize, pixelSize, pixelSize);
                }
            }
        }

        // 2. DESSIN DES CIBLES (Points d'attraction)
        g.setColor(Color.GREEN);
        Point pGreen = map.getTargetGreen();
        g.fillOval(pGreen.x * pixelSize, pGreen.y * pixelSize, pixelSize * 3, pixelSize * 3);
        
        g.setColor(Color.BLUE);
        Point pBlue = map.getTargetBlue();
        g.fillOval(pBlue.x * pixelSize, pBlue.y * pixelSize, pixelSize * 3, pixelSize * 3);

        // 3. DESSIN DES PARTICULES ET COMPTAGE POUR LE SCORE
        int countGreen = 0;
        int countBlue = 0;
        
        for (Particle p : map.getParticles()) {
            g.setColor(p.getColor());
            g.fillRect(p.getX() * pixelSize, p.getY() * pixelSize, pixelSize, pixelSize);
            
            // Logique d'identification de l'équipe pour le score
            if (p.getColor().getGreen() > p.getColor().getBlue()) { 
                countGreen++;
            } else {
                countBlue++;
            }
        }
        
        // 4. AFFICHAGE DE LA BARRE DE SCORE
        drawScoreBar(g, countGreen, countBlue);

        // 5. GESTION DE LA CONDITION DE VICTOIRE
        checkWinCondition(countGreen, countBlue);

        // 6. AFFICHAGE DU MESSAGE FINAL SI LA PARTIE EST FINIE
        if (isGameOver) {
            drawEndMessage(g);
        }
    }

    private void drawScoreBar(Graphics g, int greenScore, int blueScore) {
        int total = greenScore + blueScore;
        if (total == 0) return; 

        int barHeight = 30;
        int panelWidth = this.getWidth();
        int panelHeight = this.getHeight();
        
        // Dessin du fond de la barre
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, panelHeight - barHeight, panelWidth, barHeight);
        
        // Calcul de la largeur pour l'équipe verte
        int greenWidth = (int) ((float) greenScore / total * panelWidth);
        
        // Dessin de la partie verte
        g.setColor(Color.GREEN);
        g.fillRect(0, panelHeight - barHeight, greenWidth, barHeight);
        
        // Dessin de la partie bleue
        g.setColor(Color.BLUE);
        g.fillRect(greenWidth, panelHeight - barHeight, panelWidth - greenWidth, barHeight);
        
        // Affichage du texte des scores
        g.setFont(new Font("Arial", Font.BOLD, 14));
        String text = "JOUEUR: " + greenScore + "  VS  " + (isAIMode ? "CPU" : "JOUEUR 2") + ": " + blueScore;
        FontMetrics metrics = g.getFontMetrics();
        int xText = (panelWidth - metrics.stringWidth(text)) / 2;
        int yText = panelHeight - barHeight + ((barHeight - metrics.getHeight()) / 2) + metrics.getAscent();
        
        // Effet d'ombre pour la lisibilité
        g.setColor(Color.BLACK);
        g.drawString(text, xText + 1, yText + 1);
        g.setColor(Color.WHITE);
        g.drawString(text, xText, yText);
    }

    private void checkWinCondition(int green, int blue) {
        if (isGameOver) return; 
        if (green + blue == 0) return; 
        
        if (blue == 0) {
            isGameOver = true; 
            endMessage = "VICTOIRE !"; 
            messageColor = Color.GREEN; 
            jeuEnCours = false;
        } else if (green == 0) {
            isGameOver = true; 
            endMessage = "GAME OVER"; 
            messageColor = Color.RED; 
            jeuEnCours = false;
        }
    }

    private void drawEndMessage(Graphics g) {
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setFont(new Font("Arial", Font.BOLD, 60));
        FontMetrics metrics = g.getFontMetrics();
        int x = (getWidth() - metrics.stringWidth(endMessage)) / 2;
        int y = getHeight() / 2;
        g.setColor(Color.BLACK);
        g.drawString(endMessage, x + 3, y + 3);
        g.setColor(messageColor);
        g.drawString(endMessage, x, y);
    }
}