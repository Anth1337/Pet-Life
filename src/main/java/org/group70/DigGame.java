package org.group70;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * <p>
 *     This class represents a game the user can play with their pet in which the
 *     player clicks on grid tiles that can either contain food, a gift or a bomb.
 * </p>
 */


public final class DigGame {
    private JFrame frame;
    private JPanel topPanel;
    private DigSquare[][] gameGrid;
    private JButton[][] buttons;
    private JButton exit;
    private ImageIcon rockIcon, giftIcon, foodIcon, bombIcon;
    private Item[] rewards = new Item[16];
    private int index = 0;
    private Arcade returnArcade;
    private Random rand;

    /**
    * Constructor.
    */

    public DigGame() {
        initialize();
    }
    

    /**
    * Adds reward to an array
    * @param reward the reward that will get added to the array
    * @param reset if the player lands on a bomb it resets the array back to null
    */
    public void addRewards(Item reward, Boolean reset){
        if (reset){
            index = 0;
            for (int j = 0; j < rewards.length; j++){
                rewards[j] = null;
            }
        } else {
            rewards[index] = reward;
            index++;
        }
    }
    /**
    * Returns the rewards back to the pets inventory
    */
    public Item[] returnRewards(){
        return rewards;
    }
    /**
    * Creates the grid, including what each tile contains.
    */
    public void initialize() {
        if (frame != null) {
            frame.dispose(); // Close existing frame if restarting
        }
        //initialize JFrame
        frame = new JFrame();
        frame.setTitle("Pet Life");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Adds the exit button to reutrn back to the arcade screen
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        exit = new JButton("Exit with items earned");
        exit.setFocusable(false);
        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                returnArcade = new Arcade();
                frame.dispose();
            }
        });
        topPanel.add(exit);
        frame.add(topPanel, BorderLayout.NORTH);

        // Center panel for grid at bottom-left
        JPanel centerPanel = new JPanel(new BorderLayout());
        JPanel gridPanel = new JPanel(new GridLayout(4, 4, 4, 5));
        JPanel bottomLeftWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));

        gameGrid = new DigSquare[4][4];
        buttons = new JButton[4][4];

        rand = new Random();

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                //creates the buttons to press in the game and provides them with a  graphic
                JButton squareButton = new JButton();
                rockIcon = new ImageIcon("src\\main\\java\\org\\group70\\Textures\\rock.jpg");
                giftIcon = new ImageIcon("src\\main\\java\\org\\group70\\Textures\\gift.png");
                foodIcon = new ImageIcon("src\\main\\java\\org\\group70\\Textures\\food.png");
                bombIcon = new ImageIcon("src\\main\\java\\org\\group70\\Textures\\bomb.png");
                squareButton.setIcon(rockIcon);
                squareButton.setBorderPainted(false);
                squareButton.setFocusPainted(false);
                squareButton.setContentAreaFilled(false);
                squareButton.setPreferredSize(new Dimension(90, 90));

                // Randomize tile type
                int roll = rand.nextInt(100);
                int value;
                if (roll < 15) {
                    value = 4; // Bomb
                } else if (roll < 80) {
                    value = 1; // Empty
                } else if (roll < 90) {
                    value = 2; // Food
                } else {
                    value = 3; // Gift
                }
                gameGrid[row][col] = new DigSquare(value);
                buttons[row][col] = squareButton;

                final int r = row;
                final int c = col;
                //Handles the gameplay of the DigGame
                squareButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String labelText = gameGrid[r][c].getLabel();
                        if (null != labelText)
                        switch (labelText) {
                             //Handles the bomb square and restarts
                            case "Bomb":
                                buttons[r][c].setIcon(bombIcon);
                                buttons[r][c].setDisabledIcon(bombIcon);
                                buttons[r][c].setEnabled(false);
                                addRewards(null, true);
                                JOptionPane.showMessageDialog(frame, "Boom! You clicked a bomb.", "Game Over", JOptionPane.WARNING_MESSAGE);
                                initialize();
                                break;
                            //handles gifts
                            case "Gift":
                                buttons[r][c].setIcon(giftIcon);
                                buttons[r][c].setDisabledIcon(giftIcon);
                                buttons[r][c].setEnabled(false);
                                addRewards(gameGrid[r][c].getGift(), false);
                                break;
                            //Handles Empty Sqaures
                            case "Empty":
                                buttons[r][c].setIcon(null);
                                buttons[r][c].setEnabled(false);
                                break;
                            //Handles food
                            case "Food":
                                buttons[r][c].setIcon(foodIcon);
                                buttons[r][c].setDisabledIcon(foodIcon);
                                buttons[r][c].setEnabled(false);
                                addRewards(gameGrid[r][c].getFood(), false);
                                break;
                            default:
                                break;
                        }
                    }
                });

                gridPanel.add(squareButton);
            }
        }

        bottomLeftWrapper.add(gridPanel);
        centerPanel.add(bottomLeftWrapper, BorderLayout.SOUTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}