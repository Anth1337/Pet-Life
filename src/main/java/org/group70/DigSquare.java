package org.group70;

public class DigSquare {

    String label;

    public DigSquare(int value){
        switch (value){
            case 1:
                label = "Empty";
                break;
            case 2:
                label = "Food";
                break;
            case 3:
                label = "Gift";
                break;
            case 4:
                label = "Bomb"; 
                break;           
        }
    }

    public String getLabel(){
        return label;
    }
}
