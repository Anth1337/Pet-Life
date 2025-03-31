# Pet Life Game — README

## Description
Pet Life is a Java game that simulates caring for a virtual pet.
Players can feed, play with, and manage their pet while keeping track of stats like happiness and health.
Our game includes multiple mini-games, a save/load system, background music with toggleable volume and mute options, as well as password-protected parental controls to manage playtime and revive pets.

## Required Libraries & Tools
- **Java Development Kit (JDK) 17+**
- **Gson 2.10.1** — for reading/writing JSON files (`settings.json`, `parentalControls.json`, etc.)
- **Swing** (built into Java) — for GUI development

## Building the Software (from source)
1. Make sure Java is installed:
    
    java -version
    javac -version

2. Install Gson:
    - Download `gson-2.10.1.jar` from [https://github.com/google/gson](https://github.com/google/gson)
    - Place it in a `libs/` folder in your project root
    
3. From your root directory, compile:
    
    javac -cp ".:libs/gson-2.10.1.jar" src/main/java/org/group70/*.java
    

## Running the Compiled Software

java -cp ".:libs/gson-2.10.1.jar:src/main/java" org.group70.Main

This will open the main game window and start background music.

## User Guide
### Main Menu Options:
- **New Game**: Start a new pet profile
- **Load Game**: Select from three save slots then Pet Game Screen -> Arcade and other screens
- **Tutorial**: Learn how to play the game
- **Parental Controls**: Access controls to set playtime limits and revive pets
- **Exit**: Quit the game

### Settings Panel:
- Toggle background music
- Adjust game volume
- Settings are saved automatically to `settings.json`

## Passwords & Account Info
- **Parental Controls default password:** `parent123`
- No username/login system is implemented

## Accessing Parental Controls
- Navigate from Main Menu → Parental Controls
- Enter the password when prompted
- Allows setting max playtime, reviving pets, and viewing statistics
- Data saved in `parentalControls.json`

## Helpful Notes
- All settings and data files are stored in the same folder as the `.java` files or in a structured `assets/` folder if we used it
- Music file `game_theme.wav` should be placed next to `Music.java` for simplicity
- Easy to customize and extend — designed using modular OOP principles

