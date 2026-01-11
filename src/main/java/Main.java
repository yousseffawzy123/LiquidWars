import java.awt.*;
import javax.swing.*;

public class Main {
    private static CardLayout layout;
    private static JPanel container;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Liquid War - Design Patterns Edition");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            layout = new CardLayout();
            container = new JPanel(layout);
            EntityFactory factory = new StandardEntityFactory();
            IGameModel map = new GameMap(100, 100, factory);
            MapPanel gamePanel = new MapPanel(map);
            JPanel centeredGameWrapper = new JPanel(new GridBagLayout());
            centeredGameWrapper.setBackground(Color.DARK_GRAY);
            centeredGameWrapper.add(gamePanel);
            MenuPanel menuPanel = new MenuPanel(
                e -> { 
                    gamePanel.setAIMode(true);
                    startGame(frame, gamePanel);
                }, 
                e -> { 
                    gamePanel.setAIMode(false);
                    startGame(frame, gamePanel);
                }, 
                e -> System.exit(0)
            );
            container.add(menuPanel, "MENU");
            container.add(centeredGameWrapper, "GAME");
            frame.add(container);
            frame.setSize(600, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            layout.show(container, "MENU");
        });
    }

    private static void startGame(JFrame frame, MapPanel panel) {
        layout.show(container, "GAME");
        panel.requestFocusInWindow();
        frame.pack(); 
        frame.setLocationRelativeTo(null); 
    }
}