package com.mycompany.racinggame;

import java.awt.*;

public class PlayerCar extends GameObject {

    public PlayerCar(int x, int y) {
        super(x, y);
    }

    public void update() {
        // movement handled in GamePanel
    }

    public void draw(Graphics g) {

        g.setColor(Color.RED);
        g.fillRoundRect(x, y, 50, 90, 15, 15);

        g.setColor(Color.CYAN);
        g.fillRect(x + 10, y + 10, 30, 20);

        g.setColor(Color.BLACK);
        g.fillOval(x - 5, y + 15, 10, 20);
        g.fillOval(x + 45, y + 15, 10, 20);
        g.fillOval(x - 5, y + 60, 10, 20);
        g.fillOval(x + 45, y + 60, 10, 20);
    }
}