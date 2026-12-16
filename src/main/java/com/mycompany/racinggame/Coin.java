package com.mycompany.racinggame;

import java.awt.*;

public class Coin extends GameObject {

    int speed;

    public Coin(int x, int y, int speed) {
        super(x, y);
        this.speed = speed;
    }

    public void update() {
        y += speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(x, y, 20, 20);
    }
}