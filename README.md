# Obstacle Course Game

## Project Overview
This project is a simple Java-based 2D game called **"Obstacle Course"**, where the player controls a blue stick figure that jumps over moving obstacles. The goal is to avoid collisions while earning points for each obstacle successfully crossed. The game tracks the score and ends when the player hits an obstacle, allowing the game to be restarted with a mouse click.

## Features
- Stick figure player controlled with the **space bar** for jumping.
- Randomly colored obstacles that move across the screen.
- Score tracking: each obstacle successfully crossed adds 5 points.
- Game over detection with collision detection.
- Ability to restart the game with a mouse click.
- Smooth animations using a timer.

## Classes and Descriptions

### `ObstacleCourse.java`
Handles the game mechanics, graphics, and input.
- **Fields**:
  - Player position and velocity
  - Jumping state
  - Arrays for obstacles, their heights, and colors
  - Game score and game-over state
- **Key Methods**:
  - `paintComponent(Graphics g)` – Draws the player, obstacles, and game text.
  - `actionPerformed(ActionEvent e)` – Updates obstacle positions, handles collisions, and updates jump physics.
  - `keyPressed(KeyEvent e)` – Triggers the player jump when space bar is pressed.
  - `mouseClicked(MouseEvent e)` – Resets the game if it is over.

### `Project2Runner.java`
Main class to launch the game.
- Instantiates the `ObstacleCourse` class to create the game window and start the game loop.

## Installation
1. Ensure Java Development Kit (JDK) is installed.
2. Clone or download the project files.
3. Compile the Java files:
   ```bash
   javac ObstacleCourse.java Project2Runner.java
   ```
4. Run the game:
   ```bash
   java Project2Runner
   ```
## Controls
- Space Bar: Jump
- Left Mouse Click: Restart the game after a collision

## Graphics and Event Listeners
- The game uses Swing components (JFrame, JPanel) to create the window and render graphics
- 2D graphics are drawn using paintComponent(Graphics g), including the stick figure, obstacles, and text.
- Event listeners include:
  - ActionListener for updating the game state.
  - KeyListener for jump controls.
  - MouseListener for restarting the game.

## Example Gameplay
- A blue stick figure jumps over 10 randomly colored obstacles.
- Each successfully crossed obstacle adds 5 points to the score.
- The game ends when the stick figure collides with an obstacle.
- The final score is displayed, and the player can restart by clicking the mouse.
