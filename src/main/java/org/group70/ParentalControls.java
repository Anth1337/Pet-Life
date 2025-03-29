package org.group70;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ParentalControls {
    public boolean playTimeRestrictionsEnabled;
    public String allowedPlayTime; 
    public String parentPassword;
    public Statistics statistics;
    public String lastSaved;

    private static final String FILE_PATH = "parentalControls.json";
    private static final Gson gson = new Gson();

    // Nested statistics class to match JSON structure
    public static class Statistics {
        @SerializedName("totalPlayTimeMinutes")
        public int totalMinutes;

        @SerializedName("averageSessionPlaytimeMinutes")
        public int averageMinutes;

        public int sessionCount;
    }

    public ParentalControls() {
        loadFromFile();
    }

    public boolean checkPassword(String input) {
        return input.equals(parentPassword);
    }

    public void changePassword(String newPassword) {
        this.parentPassword = newPassword;
        saveToFile();
    }

    public void resetPlaytime() {
        statistics.totalMinutes = 0;
        statistics.averageMinutes = 0;
        statistics.sessionCount = 0;
        saveToFile();
    }

    public void updateSession(int sessionMinutes) {
        statistics.totalMinutes += sessionMinutes;
        statistics.sessionCount++;
        statistics.averageMinutes = statistics.totalMinutes / statistics.sessionCount;
        lastSaved = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        saveToFile();
    }

    public void showStats() {
        System.out.println("Total Playtime: " + statistics.totalMinutes + " mins");
        System.out.println("Average Session: " + statistics.averageMinutes + " mins");
        System.out.println("Sessions Played: " + statistics.sessionCount);
    }

    public boolean revivePet(int saveSlot) {
        String filePath = "save" + saveSlot + ".json";

        try (Reader reader = new FileReader(filePath)) {
            JsonObject save = gson.fromJson(reader, JsonObject.class);

            save.addProperty("ParentalReviveFlag", true);

            JsonObject pet = save.getAsJsonObject("pet");
            pet.addProperty("health", 100);
            pet.addProperty("sleep", 100);
            pet.addProperty("fullness", 100);
            pet.addProperty("happiness", 100);
            pet.addProperty("state", "Normal");

            try (Writer writer = new FileWriter(filePath)) {
                gson.toJson(save, writer);
            }

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void loadFromFile() {
        try (Reader reader = new FileReader(FILE_PATH)) {
            ParentalControls loaded = gson.fromJson(reader, ParentalControls.class);
            this.playTimeRestrictionsEnabled = loaded.playTimeRestrictionsEnabled;
            this.allowedPlayTime = loaded.allowedPlayTime;
            this.parentPassword = loaded.parentPassword;
            this.statistics = loaded.statistics;
            this.lastSaved = loaded.lastSaved;
        } catch (IOException e) {
            playTimeRestrictionsEnabled = false;
            allowedPlayTime = "00:00-23:59";
            parentPassword = "hardcodedPassword";
            statistics = new Statistics();
            statistics.totalMinutes = 0;
            statistics.averageMinutes = 0;
            statistics.sessionCount = 0;
            lastSaved = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        }
    }

    private void saveToFile() {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(this, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
