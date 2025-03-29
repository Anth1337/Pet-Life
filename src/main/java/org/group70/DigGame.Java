package org.group70;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * <p>
 *     This class represents a game the user can play with their pet in which the
 *     player clicks on grid tiles that can either contain food, a gift or a bomb.
 * </p>
 */

public class DigGame {
    private JFrame frame;
    private JPanel rightPanel, topPanel;
    private JLabel score;
    private DigSquare[][] gameGrid;
    private JButton[][] buttons;
    private JButton exit;

    /**
    * Constructor.
    */
    public DigGame() {
        initialize();
    }

    /**
    * Creates the grid, including what each tile contains.
    */
    public void initialize() {
        //Creates JFrame
        frame = new JFrame();
        frame.setTitle("Pet Life");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Top panel with Exit button
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        exit = new JButton("Exit with items earned");
        topPanel.add(exit);
        frame.add(topPanel, BorderLayout.NORTH);

        // Right panel with score
        rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBorder(new EmptyBorder(30, 10, 10, 10));
        score = new JLabel("Current Score: \n");
        GridBagConstraints gbcScore = new GridBagConstraints();
        gbcScore.gridx = 0;
        gbcScore.gridy = 0;
        gbcScore.anchor = GridBagConstraints.PAGE_START;
        rightPanel.add(score, gbcScore);
        frame.add(rightPanel, BorderLayout.EAST);

        // Center panel for grid at bottom-left
        JPanel centerPanel = new JPanel(new BorderLayout());
        JPanel gridPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        JPanel bottomLeftWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));

        gameGrid = new DigSquare[4][4];
        buttons = new JButton[4][4];

        Random rand = new Random();

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                JButton squareButton = new JButton();
                squareButton.setBackground(Color.LIGHT_GRAY);
                squareButton.setOpaque(true);
                squareButton.setBorderPainted(false);
                squareButton.setFocusPainted(false);
                squareButton.setPreferredSize(new Dimension(80, 80));

                // Randomize tile type
                int roll = rand.nextInt(100);
                int value;
                if (roll < 20) {
                    value = 4;
                } else if (roll < 65) {
                    value = 1;
                } else if (roll < 87) {
                    value = 2;
                } else {
                    value = 3;
                }

                gameGrid[row][col] = new DigSquare(value);
                buttons[row][col] = squareButton;

                int r = row;
                int c = col;
                squareButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String labelText = gameGrid[r][c].getLabel();
                        System.out.println("Clicked: " + labelText);
                    }
                });

                gridPanel.add(squareButton);
            }
        }

        bottomLeftWrapper.add(gridPanel);
        centerPanel.add(bottomLeftWrapper, BorderLayout.SOUTH);
        frame.add(centerPanel, BorderLayout.CENTER);
    }

    /**
    * Sets the frame to be visible
    */
    public void show() {
        frame.setVisible(true);
    }
}