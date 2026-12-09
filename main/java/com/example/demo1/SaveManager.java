package com.example.demo1;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Manages saving and loading game progress.
 * Saves are stored in the user's home directory under .demo1/saves.properties
 */
public class SaveManager {

    private static final int MAX_SAVES = 5;
    // Store saves next to the running jar / in the project working directory
    private static final String SAVE_DIR = System.getProperty("user.dir") + File.separator + "saves";
    private static final String SAVE_FILE = SAVE_DIR + File.separator + "saves.properties";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /** Represents one save slot entry */
    public static class SaveEntry {
        public final int slot;
        public final String dateTime;
        public final String sceneName;
        public final String location;

        public SaveEntry(int slot, String dateTime, String sceneName, String location) {
            this.slot = slot;
            this.dateTime = dateTime;
            this.sceneName = sceneName;
            this.location = location;
        }

        @Override
        public String toString() {
            return "[Slot " + slot + "] " + dateTime + " — " + location;
        }
    }

    /** Scene IDs → human-readable location names */
    public static String locationFor(String sceneFxml) {
        switch (sceneFxml) {
            case "black-screen-view.fxml":  return "Opening Narration";
            case "dorm-view.fxml":          return "Dorm (Fritz & Riyana)";
            case "coffee-shop-view.fxml":   return "Coffee Shop Interior";
            case "coffee-table-view.fxml":  return "Coffee Table Area";
            default:                        return sceneFxml;
        }
    }

    /** Load all saved entries (slots 1–MAX_SAVES). Missing slots are null. */
    public static List<SaveEntry> loadAll() {
        List<SaveEntry> entries = new ArrayList<>();
        Properties props = loadProps();
        for (int i = 1; i <= MAX_SAVES; i++) {
            String dt = props.getProperty("slot" + i + ".datetime");
            String scene = props.getProperty("slot" + i + ".scene");
            String loc = props.getProperty("slot" + i + ".location");
            if (dt != null && scene != null) {
                entries.add(new SaveEntry(i, dt, scene, loc != null ? loc : scene));
            } else {
                entries.add(null); // empty slot
            }
        }
        return entries;
    }

    /** Save to the next available slot (or overwrite oldest). Returns the slot used. */
    public static int save(String sceneFxml) {
        Properties props = loadProps();
        // Find first empty slot
        int slot = -1;
        for (int i = 1; i <= MAX_SAVES; i++) {
            if (props.getProperty("slot" + i + ".scene") == null) {
                slot = i;
                break;
            }
        }
        // If all slots full, overwrite slot 1
        if (slot == -1) {
            slot = 1;
            // Shift all slots down to make room by removing slot 1 and renaming
            for (int i = 1; i < MAX_SAVES; i++) {
                String nextScene = props.getProperty("slot" + (i + 1) + ".scene");
                String nextDt = props.getProperty("slot" + (i + 1) + ".datetime");
                String nextLoc = props.getProperty("slot" + (i + 1) + ".location");
                String nextTp = props.getProperty("slot" + (i + 1) + ".truePoints");
                String nextGp = props.getProperty("slot" + (i + 1) + ".goodPoints");
                if (nextScene != null) {
                    props.setProperty("slot" + i + ".scene", nextScene);
                    props.setProperty("slot" + i + ".datetime", nextDt);
                    props.setProperty("slot" + i + ".location", nextLoc);
                    if (nextTp != null) props.setProperty("slot" + i + ".truePoints", nextTp);
                    if (nextGp != null) props.setProperty("slot" + i + ".goodPoints", nextGp);
                } else {
                    props.remove("slot" + i + ".scene");
                    props.remove("slot" + i + ".datetime");
                    props.remove("slot" + i + ".location");
                    props.remove("slot" + i + ".truePoints");
                    props.remove("slot" + i + ".goodPoints");
                }
            }
            slot = MAX_SAVES;
        }

        String now = LocalDateTime.now().format(DATE_FMT);
        props.setProperty("slot" + slot + ".scene", sceneFxml);
        props.setProperty("slot" + slot + ".datetime", now);
        props.setProperty("slot" + slot + ".location", locationFor(sceneFxml));
        props.setProperty("slot" + slot + ".truePoints", String.valueOf(GameState.getTrueEndingPoints()));
        props.setProperty("slot" + slot + ".goodPoints", String.valueOf(GameState.getGoodEndingPoints()));
        saveProps(props);
        return slot;
    }

    /** Load saved points for a slot into GameState */
    public static void loadPointsForSlot(int slot) {
        Properties props = loadProps();
        String tp = props.getProperty("slot" + slot + ".truePoints");
        String gp = props.getProperty("slot" + slot + ".goodPoints");
        if (tp != null) {
            try {
                GameState.setTrueEndingPoints(Integer.parseInt(tp));
            } catch (NumberFormatException ignored) {}
        }
        if (gp != null) {
            try {
                GameState.setGoodEndingPoints(Integer.parseInt(gp));
            } catch (NumberFormatException ignored) {}
        }
    }

    /** Return the FXML file name stored in a given slot, or null if empty. */
    public static String getScene(int slot) {
        Properties props = loadProps();
        return props.getProperty("slot" + slot + ".scene");
    }

    /** Delete the save in the given slot. */
    public static void delete(int slot) {
        Properties props = loadProps();
        props.remove("slot" + slot + ".scene");
        props.remove("slot" + slot + ".datetime");
        props.remove("slot" + slot + ".location");
        props.remove("slot" + slot + ".truePoints");
        props.remove("slot" + slot + ".goodPoints");
        saveProps(props);
    }

    private static Properties loadProps() {
        Properties props = new Properties();
        File file = new File(SAVE_FILE);
        if (file.exists()) {
            try (InputStream in = new FileInputStream(file)) {
                props.load(in);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return props;
    }

    private static void saveProps(Properties props) {
        try {
            Files.createDirectories(Paths.get(SAVE_DIR));
            try (OutputStream out = new FileOutputStream(SAVE_FILE)) {
                props.store(out, "Game Saves");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
