package racinggame;

import javax.swing.*;
import java.awt.*;

public class GamePanelMULTI extends JPanel {
    private final ImageIcon[] kart1Images = new ImageIcon[16];
    private final ImageIcon[] kart2Images = new ImageIcon[16];
    private GameState gameState; // This will be set by GameClient
    private final int TOTAL_LAPS = 1;

    public GamePanelMULTI() {
        setPreferredSize(new Dimension(864, 687)); // Same as main window

        // Load kart images
        for (int i = 0; i < 16; i++) {
            kart1Images[i] = new ImageIcon("assets/kart_red_" + i + ".png");
            kart2Images[i] = new ImageIcon("assets/kart_blue_" + i + ".png");
        }
    }

    // This method will be called from GameClient whenever new state arrives
    public void updateGameState(GameState state) {
        this.gameState = state;
        repaint(); // Trigger screen refresh
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawTrack(g);

        if (gameState != null) {
            drawKarts(g);
            drawHUD(g);
        }
    }

    private void drawTrack(Graphics g) {
        g.setColor(new Color(0, 180, 0)); // Grass
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.BLACK);
        g.fillRoundRect(50, 50, 760, 560, 80, 80);

        // Red-white borders
        for (int i = 0; i <= 720; i += 40) {
            g.setColor((i / 40) % 2 == 0 ? Color.RED : Color.WHITE);
            g.fillRect(50 + i, 50, 40, 10);
            g.fillRect(50 + i, 600, 40, 10);
        }
        for (int i = 0; i <= 520; i += 40) {
            g.setColor((i / 40) % 2 == 0 ? Color.RED : Color.WHITE);
            g.fillRect(50, 50 + i, 10, 40);
            g.fillRect(800, 50 + i, 10, 40);
        }

        // Inner grass
        g.setColor(new Color(0, 180, 0));
        g.fillRoundRect(160, 160, 540, 340, 60, 60);

        // Yellow middle line
        g.setColor(Color.YELLOW);
        g.drawRoundRect(110, 110, 640, 440, 80, 80);

        // Finish line
        g.setColor(Color.WHITE);
        g.fillRect(50, 550, 110, 8);
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.drawString("  FINISH LINE", 55, 545);
    }

    private void drawKarts(Graphics g) {
        kart1Images[gameState.kart1Direction].paintIcon(this, g, gameState.kart1X, gameState.kart1Y);
        kart2Images[gameState.kart2Direction].paintIcon(this, g, gameState.kart2X, gameState.kart2Y);
    }

    private void drawHUD(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("RED Kart Lap: " + gameState.kart1Lap + " / " + TOTAL_LAPS, 20, 30);
        g.drawString("BLUE Kart Lap: " + gameState.kart2Lap + " / " + TOTAL_LAPS, 680, 30);

        if (gameState.gameOver && gameState.winner != null) {
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Game Over! Winner: " + gameState.winner, 300, 100);
        }
    }
}
