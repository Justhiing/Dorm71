package com.example.demo1;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.util.Duration;

/** Shared UI style utilities across all scene controllers. */
public class SceneStyles {

    private static final String DEFAULT =
        "-fx-background-color: #000B20, #C7DCF7, #EEF4F9; " +
        "-fx-background-insets: 0, 2, 2 2 5 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #1A2B40; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 8 18;";

    private static final String HOVER =
        "-fx-background-color: #000B20, #ADCFF5, #FFFFFF; " +
        "-fx-background-insets: 0, 2, 2 2 5 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #000B20; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 8 18;";

    private static final String PRESSED =
        "-fx-background-color: #000B20, #B0CEEE, #D9E8F5; " +
        "-fx-background-insets: 0, 2, 4 2 2 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #1A2B40; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 9 18 7 18;";

    private static final String CHOICE_DEFAULT =
        "-fx-background-color: #000B20, #C7DCF7, #EEF4F9; " +
        "-fx-background-insets: 0, 2, 2 2 5 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #1A2B40; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 15px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 12 24;";

    private static final String CHOICE_HOVER =
        "-fx-background-color: #000B20, #ADCFF5, #FFFFFF; " +
        "-fx-background-insets: 0, 2, 2 2 5 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #000B20; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 15px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 12 24;";

    private static final String CHOICE_PRESSED =
        "-fx-background-color: #000B20, #B0CEEE, #D9E8F5; " +
        "-fx-background-insets: 0, 2, 4 2 2 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #1A2B40; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 15px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 13 24 11 24;";

    private static final String CONTINUE_DEFAULT =
        "-fx-background-color: #000B20, #C7DCF7, #EEF4F9; " +
        "-fx-background-insets: 0, 1.5, 1.5 1.5 3.5 1.5; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #1A2B40; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 6 18;";

    private static final String CONTINUE_HOVER =
        "-fx-background-color: #000B20, #ADCFF5, #FFFFFF; " +
        "-fx-background-insets: 0, 1.5, 1.5 1.5 3.5 1.5; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #000B20; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 6 18;";

    public static void applyMenuButton(Button button) {
        if (button == null) return;
        button.setStyle(DEFAULT);
        button.setCursor(Cursor.HAND);
        button.setOnMouseEntered(e -> button.setStyle(HOVER));
        button.setOnMouseExited(e -> button.setStyle(DEFAULT));
        button.setOnMousePressed(e -> button.setStyle(PRESSED));
        button.setOnMouseReleased(e -> button.setStyle(button.isHover() ? HOVER : DEFAULT));
    }

    public static void applyChoiceButton(Button button) {
        if (button == null) return;
        button.setStyle(CHOICE_DEFAULT);
        button.setCursor(Cursor.HAND);
        button.setOnMouseEntered(e -> button.setStyle(CHOICE_HOVER));
        button.setOnMouseExited(e -> button.setStyle(CHOICE_DEFAULT));
        button.setOnMousePressed(e -> button.setStyle(CHOICE_PRESSED));
        button.setOnMouseReleased(e -> button.setStyle(button.isHover() ? CHOICE_HOVER : CHOICE_DEFAULT));
    }

    public static void applyContinueButton(Button button) {
        if (button == null) return;
        button.setStyle(CONTINUE_DEFAULT);
        button.setCursor(Cursor.HAND);
        button.setOnMouseEntered(e -> button.setStyle(CONTINUE_HOVER));
        button.setOnMouseExited(e -> button.setStyle(CONTINUE_DEFAULT));
    }

    /**
     * Creates and attaches the top-left ending points bar (True Ending & Good Ending)
     * to any gameplay AnchorPane.
     */
    public static void attachEndingPointsBar(javafx.scene.layout.AnchorPane rootPane,
                                             javafx.scene.control.ProgressBar trueBar,
                                             javafx.scene.control.Label trueLabel,
                                             javafx.scene.control.ProgressBar goodBar,
                                             javafx.scene.control.Label goodLabel) {
        if (trueBar != null && trueLabel != null) {
            trueBar.progressProperty().bind(
                javafx.beans.binding.Bindings.createDoubleBinding(
                    () -> (double) GameState.getTrueEndingPoints() / GameState.MAX_TRUE_POINTS,
                    GameState.trueEndingPointsProperty()
                )
            );
            trueLabel.textProperty().bind(
                javafx.beans.binding.Bindings.createStringBinding(
                    () -> String.format("True Ending: %d/%d", GameState.getTrueEndingPoints(), GameState.MAX_TRUE_POINTS),
                    GameState.trueEndingPointsProperty()
                )
            );
        }
        if (goodBar != null && goodLabel != null) {
            goodBar.progressProperty().bind(
                javafx.beans.binding.Bindings.createDoubleBinding(
                    () -> (double) GameState.getGoodEndingPoints() / GameState.MAX_GOOD_POINTS,
                    GameState.goodEndingPointsProperty()
                )
            );
            goodLabel.textProperty().bind(
                javafx.beans.binding.Bindings.createStringBinding(
                    () -> String.format("Good Ending: %d/%d", GameState.getGoodEndingPoints(), GameState.MAX_GOOD_POINTS),
                    GameState.goodEndingPointsProperty()
                )
            );
        }
    }

    /**
     * Shows a short-lived status message (e.g. "Game saved!") on a label,
     * then fades it out after 2.5 seconds.
     */
    public static void flashSaveStatus(Label label, String message) {
        if (label == null) return;
        label.setText(message);
        label.setOpacity(1.0);
        Timeline fade = new Timeline(
            new KeyFrame(Duration.seconds(2.0), e -> {}),
            new KeyFrame(Duration.seconds(2.5), e -> label.setOpacity(0.0))
        );
        fade.setCycleCount(1);
        fade.setOnFinished(e -> label.setText(""));
        fade.play();
    }
}
