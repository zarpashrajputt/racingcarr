package com.mycompany.racinggame;

import javax.swing.*;

public class LoginFrame extends JFrame {

    JTextField nameField;

    public LoginFrame() {

        setTitle("Racing Game Login");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l = new JLabel("Enter Name:");
        l.setBounds(150, 50, 200, 30);
        add(l);

        nameField = new JTextField();
        nameField.setBounds(100, 100, 200, 30);
        add(nameField);

        JButton start = new JButton("START");
        start.setBounds(130, 150, 120, 40);
        add(start);

        JButton exit = new JButton("EXIT");
        exit.setBounds(130, 200, 120, 40);
        add(exit);

        start.addActionListener(e -> {
            String name = nameField.getText();
            if (name.isEmpty()) name = "Player";

            new GameFrame(name);
            dispose();
        });

        exit.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
        setVisible(true);
    }
}