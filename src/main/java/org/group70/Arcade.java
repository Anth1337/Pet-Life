package org.group70;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Arcade {

    private JFrame frame;
    private JButton back, twentyOne, digGame, dice;
    private DigGame digGameFrame;
    private TwentyOne twentyOneFrame;
    private DiceGame diceGameFrame;
    private Pet pet;

    public Arcade(Pet pet) {
        this.pet = pet;
        initialize();
    }

    public void initialize() {
        // Initialize JFrame
        frame = new JFrame();
        frame.setTitle("Pet Life");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Back button
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        back = new JButton("Back");
        topPanel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });
        frame.add(topPanel, BorderLayout.NORTH);

        // Twenty One button
        twentyOne = new JButton("Twenty One");
        twentyOne.setPreferredSize(new Dimension(150, 200));
        twentyOne.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                twentyOneFrame = new TwentyOne();
                twentyOneFrame.playGame(null);
                frame.dispose();
            }
        });

        // Dig Game button
        digGame = new JButton("Dig Game");
        digGame.setPreferredSize(new Dimension(150, 200));
        digGame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                digGameFrame = new DigGame();
                frame.dispose();
            }
        });

        // Dice button
        dice = new JButton("Dice");
        dice.setPreferredSize(new Dimension(150, 200));
        dice.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                diceGameFrame = new DiceGame();
                diceGameFrame.playGame(null);
                frame.dispose();
            }
        });

        // Center panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.X_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 30, 50, 30)); // top, left, bottom, right

        centerPanel.add(Box.createHorizontalGlue());
        centerPanel.add(twentyOne);
        centerPanel.add(Box.createHorizontalStrut(30));
        centerPanel.add(digGame);
        centerPanel.add(Box.createHorizontalStrut(30));
        centerPanel.add(dice);
        centerPanel.add(Box.createHorizontalGlue());

        frame.add(centerPanel, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}
