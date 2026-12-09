package com.example.demo1;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * Tracks the player's points across the game session.
 */
public class GameState {

    public static final int MAX_TRUE_POINTS = 100;
    public static final int MAX_GOOD_POINTS = 100;

    private static final IntegerProperty trueEndingPoints = new SimpleIntegerProperty(0);
    private static final IntegerProperty goodEndingPoints = new SimpleIntegerProperty(0);

    public static int getTrueEndingPoints() {
        return trueEndingPoints.get();
    }

    public static void setTrueEndingPoints(int points) {
        trueEndingPoints.set(Math.max(0, Math.min(MAX_TRUE_POINTS, points)));
    }

    public static void addTrueEndingPoints(int points) {
        setTrueEndingPoints(getTrueEndingPoints() + points);
    }

    public static IntegerProperty trueEndingPointsProperty() {
        return trueEndingPoints;
    }

    public static int getGoodEndingPoints() {
        return goodEndingPoints.get();
    }

    public static void setGoodEndingPoints(int points) {
        goodEndingPoints.set(Math.max(0, Math.min(MAX_GOOD_POINTS, points)));
    }

    public static void addGoodEndingPoints(int points) {
        setGoodEndingPoints(getGoodEndingPoints() + points);
    }

    public static IntegerProperty goodEndingPointsProperty() {
        return goodEndingPoints;
    }

    /** Reset points when starting a new game */
    public static void reset() {
        trueEndingPoints.set(0);
        goodEndingPoints.set(0);
    }
}
