package org.group70;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class Music {

    private Clip musicClip;
    private FloatControl volumeControl;
    private Settings settings;
    private boolean isPlaying;

    public Music() {
        settings = new Settings(new File("settings.json"));
        initializeMusic();
    }

    private void initializeMusic() {
        try {
            File musicFile = new File("org/group70/game_theme.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
            musicClip = AudioSystem.getClip();
            musicClip.open(audioStream);

            if (musicClip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                volumeControl = (FloatControl) musicClip.getControl(FloatControl.Type.MASTER_GAIN);
            }

            applySettings();

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public void applySettings() {
        settings = new Settings(new File("settings.json")); // Reload updated settings

        if (settings.isMusicOn()) {
            setVolume(settings.volume);
            startLoop();
        } else {
            stop();
        }
    }

    public void startLoop() {
        if (!isPlaying) {
            musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            musicClip.start();
            isPlaying = true;
        }
    }

    public void stop() {
        if (musicClip != null && musicClip.isRunning()) {
            musicClip.stop();
            isPlaying = false;
        }
    }

    public void setVolume(int volumePercent) {
        if (volumeControl != null) {
            float volume = (float) volumePercent / 100f;
            float min = volumeControl.getMinimum();
            float max = volumeControl.getMaximum();
            float gain = min + (max - min) * volume;
            volumeControl.setValue(gain);
        }
    }

    public void refresh() {
        applySettings(); 
    }

}

