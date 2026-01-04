import java.awt.*;
import java.awt.event.ActionListener;
import javax.imageio.ImageIO;
import javax.swing.*;

public class MenuPanel extends JPanel {
    private Image backgroundImage;

    public MenuPanel(ActionListener onPlay, ActionListener onQuit) {
        // 1. Chargement de l'image
        try {
            // Assurez-vous que le fichier "background.jpg" est bien dans le dossier src avec vos .java
            // Si votre image est un png, remplacez par "background.png"
            backgroundImage = ImageIO.read(getClass().getResource("backgound.jpg"));
        } catch (Exception e) {
            System.out.println("Attention : Image 'background.jpg' introuvable.");
            e.printStackTrace();
            // Fond de secours si l'image n'est pas trouvée
            this.setBackground(Color.DARK_GRAY);
        }

        // 2. Configuration du layout pour centrer les boutons
        this.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(15, 15, 15, 15); // Marges autour des boutons
        gbc.fill = GridBagConstraints.HORIZONTAL; // Les boutons prennent la même largeur

        // 3. Titre du jeu
        JLabel title = new JLabel("LIQUID WAR", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE); // Blanc pour ressortir sur le fond
        this.add(title, gbc);

        // 4. Bouton JOUER
        gbc.gridy++;
        JButton playButton = createStyledButton("JOUER");
        playButton.addActionListener(onPlay);
        this.add(playButton, gbc);

        // 5. Bouton QUITTER
        gbc.gridy++;
        JButton quitButton = createStyledButton("QUITTER");
        quitButton.addActionListener(onQuit);
        this.add(quitButton, gbc);
    }

    // Petite méthode pour avoir de beaux boutons identiques
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        btn.setBackground(new Color(255, 255, 255, 220)); // Blanc un peu transparent
        btn.setFocusPainted(false); // Enlève la bordure de sélection
        return btn;
    }

    // C'est ici qu'on dessine l'image de fond
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (backgroundImage != null) {
            // Dessine l'image pour qu'elle remplisse tout le panneau
            g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
        }
    }
}