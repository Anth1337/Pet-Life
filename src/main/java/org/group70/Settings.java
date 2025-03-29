package org.group70;

import java.io.*;
import java.time.LocalDateTime;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class Settings {
    
    public int volume;
    public boolean sfx;
    public boolean music;

    private static final Gson gson = new Gson();
    private static final String SETTINGS_FILE_PATH = "settings.json";


    public Settings() {
        // The default setting values for Pet Life Game
        this.volume = 70;
        this.sfx = true; 
        this.music = true; 
    }

    public Settings (File file) {
        try (FileReader reader = new FileReader(file)) {
            JsonObject root = gson.fromJson(reader, JsonObject.class);
            JsonObject audio = root.getAsJsonObject("audioSettings");

            this.volume = audio.get("volume").getAsInt();
            this.sfx = audio.get("sfxButton").getAsBoolean();
            this.music = audio.get("music").getAsBoolean();

        } catch (IOException | NullPointerException e) {
            new Settings();
        }
    }


    public void updateSettings(int volume, boolean sfxButton, boolean music) {
        this.volume = volume;
        this.sfx = sfxButton;
        this.music = music;
        saveToFile();
    }

    public boolean isMusicOn() {
        return music;
    }
    public boolean isSfxOn() {
        return sfx;
    }
    
    // Helper method to write to the file
    private void saveToFile() {
        JsonObject audio = new JsonObject();
        audio.addProperty("volume", this.volume);
        audio.addProperty("music", this.music);
        audio.addProperty("sfxButton", this.sfx);

        JsonObject root = new JsonObject();
        root.add("audioSettings", audio);
        root.addProperty("lastSaved", LocalDateTime.now().toString());

        try (FileWriter writer = new FileWriter(SETTINGS_FILE_PATH)) {
            gson.toJson(root, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

