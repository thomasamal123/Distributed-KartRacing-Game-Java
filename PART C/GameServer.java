// GameServer.java -
// This class accepts clients, updates GameState, simulates kart movement, and sends JSON

package racinggame;

import java.io.*;
import java.net.*;
import java.util.*;
import com.google.gson.Gson;

public class GameServer {
    public static final int PORT = 5000;
    public static List<ClientHandler> clients = new ArrayList<>();

    // Start both karts at correct position, direction 12 (facing right), lap 0
    public static GameState gameState = new GameState(360, 500, 360, 550, 12, 12, 0, 0, false, "");

    public static void main(String[] args) {
        System.out.println("[SERVER] Starting Game Server...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("[SERVER] Listening on port " + PORT);

            // Start separate thread to simulate game logic updates (like movement)
            Thread gameLoop = new Thread(() -> {
                try {
                    while (true) {
                        gameState.kart1X += 2; // RED kart moves slowly
                        gameState.kart2X += 1; // BLUE kart slower

                        // Optional reset to loop karts if they go off-screen
                        if (gameState.kart1X > 760) gameState.kart1X = 50;
                        if (gameState.kart2X > 760) gameState.kart2X = 50;

                        Thread.sleep(100); // Update every 100 ms
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
            gameLoop.start();

            // Accept clients forever
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("[SERVER] Client connected: " + clientSocket.getInetAddress());

                ClientHandler clientHandler = new ClientHandler(clientSocket);
                clients.add(clientHandler);
                clientHandler.start(); // Start thread to send GameState
            }
        } catch (IOException e) {
            System.out.println("[SERVER] Error: " + e.getMessage());
        }
    }

    // Thread to handle sending JSON to one client
    static class ClientHandler extends Thread {
        private Socket socket;
        private PrintWriter out;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public PrintWriter getWriter() {
            return out;
        }

        @Override
        public void run() {
            try {
                out = new PrintWriter(socket.getOutputStream(), true);
                Gson gson = new Gson();

                while (true) {
                    // Convert GameState to JSON
                    String json = gson.toJson(gameState);
                    out.println(json); // Send to this client

                    //  Logging for your assignment
                    System.out.println("[SERVER] Broadcasting GameState to clients...");

                    Thread.sleep(100); // Wait before sending next update
                }
            } catch (Exception e) {
                System.out.println("[SERVER] Client handler error: " + e.getMessage());
            }
        }
    }
}
