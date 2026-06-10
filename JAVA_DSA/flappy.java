import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;


public class flappy implements ActionListener, KeyListener {

    // Window
    JFrame frame;
    DrawPanel panel;

    // Game variables
    int birdY = 200;
    int velocity = 0;
    int score = 0;
    boolean gameOver = false;

    Timer timer;

    ArrayList<Rectangle> pipes;
    int pipeSpeed = 5;
    int pipeGap = 150;
    Random rand;

    public flappy() {
        frame = new JFrame("Flappy Bird Java");
        panel = new DrawPanel();

        frame.add(panel);
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.addKeyListener(this);

        rand = new Random();
        pipes = new ArrayList<>();
        addPipe();

        timer = new Timer(20, this); // calls actionPerformed every 20ms
        timer.start();
    }

    // Add pipe
    void addPipe() {
        int height = rand.nextInt(300) + 50;
        pipes.add(new Rectangle(400, 0, 50, height)); // top pipe
        pipes.add(new Rectangle(400, height + pipeGap, 50, 600 - height - pipeGap)); // bottom pipe
    }

    // Game update
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            velocity += 1; // gravity
            birdY += velocity;

            // Move pipes
            for (Rectangle pipe : pipes) {
                pipe.x -= pipeSpeed;
            }

            // Add new pipes
            if (pipes.get(pipes.size() - 1).x < 200) {
                addPipe();
            }

            // Remove off-screen pipes
            pipes.removeIf(pipe -> pipe.x + pipe.width < 0);

            // Collision detection
            for (Rectangle pipe : pipes) {
                if (new Rectangle(100, birdY, 30, 30).intersects(pipe)) {
                    gameOver = true;
                }
            }

            // Check ground and ceiling
            if (birdY > 570 || birdY < 0) {
                gameOver = true;
            }

            // Update score
            for (Rectangle pipe : pipes) {
                if (pipe.x + pipe.width == 100) {
                    score++;
                }
            }

            panel.repaint();
        }
    }

    // Key events
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            velocity = -10; // flap
            if (gameOver) {
                resetGame();
            }
        }
    }

    void resetGame() {
        birdY = 200;
        velocity = 0;
        score = 0;
        pipes.clear();
        addPipe();
        gameOver = false;
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    // Drawing panel
    class DrawPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.cyan);
            g.fillRect(0, 0, getWidth(), getHeight());

            // Draw bird
            g.setColor(Color.red);
            g.fillRect(100, birdY, 30, 30);

            // Draw pipes
            g.setColor(Color.green);
            for (Rectangle pipe : pipes) {
                g.fillRect(pipe.x, pipe.y, pipe.width, pipe.height);
            }

            // Draw score
            g.setColor(Color.black);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 30);

            if (gameOver) {
                g.setFont(new Font("Arial", Font.BOLD, 40));
                g.drawString("Game Over", 80, 300);
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        new flappy();
    }
}
