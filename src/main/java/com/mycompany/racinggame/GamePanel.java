package com.mycompany.racinggame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    // ================= VARIABLES =================

    private Timer timer;

    private int playerX = 220;
    private final int playerY = 540;

    private int score = 0;
    private int coins = 0;
    private int speed = 6;

    private boolean gameOver = false;

    private String playerName;

    private int roadY = 0;

    private Random random = new Random();

    private ArrayList<Rectangle> enemies = new ArrayList<>();
    private ArrayList<Rectangle> coinList = new ArrayList<>();


    // ================= CONSTRUCTOR =================

    public GamePanel(String playerName) {

        this.playerName = playerName;

        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(20, this);
        timer.start();

        spawnObjects();
    }


    // ================= DRAW =================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Sky
        g.setColor(new Color(135,206,235));
        g.fillRect(0,0,500,700);

        // Grass Left
        g.setColor(new Color(34,139,34));
        g.fillRect(0,0,100,700);

        // Grass Right
        g.fillRect(400,0,100,700);

        // Road
        g.setColor(Color.DARK_GRAY);
        g.fillRect(100,0,300,700);

        // Road Borders
        g.setColor(Color.WHITE);
        g.fillRect(100,0,5,700);
        g.fillRect(395,0,5,700);

        // Lane Lines
        g.setColor(Color.YELLOW);

        for(int i=0;i<10;i++){

            g.fillRect(247,(i*80+roadY)%800,6,40);

        }

        // Trees
        for(int i=0;i<7;i++){

            int y=(i*120+roadY)%800;

            // Left
            g.setColor(new Color(139,69,19));
            g.fillRect(40,y,10,30);

            g.setColor(Color.GREEN);
            g.fillOval(25,y-20,40,40);

            // Right
            g.setColor(new Color(139,69,19));
            g.fillRect(450,y,10,30);

            g.setColor(Color.GREEN);
            g.fillOval(435,y-20,40,40);

        }

        // Player Car
        drawPlayerCar(g);

        // Enemy Cars
        for(Rectangle r : enemies){

            drawEnemyCar(g,r.x,r.y);

        }

        // Coins
        g.setColor(Color.YELLOW);

        for(Rectangle c : coinList){

            g.fillOval(c.x,c.y,20,20);

        }

        // HUD
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial",Font.BOLD,18));

        g.drawString("Player : "+playerName,10,25);
        g.drawString("Score : "+score,10,50);
        g.drawString("Coins : "+coins,10,75);

        // Game Over
        if(gameOver){

            g.setColor(new Color(0,0,0,180));
            g.fillRect(0,0,500,700);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial",Font.BOLD,34));

            g.drawString("GAME OVER",130,250);

            g.setFont(new Font("Arial",Font.PLAIN,22));

            g.drawString("Final Score : "+score,150,300);
            g.drawString("Coins : "+coins,180,335);

        }

    }    // ================= GAME LOOP =================

    @Override
    public void actionPerformed(ActionEvent e) {

        if (gameOver) {
            return;
        }

        // Road animation
        roadY += speed;

        if (roadY >= 80) {
            roadY = 0;
        }

        // Score increase
        score++;

        // Every 500 score increase speed
        if (score % 500 == 0) {
            speed++;
        }

        Rectangle player =
                new Rectangle(playerX, playerY, 50, 90);

        // ================= ENEMY =================

        for (Rectangle enemy : enemies) {

            enemy.y += speed;

            // Collision
            if (enemy.intersects(player)) {

                timer.stop();

                gameOver = true;

                int choice = JOptionPane.showOptionDialog(
                        this,
                        "GAME OVER!\n\n"
                        + "Player : " + playerName
                        + "\nScore : " + score
                        + "\nCoins : " + coins,
                        "Racing Game",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        new String[]{"Restart", "Exit"},
                        "Restart");

                if (choice == JOptionPane.YES_OPTION) {

                    JFrame frame =
                            (JFrame) SwingUtilities.getWindowAncestor(this);

                    frame.dispose();

                    new GameFrame(playerName);

                } else {

                    System.exit(0);

                }

                return;
            }

            // Respawn Enemy
            if (enemy.y > 700) {

                enemy.y = -200;

                int lane = random.nextInt(3);

                if (lane == 0)
                    enemy.x = 130;

                if (lane == 1)
                    enemy.x = 220;

                if (lane == 2)
                    enemy.x = 310;

            }

        }

        // ================= COINS =================

        for (Rectangle coin : coinList) {

            coin.y += speed;

            if (coin.intersects(player)) {

                coins++;

                coin.y = -300;

                int lane = random.nextInt(3);

                if (lane == 0)
                    coin.x = 145;

                if (lane == 1)
                    coin.x = 235;

                if (lane == 2)
                    coin.x = 325;

            }

            if (coin.y > 700) {

                coin.y = -300;

                int lane = random.nextInt(3);

                if (lane == 0)
                    coin.x = 145;

                if (lane == 1)
                    coin.x = 235;

                if (lane == 2)
                    coin.x = 325;

            }

        }

        repaint();

    }// ================= SPAWN OBJECTS =================

private void spawnObjects() {

    // Enemy cars
    for (int i = 0; i < 3; i++) {

        int lane = random.nextInt(3);
        int x = 0;

        if (lane == 0) x = 130;
        if (lane == 1) x = 220;
        if (lane == 2) x = 310;

        enemies.add(new Rectangle(x, -i * 250, 50, 90));
    }

    // Coins
    for (int i = 0; i < 5; i++) {

        int lane = random.nextInt(3);
        int x = 0;

        if (lane == 0) x = 145;
        if (lane == 1) x = 235;
        if (lane == 2) x = 325;

        coinList.add(new Rectangle(x, -i * 180, 20, 20));
    }
}


// ================= DRAW PLAYER CAR =================

private void drawPlayerCar(Graphics g) {

    g.setColor(Color.RED);

    // body
    g.fillRect(playerX, playerY, 50, 90);

    // windows
    g.setColor(Color.BLACK);
    g.fillRect(playerX + 10, playerY + 10, 30, 20);

    // lights
    g.setColor(Color.YELLOW);
    g.fillRect(playerX + 5, playerY + 80, 8, 5);
    g.fillRect(playerX + 37, playerY + 80, 8, 5);
}


// ================= DRAW ENEMY CAR =================

private void drawEnemyCar(Graphics g, int x, int y) {

    g.setColor(Color.BLUE);

    // body
    g.fillRect(x, y, 50, 90);

    // windows
    g.setColor(Color.BLACK);
    g.fillRect(x + 10, y + 10, 30, 20);

    // lights
    g.setColor(Color.WHITE);
    g.fillRect(x + 5, y, 8, 5);
    g.fillRect(x + 37, y, 8, 5);
}


// ================= KEY CONTROLS =================

@Override
public void keyPressed(KeyEvent e) {

    int key = e.getKeyCode();

    if (gameOver) return;

    // Left
    if (key == KeyEvent.VK_LEFT) {

        if (playerX > 130) {
            playerX -= 90;
        }
    }

    // Right
    if (key == KeyEvent.VK_RIGHT) {

        if (playerX < 310) {
            playerX += 90;
        }
    }
}

@Override
public void keyReleased(KeyEvent e) { }

@Override
public void keyTyped(KeyEvent e) { }// ================= RESET GAME =================

private void resetGame() {

    playerX = 220;
    score = 0;
    coins = 0;
    speed = 6;
    roadY = 0;
    gameOver = false;

    enemies.clear();
    coinList.clear();

    spawnObjects();

    timer.start();
}
}