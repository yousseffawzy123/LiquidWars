import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Lancer l'interface dans le thread graphique (EDT)
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Liquid Wars - Projet L3");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            // 1. Créer le modèle (Carte de 100x100 cases)
            GameMap map = new GameMap(100, 100);
            
            // 2. Créer la vue
            MapPanel panel = new MapPanel(map);
            
            frame.add(panel);
            frame.pack(); // Ajuste la fenêtre à la taille du panel
            frame.setLocationRelativeTo(null); // Centre l'écran
            frame.setVisible(true);
        });
    }
}