// Turbo Kart Racing Game

package racinggame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import java.util.Set;

public class GamePanel extends JPanel implements KeyListener, ActionListener {
    private Timer timer; // Timer to refresh screen every few milliseconds

    // Starting positions of karts (side-by-side)
    private int kart1X = 360, kart1Y = 500;
    private int kart2X = 360, kart2Y = 550;
    private final int START_X1 = 360, START_Y1 = 500;
    private final int START_X2 = 360, START_Y2 = 550;

    private final int MOVE_DISTANCE = 5; // Speed of karts

    private boolean isPaused = false, gameOver = false, showMenu = true;
    private String message = ""; // Message to show when paused or game over
    private final Set<Integer> pressedKeys = new HashSet<>(); // To track which keys are pressed

    private boolean kart1LapStarted = false, kart2LapStarted = false; // To count laps

    private int kart1DirectionIndex = 12; // Right facing image index
    private int kart2DirectionIndex = 12;

    private final ImageIcon[] kart1Images = new ImageIcon[16];
    private final ImageIcon[] kart2Images = new ImageIcon[16];

    private boolean countdownActive = false;
    private long countdownStartTime = 0;

    private int kart1Lap = 0, kart2Lap = 0;
    private final int TOTAL_LAPS = 1; // You can change to more laps if needed

    public GamePanel() {
        setFocusable(true);
        addKeyListener(this);

        // Load images for karts
        for (int i = 0; i < 16; i++) {
            kart1Images[i] = new ImageIcon("assets/kart_red_" + i + ".png");
            kart2Images[i] = new ImageIcon("assets/kart_blue_" + i + ".png");
        }

        timer = new Timer(50, this); // Game updates every 50 ms
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawTrack(g);
        drawKarts(g);
        drawHUD(g);
        if (showMenu) drawMenu(g);
        if (countdownActive && !showMenu) drawCountdown(g);
    }

    // Draw the whole race track with grass, road, lanes, and finish line
    private void drawTrack(Graphics g) {
        g.setColor(new Color(0, 180, 0)); // Background green
        g.fillRect(0, 0, getWidth(), getHeight());

        // Black outer racetrack
        g.setColor(Color.BLACK);
        g.fillRoundRect(50, 50, 760, 560, 80, 80);

        // Red and white border around track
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

        // Inner green grass
        g.setColor(new Color(0, 180, 0));
        g.fillRoundRect(160, 160, 540, 340, 60, 60);

        // Yellow middle lane
        g.setColor(Color.YELLOW);
        g.drawRoundRect(110, 110, 640, 440, 80, 80);

        // Finish line (left bottom corner)
        g.setColor(Color.WHITE);
        g.fillRect(50, 550, 110, 8);
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.drawString("  FINISH LINE", 55, 545);
    }

    // Draw both karts
    private void drawKarts(Graphics g) {
        kart1Images[kart1DirectionIndex].paintIcon(this, g, kart1X, kart1Y);
        kart2Images[kart2DirectionIndex].paintIcon(this, g, kart2X, kart2Y);
    }

    // Heads-up display: lap count, goal, controls, and winner message
    private void drawHUD(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("RED Kart Lap: " + kart1Lap + " / " + TOTAL_LAPS, 20, 30);
        g.drawString("BLUE Kart Lap: " + kart2Lap + " / " + TOTAL_LAPS, 680, 30);

        g.setFont(new Font("Comic Sans MS", Font.BOLD, 18));

        g.setFont(new Font("Comic Sans MS", Font.BOLD, 13));


        if (gameOver && !message.isEmpty()) {
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString(message, (getWidth() - g.getFontMetrics().stringWidth(message)) / 2, 100);
        }

        if (isPaused) {
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Game Paused! Press P to Continue", 230, 130);
        }
    }

    // Welcome menu screen
    private void drawMenu(Graphics g) {
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRoundRect(200, 180, 450, 260, 30, 30);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Comic Sans MS", Font.BOLD, 22));
        g.drawString("Welcome to TURBO KART RACING!", 240, 220);
        g.setFont(new Font("Comic Sans MS", Font.PLAIN, 18));
        g.drawString("\t Press ENTER to Start the Race", 265, 260);
        g.drawString("W/A/S/D for RED Kart | Arrows for BLUE Kart", 230, 295);
        g.drawString("R - Restart | P - Pause/Resume | Q - Quit", 250, 330);

    }

    // Countdown before race starts
    private void drawCountdown(Graphics g) {
        long elapsed = (System.currentTimeMillis() - countdownStartTime) / 1000;
        int remaining = 3 - (int) elapsed;

        if (remaining >= 0) {
            g.setColor(Color.YELLOW);

            // If countdown is at 0, show message with better formatting
            if (remaining == 0) {
                String text = "GO! GO! BE THE FIRST TO FINISH!";
                g.setFont(new Font("Arial", Font.BOLD, 32)); // Smaller size for long text
                int textWidth = g.getFontMetrics().stringWidth(text);
                g.drawString(text, (getWidth() - textWidth) / 2, getHeight() / 2);
            } else {
                // Countdown numbers 3, 2, 1
                g.setFont(new Font("Arial", Font.BOLD, 60));
                String text = String.valueOf(remaining);
                int textWidth = g.getFontMetrics().stringWidth(text);
                g.drawString(text, (getWidth() - textWidth) / 2, getHeight() / 2);
            }
        } else {
            countdownActive = false;
        }
    }


