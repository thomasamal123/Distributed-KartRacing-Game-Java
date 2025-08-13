// GameState.java
// This class holds the data that will be shared between server and clients.


package racinggame;

public class GameState {
    public int kart1X;
    public int kart1Y;
    public int kart2X;
    public int kart2Y;

    public int kart1Direction;
    public int kart2Direction;

    public int kart1Lap;
    public int kart2Lap;

    public boolean gameOver;
    public String winner;

    // Empty constructor for Gson
    public GameState() {}

    // Optional: Constructor to initialize all at once
    public GameState(int k1x, int k1y, int k2x, int k2y,
                     int k1Dir, int k2Dir, int k1Lap, int k2Lap,
                     boolean over, String winnerMsg) {
        kart1X = k1x;
        kart1Y = k1y;
        kart2X = k2x;
        kart2Y = k2y;
        kart1Direction = k1Dir;
        kart2Direction = k2Dir;
        kart1Lap = k1Lap;
        kart2Lap = k2Lap;
        gameOver = over;
        winner = winnerMsg;
    }
}
