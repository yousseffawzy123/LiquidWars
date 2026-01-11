import java.awt.*;
import java.awt.event.ActionListener;
import javax.imageio.ImageIO;
import javax.swing.*;

public class MenuPanel extends JPanel {
    private Image backgroundImage;

    public MenuPanel(ActionListener onSingle, ActionListener onMulti, ActionListener onQuit) {
        try {
            backgroundImage = ImageIO.read(getClass().getResource("/backgound.jpg"));
        } catch (Exception e) {
            this.setBackground(Color.DARK_GRAY);
        }
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new Insets(10, 15, 10, 15); gbc.fill = GridBagConstraints.HORIZONTAL; 
        JLabel title = new JLabel("LIQUID WAR", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE); 
        this.add(title, gbc);
        gbc.gridy++;
        JButton btnSingle = createStyledButton("1 JOUEUR (vs CPU)");
        btnSingle.addActionListener(onSingle);
        this.add(btnSingle, gbc);
        gbc.gridy++;
        JButton btnMulti = createStyledButton("2 JOUEURS (Local)");
        btnMulti.addActionListener(onMulti);
        this.add(btnMulti, gbc);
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
        if (backgroundImage != null) g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
    }
}