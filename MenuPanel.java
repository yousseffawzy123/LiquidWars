import java.awt.*;
import java.awt.event.ActionListener;
import javax.imageio.ImageIO;
import javax.swing.*;

public class MenuPanel extends JPanel {
    private Image backgroundImage;

    public MenuPanel(ActionListener onPlay, ActionListener onQuit) {
  
        try {
            backgroundImage = ImageIO.read(getClass().getResource("backgound.jpg"));
        } catch (Exception e) {
            System.out.println("Attention : Image 'background.jpg' introuvable.");
            e.printStackTrace();
            this.setBackground(Color.DARK_GRAY);
        }

        this.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(15, 15, 15, 15); 
        gbc.fill = GridBagConstraints.HORIZONTAL; 


        JLabel title = new JLabel("LIQUID WAR", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE); 
        this.add(title, gbc);

        
        gbc.gridy++;
        JButton playButton = createStyledButton("JOUER");
        playButton.addActionListener(onPlay);
        this.add(playButton, gbc);

        
        gbc.gridy++;
        JButton quitButton = createStyledButton("QUITTER");
        quitButton.addActionListener(onQuit);
        this.add(quitButton, gbc);
    }


    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        btn.setBackground(new Color(255, 255, 255, 220)); 
        btn.setFocusPainted(false); 
        return btn;
    }

    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
        }
    }
}