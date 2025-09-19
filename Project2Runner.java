public class Project2Runner {
    
    /*
     * Name: Areej Ubaid
     * Student ID: 501296011
     * 
     ******** Project Description ********
     * 
     * This game is a simple one by the name "Obstacle Course" 
     * that has a blue stiick figure jumping over obstacles that
     * come in its way. Crossing each obstacle is worth 5 points.
     * The player jumps using the space bar and the game ends when a 
     * collision occurs. At the end, the player's total score is displayed.
     * 
     ******** Swing Requirement ********
     *
     * (All the line references are from the Obstacle Course File)
     * The game satisfies the Swing requirements by creating the game window
     * using JFrame (line 28). It uses JPanel to create the graphics like 
     * obstacles and player (line 43 onwards). A Timer has been used to keep the 
     * game and animation updated (line 21).
     * 
     ******** 2D Graphics Requirement ********
     *
     * (All the line references are from the Obstacle Course File)
     * JPanel is used to draw the player character, obstacles, the background,
     * and the text for displaying instructions as well as indicating when
     * the game ends and the total score at the end. The JPanel is defined on 
     * line 6 and paintCOmponent is used to draw all the graphics (line 43 onwards).
     * 
     ******** Event Listener Requirement ********
     * (All the line references are from the Obstacle Course File)
     * Both ActionListener and MouseListener are used. The ActionListener is used
     * for game updates (line 81). The mouse listener
     * is used to restart the game (line 25 and 128). Moreover, a KeyListener
     * is used to take jump inputs from the player (line 24 and 114).
     */

    public static void main(String[] args) {
        new ObstacleCourse();
    }
}
