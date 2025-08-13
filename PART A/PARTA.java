package racinggame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//  the main class for Part A, running the spinning kart animation
public class PARTA extends JFrame {

    // Setting up the game window
    public PARTA() {
        setTitle("Part 1 - Spinning Kart Animation"); // Setting the title
        setSize(300, 200);                            // Size of the window
        setResizable(false);                          // Window can't be resized
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close window properly
        setLocationRelativeTo(null);                  // Centering the window

        add(new KartSpinPanel());                     // Adding the panel that draws the karts
        setVisible(true);                             // Show the window
    }

    // Starting the program
    public static void main(String[] args) {
        SwingUtilities.invokeLater(PARTA::new); // Run safely on the Swing thread
    }
}


class KartSpinPanel extends JPanel implements ActionListener {

    private final Timer timer;                          // Timer to control the speed of spin
    private final ImageIcon[] blueKartImages = new ImageIcon[16]; // Frames for blue kart
    private final ImageIcon[] redKartImages = new ImageIcon[16];  // Frames for red kart
    private int currentFrame = 0;                       // Frame number changing every 100ms

    public KartSpinPanel() {
        // Loading images for both karts
        for (int i = 0; i < 16; i++) {
            blueKartImages[i] = new ImageIcon("assets/kart_blue_" + i + ".png");
            redKartImages[i] = new ImageIcon("assets/kart_red_" + i + ".png");
        }

        timer = new Timer(100, this); // Timer updates every 100ms
        timer.start();                // Starting the animation
    }

    // Drawing the karts
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Clears background before drawing

        ImageIcon blue = blueKartImages[currentFrame]; // Getting current frame
        ImageIcon red = redKartImages[currentFrame];

        int blueX = getWidth() / 2 - 70; // X position for blue kart
        int redX = getWidth() / 2 + 10;  // X position for red kart
        int y = (getHeight() - blue.getIconHeight()) / 2; // Centering vertically

        blue.paintIcon(this, g, blueX, y); // Drawing blue kart
        red.paintIcon(this, g, redX, y);   // Drawing red kart
    }

    // Updating the frame number and repainting
    @Override
    public void actionPerformed(ActionEvent e) {
        currentFrame = (currentFrame + 1) % 16; // Go to next frame, loop back at 16
        repaint(); // Refresh the screen with new image
    }
}
