package com.mycompany.racinggame;

import java.awt.*;

public class EnemyCar extends GameObject {

    int speed;

    public EnemyCar(int x, int y, int speed) {
        super(x, y);
        this.speed = speed;
    }

    public void update() {
        y += speed;
    }

    public void draw(Graphics g) {

        g.setColor(Color.BLACK);
        g.fillRoundRect(x, y, 50, 90, 15, 15);

        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(x + 10, y + 10, 30, 20);
    }
}