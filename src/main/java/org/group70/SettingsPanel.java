package org.group70;

import javax.swing.*;
import java.awt.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

/**
 * <p>
 *     This class incorporates the UI for Settings
 * </p>
 */
public class SettingsPanel extends JPanel {
    private JLabel volumeLabel;
    private JSlider volumeSlider;
    private JCheckBox sfxCheckBox;
    private JCheckBox musicCheckBox;
    private JButton backButton;

    private Settings settings;

    /**
     * The constructor. Sets up all the buttons and displays of settings.
     */
    public SettingsPanel() {
        settings = new Settings(new File("assets/settings.json"));

        setLayout(null);
        setBackground(new Color(90, 90, 90));

        // SFX checkbox
        sfxCheckBox = new JCheckBox("SFX", settings.isSfxOn());
        sfxCheckBox.setBounds(150, 50, 100, 30);
        sfxCheckBox.setBackground(new Color(90, 90, 90));
        sfxCheckBox.setForeground(Color.WHITE);
        sfxCheckBox.setFocusPainted(false);
        sfxCheckBox.addActionListener(e -> saveSettingsFromUI());

        // Music checkbox
        musicCheckBox = new JCheckBox("Music", settings.isMusicOn());
        musicCheckBox.setBounds(150, 100, 100, 30);
        musicCheckBox.setBackground(new Color(90, 90, 90));
        musicCheckBox.setForeground(Color.WHITE);
        musicCheckBox.setFocusPainted(false);
        musicCheckBox.addActionListener(e -> saveSettingsFromUI());

        // Volume label
        volumeLabel = new JLabel("Volume");
        volumeLabel.setForeground(Color.WHITE);
        volumeLabel.setBounds(155, 160, 100, 20);

        // Volume slider
        volumeSlider = new JSlider(0, 100, settings.volume);
        volumeSlider.setBounds(100, 190, 200, 40);
        volumeSlider.setBackground(new Color(90, 90, 90));
        volumeSlider.setForeground(Color.WHITE);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(false);
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.addChangeListener(new VolumeChangeHandler());

        // Back button
        backButton = new JButton("Back");
        backButton.setBounds(150, 260, 100, 30);
        backButton.setFocusPainted(false);
        backButton.setBackground(Color.DARK_GRAY);
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> {
            // Switch back to main menu
            Main.showMainMenu();
        });

        // Add components
        add(sfxCheckBox);
        add(musicCheckBox);
        add(volumeLabel);
        add(volumeSlider);
        add(backButton);
    }

    /**
     * Handles the volume changes (as a slider).
     */
    private class VolumeChangeHandler implements ChangeListener {
        public void stateChanged(ChangeEvent e) {
            if (!volumeSlider.getValueIsAdjusting()) {
                saveSettingsFromUI();
            }
        }
    }

    /**
     * Allows settings to be saved from UI inputs.
     */
    private void saveSettingsFromUI() {
        settings.updateSettings(
            volumeSlider.getValue(),
            musicCheckBox.isSelected(),
            sfxCheckBox.isSelected()
        );

        if (Main.music != null) {
            Main.music.refresh();
        }
    }
}