    // Check for crash, lap complete, collision, or grass entry
    private void checkCollisions() {
        if (showMenu || countdownActive) return;

        // Outer red-white border crash
        if (kart1X < 50 || kart1X > 800 || kart1Y < 50 || kart1Y > 600) {
            message = "RED Kart Crashed! BLUE Kart Wins! Press R to Restart";
            gameOver = true;
            timer.stop();
        }
        if (kart2X < 50 || kart2X > 800 || kart2Y < 50 || kart2Y > 600) {
            message = "BLUE Kart Crashed! RED Kart Wins! Press R to Restart";
            gameOver = true;
            timer.stop();
        }

        // Karts bump into each other
        if (Math.abs(kart1X - kart2X) < 35 && Math.abs(kart1Y - kart2Y) < 35) {
            message = "Collision! GAME OVER! Press R to Restart";
            gameOver = true;
            timer.stop();
        }

        // Stop karts from going into green inner grass
        Rectangle innerGrass = new Rectangle(160, 160, 540, 340);
        if (innerGrass.contains(kart1X + 20, kart1Y + 20)) {
            kart1X -= MOVE_DISTANCE;
            kart1Y += MOVE_DISTANCE;
        }
        if (innerGrass.contains(kart2X + 20, kart2Y + 20)) {
            kart2X -= MOVE_DISTANCE;
            kart2Y += MOVE_DISTANCE;
        }

        // Start lap check
        if (kart1Y < 160) kart1LapStarted = true;
        if (kart2Y < 160) kart2LapStarted = true;

        // Complete lap if pass finish line correctly
        if (kart1LapStarted && kart1Y >= 550 && kart1X <= 160) {
            kart1Lap++;
            kart1LapStarted = false;
            if (kart1Lap == TOTAL_LAPS) {
                JOptionPane.showMessageDialog(this, "RED Kart WINS!", "Winner", JOptionPane.INFORMATION_MESSAGE);
                message = "RED Kart WINS! Press R to Restart";
                gameOver = true;
                timer.stop();
            }
        }
        if (kart2LapStarted && kart2Y >= 550 && kart2X <= 160) {
            kart2Lap++;
            kart2LapStarted = false;
            if (kart2Lap == TOTAL_LAPS) {
                JOptionPane.showMessageDialog(this, "BLUE Kart WINS!", "Winner", JOptionPane.INFORMATION_MESSAGE);
                message = "BLUE Kart WINS! Press R to Restart";
                gameOver = true;
                timer.stop();
            }
        }
    }

    // Move karts based on key presses
    private void moveKarts() {
        if (!gameOver && !isPaused && !countdownActive) {
            if (pressedKeys.contains(KeyEvent.VK_W)) {
                kart1Y -= MOVE_DISTANCE;
                kart1DirectionIndex = 8;
            }
            if (pressedKeys.contains(KeyEvent.VK_S)) {
                kart1Y += MOVE_DISTANCE;
                kart1DirectionIndex = 0;
            }
            if (pressedKeys.contains(KeyEvent.VK_A)) {
                kart1X -= MOVE_DISTANCE;
                kart1DirectionIndex = 4;
            }
            if (pressedKeys.contains(KeyEvent.VK_D)) {
                kart1X += MOVE_DISTANCE;
                kart1DirectionIndex = 12;
            }

            if (pressedKeys.contains(KeyEvent.VK_UP)) {
                kart2Y -= MOVE_DISTANCE;
                kart2DirectionIndex = 8;
            }
            if (pressedKeys.contains(KeyEvent.VK_DOWN)) {
                kart2Y += MOVE_DISTANCE;
                kart2DirectionIndex = 0;
            }
            if (pressedKeys.contains(KeyEvent.VK_LEFT)) {
                kart2X -= MOVE_DISTANCE;
                kart2DirectionIndex = 4;
            }
            if (pressedKeys.contains(KeyEvent.VK_RIGHT)) {
                kart2X += MOVE_DISTANCE;
                kart2DirectionIndex = 12;
            }
        }
        checkCollisions();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!showMenu) moveKarts();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (showMenu && e.getKeyCode() == KeyEvent.VK_ENTER) {
            showMenu = false;
            countdownActive = true;
            countdownStartTime = System.currentTimeMillis();
            repaint();
            timer.start();
            return;
        }

        if (e.getKeyCode() == KeyEvent.VK_Q) System.exit(0);
        if (gameOver && e.getKeyCode() == KeyEvent.VK_R) {
            resetGame();
            return;
        }
        if (e.getKeyCode() == KeyEvent.VK_P) {
            isPaused = !isPaused;
            repaint();
            return;
        }
        pressedKeys.add(e.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent e) {
        pressedKeys.remove(e.getKeyCode());
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    // Reset all values to start again
    private void resetGame() {
        kart1X = START_X1;
        kart1Y = START_Y1;
        kart2X = START_X2;
        kart2Y = START_Y2;
        kart1DirectionIndex = kart2DirectionIndex = 12;
        kart1Lap = kart2Lap = 0;
        kart1LapStarted = kart2LapStarted = false;
        message = "";
        gameOver = false;
        isPaused = false;
        countdownActive = true;
        countdownStartTime = System.currentTimeMillis();
        pressedKeys.clear();
        timer.start();
        repaint();
    }
}