import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BALL_RADIUS = 10;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 8;

    private Timer timer;
    private int ballX = WIDTH / 2, ballY = HEIGHT - 30, ballDX = 2, ballDY = -2;
    private int paddleX = (WIDTH - PADDLE_WIDTH) / 2;
    private boolean left, right;

    private Rectangle[] bricks;
    private int remainingBricks;

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(this);

        bricks = new Rectangle[BRICK_ROWS * BRICK_COLUMNS];
        remainingBricks = BRICK_ROWS * BRICK_COLUMNS;

        int brickWidth = WIDTH / BRICK_COLUMNS;
        int brickHeight = 30;

        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                bricks[i * BRICK_COLUMNS + j] = new Rectangle(j * brickWidth, i * brickHeight, brickWidth, brickHeight);
            }
        }

        timer = new Timer(5, this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Draw the ball
        g.setColor(Color.white);
        g.fillOval(ballX - BALL_RADIUS, ballY - BALL_RADIUS, BALL_RADIUS * 2, BALL_RADIUS * 2);

        // Draw the paddle
        g.setColor(Color.green);
        g.fillRect(paddleX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw the bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null) {
                g.setColor(Color.red);
                g.fillRect(bricks[i].x, bricks[i].y, bricks[i].width, bricks[i].height);
            }
        }

        // Draw remaining bricks count
        g.setColor(Color.white);
        g.drawString("Remaining Bricks: " + remainingBricks, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Ball movement
        ballX += ballDX;
        ballY += ballDY;

        // Ball collision with left and right walls
        if (ballX <= BALL_RADIUS || ballX >= WIDTH - BALL_RADIUS) {
            ballDX = -ballDX;
        }

        // Ball collision with top wall
        if (ballY <= BALL_RADIUS) {
            ballDY = -ballDY;
        }

        // Ball collision with the paddle
        if (ballY >= HEIGHT - PADDLE_HEIGHT - BALL_RADIUS && ballX >= paddleX && ballX <= paddleX + PADDLE_WIDTH) {
            ballDY = -ballDY;
        }

        // Ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].intersects(new Rectangle(ballX - BALL_RADIUS, ballY - BALL_RADIUS, BALL_RADIUS * 2, BALL_RADIUS * 2))) {
                ballDY = -ballDY;
                bricks[i] = null; // Remove brick
                remainingBricks--;
            }
        }

        // Ball falls below the screen
        if (ballY > HEIGHT) {
            resetGame();
        }

        // Move the paddle
        if (left && paddleX > 0) {
            paddleX -= 5;
        }
        if (right && paddleX < WIDTH - PADDLE_WIDTH) {
            paddleX += 5;
        }

        repaint();
    }

    private void resetGame() {
        ballX = WIDTH / 2;
        ballY = HEIGHT - 30;
        ballDX = 2;
        ballDY = -2;
        paddleX = (WIDTH - PADDLE_WIDTH) / 2;
        remainingBricks = BRICK_ROWS * BRICK_COLUMNS;
        
        // Reset the bricks
        int brickWidth = WIDTH / BRICK_COLUMNS;
        int brickHeight = 30;
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                bricks[i * BRICK_COLUMNS + j] = new Rectangle(j * brickWidth, i * brickHeight, brickWidth, brickHeight);
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_LEFT) {
            left = true;
        }
        if (keyCode == KeyEvent.VK_RIGHT) {
            right = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_LEFT) {
            left = false;
        }
        if (keyCode == KeyEvent.VK_RIGHT) {
            right = false;
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(gamePanel);
        frame.pack();
        frame.setVisible(true);
    }
}
