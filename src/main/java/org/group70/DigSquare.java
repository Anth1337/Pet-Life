package org.group70;

import java.util.Random;
/**
 * @author Marcu Andriuca 
 * 
 */

public class DigSquare {

    String label;
    public Food food;
    public Gift gift;
    private int roll;

    public DigSquare(int value){
        Random rand = new Random();
        switch (value){
            case 1:
                label = "Empty";
                break;
            case 2:
                label = "Food";
                roll = rand.nextInt(100);
                if (roll < 60) {
                    food = new Food("Basic Food", 0, 20);
                } else if (roll < 80) {
                    food = new Food("Premium Food", 3, 40);
                } else {
                    food = new Food("Treat", 10, 10);
                }
                break;
            case 3:
                label = "Gift";
                roll = rand.nextInt(100);
                if (roll < 60) {
                    gift = new Gift("Ball", 15);
                } else if (roll < 83) {
                    gift = new Gift("Bell", 20);
                } else {
                    gift = new Gift("Plush Toy", 25);
                }
                break;
            case 4:
                label = "Bomb"; 
                break;           
        }
    }

    public Food getFood(){
        return food;
    }

    public Gift getGift(){
        return gift;
    }

    public String getLabel(){
        return label;
    }
}
