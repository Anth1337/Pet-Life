package org.group70;
import javax.swing.SwingUtilities;

public class RunGame {
    public static void main (String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run(){
                Arcade arcade = new Arcade();
            }
        });
    }
}
