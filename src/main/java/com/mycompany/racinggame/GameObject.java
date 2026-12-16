package com.mycompany.racinggame;

import java.awt.Graphics;

public abstract class GameObject {

    int x, y;

    public GameObject(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract void update();
    public abstract void draw(Graphics g);
}