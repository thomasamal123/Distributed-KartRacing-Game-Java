package racinggame;

import javax.swing.*;

public class Main extends JFrame {
    public Main() {
        setTitle("ASR Turbo Kart Racing");
        setSize(864, 687);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new GamePanel());
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
