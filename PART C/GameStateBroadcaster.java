// GameStateBroadcaster.java
// This class runs on the server to send updated GameState as JSON to all connected clients


package racinggame;

import com.google.gson.Gson;
import java.util.List;

public class GameStateBroadcaster extends Thread {
    private final List<GameServer.ClientHandler> clients; // All connected clients
    private final GameState gameState; // Shared game state
    private final Gson gson = new Gson(); // Used to convert game state to JSON

    public GameStateBroadcaster(List<GameServer.ClientHandler> clients, GameState gameState) {
        this.clients = clients;
        this.gameState = gameState;
    }

    @Override
    public void run() {
        System.out.println("[SERVER] GameState broadcaster started...");

        while (true) {
            try {
                // Convert the current GameState into JSON string
                String json = gson.toJson(gameState);

                // Send JSON to all connected clients
                for (GameServer.ClientHandler client : clients) {
                    if (client.getWriter() != null) {
                        client.getWriter().println(json);
                    }
                }

                Thread.sleep(100); // Wait 100 ms before sending again (like game loop)
            } catch (Exception e) {
                System.out.println("[SERVER] Broadcast error: " + e.getMessage());
            }
        }
    }
}
