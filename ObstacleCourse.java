import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class ObstacleCourse extends JPanel implements ActionListener, KeyListener, MouseListener {
    //Timer to maintain maintain and update game animations
    private Timer timer;
    private int player = 250;
    private int velocity = 0;
    private boolean isJumping = false;
    private int[] obstacle = new int[10]; // Creating an empty array of obstacles
    private int[] obstacleHeight = new int[10]; //Creating an empty array of heights for each obstacle
    private Color[] obstacleColors = new Color[10]; // Creating an empty array of colors for each obstacle
    private boolean gameOver = false;
    private int score = 0;
    private Random rand = new Random();

    // Creating the program for Obstacle Course
    public ObstacleCourse() { 
        timer = new Timer(20, this);
        timer.start();
        setFocusable(true);
        addKeyListener(this);
        addMouseListener(this);

        //Creating the frame of the game
        JFrame frame = new JFrame("Obstacle Course"); 
        frame.add(this);
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        //Creating each of the 10 obstacles and setting their heights and random colors
        for (int i = 0; i < 10; i++) { 
            obstacle[i] = 700 + i * 400 + rand.nextInt(50);
            obstacleHeight[i] = 20; 
            obstacleColors[i] = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
        }
    }

    // Method to create the actual graphics
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draws and colors the main frame
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 16));

        // Draws the text to give instructions
        g.drawString("Left Click to Begin", 600, 100);
        g.drawString("Space Bar to Jump", 600, 120);

        // Draws player stick figure
        g.setColor(Color.BLUE);
        g.fillOval(60, player - 20, 10, 10);  // Draws Head
        g.drawLine(65, player - 10, 65, player + 20); // Draws Body
        g.drawLine(65, player, 55, player + 10); // Draws Left arm
        g.drawLine(65, player, 75, player + 10); // Draws Right arm
        g.drawLine(65, player + 20, 55, player + 30); // Draws Left leg
        g.drawLine(65, player + 20, 75, player + 30); // Draws Right leg

        // Draws each of the obstacles
        for (int i = 0; i < 10; i++) {
            g.setColor(obstacleColors[i]);
            g.fillRect(obstacle[i], 270 - obstacleHeight[i], 30, obstacleHeight[i]);
        }

        // Prints the text if the game ends
        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Game Over! Your score is " + score, 200, 150);
        }
    }

    // ActionListener for game updates
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            for (int i = 0; i < 10; i++) {
                obstacle[i] -= 5;
                if (obstacle[i] < -30) {
                    obstacle[i] = 700 + rand.nextInt(500);
                    score += 5;
                }

                // Collision detection code
                if (new Rectangle(60, player - 20, 10, 50).intersects(new Rectangle(obstacle[i], 270 - obstacleHeight[i], 30, obstacleHeight[i]))) {
                    gameOver = true;
                    timer.stop();
                }
            }

            // Position update for each jump
            if (isJumping) {
                player += velocity;
                velocity += 1;
                if (player >= 250) {
                    player = 250;
                    isJumping = false;
                    velocity = 0;
                }
            }

            repaint();
        }
    }

    //Keylistener for jumping
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && !isJumping && !gameOver) {
            isJumping = true;
            velocity = -10;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}

    // MouseListener for restarting the game
    @Override
    public void mouseClicked(MouseEvent e) {
        if (gameOver) {
            gameOver = false;
            score = 0;
            for (int i = 0; i < 10; i++) {
                obstacle[i] = 700 + i * 400 + rand.nextInt(50);
            }
            player = 250;
            timer.start();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {}
    @Override
    public void mouseReleased(MouseEvent e) {}
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
}
