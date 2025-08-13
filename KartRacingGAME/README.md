# Distributed Kart Racing Game – Java

A 3-part Java project showcasing animation, local multiplayer kart racing, and a distributed multiplayer game. Built with object-oriented design and socket programming for real-time gameplay.

---

## 📂 Project Structure

```
DISTRIBUTED_PROGRAMING_GIT/
│
├── KartRacingGAME/
│   ├── assets/               # Kart images (red & blue, multiple angles)
│   └── src/racinggame/       # Java source files for all parts
│
├── PART A/                   # Spinning Karts animation
├── PART B/                   # Local multiplayer kart racing
├── PART C/                   # Distributed multiplayer kart racing
└── README.txt                # Setup & usage instructions
```

---

## 🕹 Features

### **Part A – Spinning Karts**
- Simple animation of two karts spinning side by side.
- Uses pre-rendered rotated sprites for smooth animation.

### **Part B – Local Kart Racing**
- Two-player split controls (Red kart: `WASD`, Blue kart: Arrow keys).
- Lap tracking, countdown timer, collisions, and winner announcement.

### **Part C – Distributed Multiplayer**
- Client-server architecture using Java Sockets.
- Server (`GameServer.java`) maintains game state and broadcasts updates.
- Clients (`GameClient.java`) render gameplay in real time.

## Gameplay Videos
- [Gameplay Video 1](https://drive.google.com/file/d/1xJ0WMh-A3c3h08T4Jk4DkyMurkgPYFV8/view?usp=sharing)
- [Gameplay Video 2](https://drive.google.com/file/d/1ttM5btjPS4fAILfm28wv2WbbeeOKU9ED/view?usp=sharing)


---

## 🚀 How to Run

### **Part A – Spinning Karts**
```bash
javac PARTA.java
java PARTA
```

### **Part B – Local Multiplayer**
```bash
javac Main.java
java Main
```
**Controls:**  
- Red Kart → `WASD`  
- Blue Kart → Arrow keys  

### **Part C – Distributed Multiplayer**
1. **Run the server**:
```bash
javac GameServer.java
java GameServer
```
2. **Run the client(s)**:
```bash
javac GameClient.java
java GameClient
```
3. Multiple clients can join for real-time multiplayer racing.

---

## 🛠 Requirements
- Java 8+
- Assets folder must be in the same directory as compiled classes.
- For Part C, all players must be on the same network or port-forwarded.

---

## 📜 License
Free to use for educational and non-commercial purposes.
