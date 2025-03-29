package org.group70;

public class DigSquare {

    String label;

    public DigSquare(int value){
        switch (value){
            case 1:
                label = "Empty";
            case 2:
                label = "Food";
            case 3:
                label = "Gift";
            case 4:
                label = "Bomb";            
        }
    }

    public String getLabel(){
        return label;
    }
}
