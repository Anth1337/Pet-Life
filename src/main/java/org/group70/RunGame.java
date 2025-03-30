package org.group70;
import javax.swing.SwingUtilities;

public class RunGame {
    public static void main (String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run(){
                DigGame frame1 = new DigGame();
                frame1.show();
            }
        });
    }
}
