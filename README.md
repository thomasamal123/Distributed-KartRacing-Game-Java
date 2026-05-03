
Instructions:

Part 1 - Spinning Karts:
------------------------
To run the spinning animation from Part A:
1. Open PARTA.java
2. Make sure image assets (16 rotated kart images) are in the correct folder.
3. Compile and run PARTA.java
4. A window will show two karts spinning side by side.

Part 2 - Local Kart Game:
-------------------------
To run the local kart racing game (Part B):
1. Open Main.java
2. Make sure GamePanel.java is in the same package.
3. Ensure all images (kart_red, kart_blue) are in the "assets" folder.
4. Run Main.java
5. Press ENTER to start the race. Use WASD for red kart, arrow keys for blue kart.
6. Game has lap tracking, collisions, countdown, and winner message.

Part 3 - Multiplayer (Distributed Game):
----------------------------------------
To test the multiplayer version (Part C):

1. Open GameServer.java and run it first.
   - It will start listening on port 5000
2. Then, open GameClient.java and run it on the same or another terminal.
   - It connects to the server and shows a game window.
3. Karts will move automatically from server updates.
4. GameState.java and GameStateBroadcaster.java should also be included for syncing state.

Make sure all Java files are in the same package and the server is started before the client.
