# Monster Clicker Adventure

![Title Screen](https://i.imgur.com/F2NJyFN.png)

**Monster Clicker Adventure** is a retro-styled idle RPG built with Java 21 and JavaFX. Journey through lush pixel-art environments, battle waves of unique enemies, and upgrade your gear to become the ultimate monster hunter.

Developed by **ADJ Group** as a comprehensive software engineering capstone project.

---

## Gameplay Features

*   **Massive Bestiary:** Fight your way through over 50 unique monsters and challenge 11 difficult bosses.
*   **Level Progression:** Traverse through 10 distinct levels, each with its own environment and difficulty scaling.
*   **Shop System:** Spend your hard-earned gold on weapon upgrades (Tier 1-3) to increase your click damage.
*   **Save & Load:** Features a robust persistence system using JSON and file handling, allowing you to save your progress (Gold, Level, Damage) and resume later.
*   **Audio Engine:** Custom audio manager handling background music loops and dynamic sound effects.
*   **Animations:** Smooth sprite animations for idle states, attacks, and enemy deaths.
*   **Settings:** Adjustable volume controls for Master, Music, and Sound Effects.

---

## Gallery

### Main Gameplay
![Gameplay](https://i.imgur.com/MRQHZ0M.png)

### Shop and Settings
<table>
  <tr>
    <td align="center">
      <img src="https://i.imgur.com/TdTGYBF.png" alt="Shop UI" width="400"/>
      <br />
      <b>Item Shop</b>
    </td>
    <td align="center">
      <img src="https://i.imgur.com/2rzjHHu.png" alt="Settings UI" width="400"/>
      <br />
      <b>Settings Menu</b>
    </td>
  </tr>
</table>

---

## Technology Stack

### Core Development
*   **Language:** Java JDK 21 (Azul Zulu)
*   **Framework:** JavaFX (Modular)
*   **Build Tool:** Gradle
*   **IDE:** IntelliJ IDEA

### Asset Pipeline & Automation
*   **Custom Python Tooling:** We developed custom Python scripts to automate the asset pipeline:
    *   **Nearest Neighbor Upscaler:** Automatically resizes pixel art assets without blurring.
    *   **GIF Maker:** Converts sprite sheets into animated GIFs for the JavaFX UI.
*   **Design:** Adobe Photoshop
*   **Fonts:** Custom Pixel Font by m5x7

---

## How to Run

### Prerequisites
*   Java JDK 21 or higher.

### Running from Source
1.  Clone the repository:
    ```bash
    git clone https://github.com/joshuazhang447/monster-clicker-adventure.git
    ```
2.  Navigate to the directory:
    ```bash
    cd monster-clicker-adventure
    ```
3.  Run with Gradle:
    ```bash
    ./gradlew run
    ```

### Building the Executable (Windows)
To create a standalone .exe file:
```bash
./gradlew jpackage
```
The output file will be located in the `build/jpackage/` directory.

---

## Development Team (ADJ Group)

Estimated development time: 60+ Hours

| Developer | Roles & Contributions |
| :--- | :--- |
| **Adam Larsh** | **Logic & Systems**<br>Level Populator & Regular Classes, Main Game Logic Loop, Save/Load Persistence Logic, Scene Linking & Debugging. |
| **Dillon Bell** | **UI & Player Systems**<br>Player Class Implementation, Audio Manager & SFX, Start Menu, Shop UI, End Screen, Settings Functionality. |
| **Joshua Zhang** | **Assets & Animation**<br>Monster & Boss Logic (50+ entities), Animation Library Implementation, Custom Python Asset Tools, Credits Animation. |

---

## Credits & Assets

![Credits](https://i.imgur.com/LEbEj5Z.png)


Copyright 2025 ADJ Group. All Rights Reserved.
