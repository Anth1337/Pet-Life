package org.group70;

import javax.swing.*;
import java.awt.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
// import java.io.File;
// import com.google.gson.Gson;

public class SettingsPanel extends JPanel {
    private JLabel volumeLabel;
    private JLabel volumeValue;
    private JSlider volumeSlider;
    private JCheckBox sfxCheckBox;
    private JCheckBox musicCheckBox;
    private JButton backButton;

    // private Settings settings;

    public SettingsPanel() {
        // settings = new Settings(new File("assets/settings.json"));

        setLayout(null);
        setBackground(new Color(90, 90, 90));

        // SFX checkbox
        sfxCheckBox = new JCheckBox("SFX", true); // default true
        sfxCheckBox.setBounds(150, 50, 100, 30);
        sfxCheckBox.setBackground(new Color(90, 90, 90));
        sfxCheckBox.setForeground(Color.WHITE);
        sfxCheckBox.setFocusPainted(false);
        // sfxCheckBox.addActionListener(e -> saveSettingsFromUI());

        // Music checkbox
        musicCheckBox = new JCheckBox("Music", true); // default true
        musicCheckBox.setBounds(150, 100, 100, 30);
        musicCheckBox.setBackground(new Color(90, 90, 90));
        musicCheckBox.setForeground(Color.WHITE);
        musicCheckBox.setFocusPainted(false);
        // musicCheckBox.addActionListener(e -> saveSettingsFromUI());

        // Volume label
        volumeLabel = new JLabel("Volume");
        volumeLabel.setForeground(Color.WHITE);
        volumeLabel.setBounds(155, 160, 100, 20);

        // Volume slider
        volumeSlider = new JSlider(0, 100, 70); // default volume = 70
        volumeSlider.setBounds(100, 190, 200, 40);
        volumeSlider.setBackground(new Color(90, 90, 90));
        volumeSlider.setForeground(Color.WHITE);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(false);
        volumeSlider.setMajorTickSpacing(25);
        // volumeSlider.addChangeListener(new VolumeChangeHandler());

        // Volume value display
        volumeValue = new JLabel("70");
        volumeValue.setForeground(Color.WHITE);
        volumeValue.setBounds(190, 230, 40, 20);

        volumeSlider.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                int vol = volumeSlider.getValue();
                volumeValue.setText(String.valueOf(vol));
                // saveSettingsFromUI();
            }
        });

        // Back button
        backButton = new JButton("Back");
        backButton.setBounds(150, 270, 100, 30);
        backButton.setFocusPainted(false);
        backButton.setBackground(Color.DARK_GRAY);
        backButton.setForeground(Color.BLACK); // black text now
        // backButton.addActionListener(e -> Main.showMainMenu());

        // Add components
        add(sfxCheckBox);
        add(musicCheckBox);
        add(volumeLabel);
        add(volumeSlider);
        add(volumeValue);
        add(backButton);
    }

    // private class VolumeChangeHandler implements ChangeListener {
    //     public void stateChanged(ChangeEvent e) {
    //         if (!volumeSlider.getValueIsAdjusting()) {
    //             saveSettingsFromUI();
    //         }
    //     }
    // }

    // private void saveSettingsFromUI() {
    //     settings.updateSettings(
    //         volumeSlider.getValue(),
    //         musicCheckBox.isSelected(),
    //         sfxCheckBox.isSelected()
    //     );
    //
    //     if (Main.music != null) {
    //         Main.music.refresh();
    //     }
    // }
}
