package org.group70;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class DigGame {
    private JFrame frame;
    private JPanel rightPanel, topPanel;
    private JLabel score;
    private int[][] gameGrid;
    private JButton exit;
    
    public DigGame() {
        initialize();
    }
    //Initializes the frame 
    public void initialize() {
        //Opens Frame
        frame = new JFrame();
        frame.setTitle("Pet Life");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
    
        
        //Add score to Frame
        rightPanel = new JPanel();
        rightPanel.setLayout(new GridBagLayout()); 
        score = new JLabel("Current Score: \n");
        GridBagConstraints gbcScore = new GridBagConstraints();
        gbcScore.gridx = 0;
        gbcScore.gridy = 0;
        gbcScore.anchor = GridBagConstraints.PAGE_START;
        gbcScore.insets = new Insets(-100, 0, 0, 0);
    
        rightPanel.add(score, gbcScore);
        frame.add(rightPanel, BorderLayout.EAST);

        //Add Button to frame
        topPanel = new JPanel();
        exit = new JButton("Exit with items earned");
        GridBagConstraints gbcExit= new GridBagConstraints();
        gbcScore.gridx = 0;
        gbcScore.gridy = 0;
        gbcScore.anchor = GridBagConstraints.PAGE_START;
        gbcScore.insets = new Insets(0, 0, 0, 0);

        topPanel.add(exit, gbcExit, FlowLayout.LEFT);
        frame.add(topPanel, BorderLayout.WEST);

        //Add the game grid
    }


    public void show() {
        this.frame.setVisible(true);
    }
}
