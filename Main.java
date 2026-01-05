import java.awt.*;
import javax.swing.*;

public class Main {
    private static CardLayout cardLayout;
    private static JPanel mainContainer;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Liquid Wars - Projet L3");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            cardLayout = new CardLayout();
            mainContainer = new JPanel(cardLayout);


            
            
            MenuPanel menuPanel = new MenuPanel(
                e -> startGame(),      
                e -> System.exit(0)    
            );


            GameMap map = new GameMap(100, 100);
            MapPanel gamePanel = new MapPanel(map);

            mainContainer.add(menuPanel, "MENU");
            mainContainer.add(gamePanel, "GAME");

            frame.add(mainContainer);
            frame.setSize(500, 500); // Taille par défaut pour le menu
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            
          
            cardLayout.show(mainContainer, "MENU");
        });
    }

 
    private static void startGame() {
        cardLayout.show(mainContainer, "GAME");
        SwingUtilities.getWindowAncestor(mainContainer).pack();
        SwingUtilities.getWindowAncestor(mainContainer).setLocationRelativeTo(null);
    }
}
