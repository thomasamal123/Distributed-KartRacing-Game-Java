// GameClient.java - Multiplayer Client
// This connects to the server, receives JSON GameState, and updates the GamePanelMULTI UI

package racinggame;

import com.google.gson.Gson;
import javax.swing.*;
import java.io.*;
import java.net.*;

public class GameClient {
    public static void main(String[] args) {
        final String SERVER_IP = "localhost"; // Server on same machine
        final int SERVER_PORT = 5000;

        try {
            System.out.println("[CLIENT] Connecting to server...");
            Socket socket = new Socket(SERVER_IP, SERVER_PORT);
            System.out.println("[CLIENT] Connected to server!");

            // UI Setup
            GamePanelMULTI panel = new GamePanelMULTI();
            JFrame frame = new JFrame("Turbo Kart Multiplayer");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // Setup JSON and reader
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Gson gson = new Gson();

            String line;
            while ((line = in.readLine()) != null) {
                try {
                    System.out.println("[CLIENT] Received: " + line);

                    GameState state = gson.fromJson(line, GameState.class);
                    panel.updateGameState(state); // Send data to panel to draw

                    //  print summary
                    System.out.println("RED Kart -> x: " + state.kart1X + ", y: " + state.kart1Y + " | Lap: " + state.kart1Lap);
                    System.out.println("BLUE Kart -> x: " + state.kart2X + ", y: " + state.kart2Y + " | Lap: " + state.kart2Lap);

                    // Show winner
                    if (state.gameOver) {
                        System.out.println(" Game Over! Winner: " + state.winner);
                    }

                } catch (Exception e) {
                    System.out.println("[CLIENT] Invalid JSON received.");
                }
            }

        } catch (IOException e) {
            System.out.println("[CLIENT] Could not connect to server.");
            e.printStackTrace();
        }
    }
}
