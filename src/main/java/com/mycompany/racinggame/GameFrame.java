package com.mycompany.racinggame;

import javax.swing.*;

public class GameFrame extends JFrame {

    public GameFrame(String name) {

        setTitle("Racing Game");
        setSize(500, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        add(new GamePanel(name)); // SAME PACKAGE

        setLocationRelativeTo(null);
        setVisible(true);
    }
}