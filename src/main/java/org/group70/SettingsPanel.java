package org.group70;

import java.awt.Color;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
/**
 * @author Armin Hatamian
 */
public class SettingsPanel extends JPanel {
    private JLabel volumeLabel;
    private JLabel volumeValue;
    private JSlider volumeSlider;
    private JCheckBox sfxCheckBox;
    private JCheckBox musicCheckBox;
    private JButton backButton;
    private Music music;
    private Settings settings;

    public SettingsPanel(Music music) {
        this.music = music;
        this.settings = new Settings(new File("src/main/java/org/group70/JsonFiles/settings.json"));

        setLayout(null);
        setBackground(new Color(90, 90, 90));

        sfxCheckBox = new JCheckBox("SFX", settings.isSfxOn());
        sfxCheckBox.setBounds(150, 50, 100, 30);
        sfxCheckBox.setBackground(new Color(90, 90, 90));
        sfxCheckBox.setForeground(Color.WHITE);
        sfxCheckBox.setFocusPainted(false);

        musicCheckBox = new JCheckBox("Music", settings.isMusicOn());
        musicCheckBox.setBounds(150, 100, 100, 30);
        musicCheckBox.setBackground(new Color(90, 90, 90));
        musicCheckBox.setForeground(Color.WHITE);
        musicCheckBox.setFocusPainted(false);
        musicCheckBox.addActionListener(e -> {
            saveSettingsFromUI();
            if (musicCheckBox.isSelected()) {
                music.startLoop();
            } else {
                music.stop();
            }
        });

        volumeLabel = new JLabel("Volume");
        volumeLabel.setForeground(Color.WHITE);
        volumeLabel.setBounds(155, 160, 100, 20);

        volumeSlider = new JSlider(0, 100, settings.volume);
        volumeSlider.setBounds(100, 190, 200, 40);
        volumeSlider.setBackground(new Color(90, 90, 90));
        volumeSlider.setForeground(Color.WHITE);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(false);
        volumeSlider.setMajorTickSpacing(25);

        volumeValue = new JLabel(String.valueOf(settings.volume));
        volumeValue.setForeground(Color.WHITE);
        volumeValue.setBounds(190, 230, 40, 20);

        volumeSlider.addChangeListener((ChangeEvent e) -> {
            int vol = volumeSlider.getValue();
            volumeValue.setText(String.valueOf(vol));
            music.setVolume(vol);
            saveSettingsFromUI();
        });

        backButton = new JButton("Back");
        backButton.setBounds(150, 270, 100, 30);
        backButton.setFocusPainted(false);
        backButton.setBackground(Color.DARK_GRAY);
        backButton.setForeground(Color.BLACK);

        backButton.addActionListener(e -> {
            saveSettingsFromUI();     // Save one last time
            music.refresh();          // Apply saved changes
            // If you're switching panels, call main menu or screen change here
        });

        add(sfxCheckBox);
        add(musicCheckBox);
        add(volumeLabel);
        add(volumeSlider);
        add(volumeValue);
        add(backButton);
    }

    private void saveSettingsFromUI() {
        settings.updateSettings(
                volumeSlider.getValue(),
                sfxCheckBox.isSelected(),
                musicCheckBox.isSelected()
        );

        music.refresh();
    }
}