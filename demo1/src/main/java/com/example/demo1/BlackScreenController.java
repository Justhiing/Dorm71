package com.example.demo1;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import java.io.IOException;

public class BlackScreenController {

    @FXML
    private AnchorPane rootPane;

    @FXML
    private Label storyLabel;

    @FXML
    private Button backButton;

    @FXML
    private Button nextButton;

    private static final String INTRO_TEXT =
        "this is the demo of the game we will be showing the cafe area and the outside of it since the dorm area is right next to where Eli works";

    // Pixel-art retro button style matching the START button on Loading.jpg
    private static final String BUTTON_DEFAULT_STYLE =
        "-fx-background-color: #000B20, #C7DCF7, #EEF4F9; " +
        "-fx-background-insets: 0, 2, 2 2 5 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #1A2B40; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 15px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 10 26;";

    private static final String BUTTON_HOVER_STYLE =
        "-fx-background-color: #000B20, #ADCFF5, #FFFFFF; " +
        "-fx-background-insets: 0, 2, 2 2 5 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #000B20; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 15px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 10 26;";

    private static final String BUTTON_PRESSED_STYLE =
        "-fx-background-color: #000B20, #B0CEEE, #D9E8F5; " +
        "-fx-background-insets: 0, 2, 4 2 2 2; " +
        "-fx-background-radius: 0; " +
        "-fx-text-fill: #1A2B40; " +
        "-fx-font-family: 'Segoe UI', 'Consolas', sans-serif; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 15px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 11 26 9 26;";

    private Timeline textTimeline;
    private int charIndex = 0;
    private boolean isFinished = false;

    @FXML
    public void initialize() {
        storyLabel.setText("");

        // Configure the Back button
        if (backButton != null) {
            setupButtonStyle(backButton);
        }

        // Configure the Next button (initially hidden until dialogue finishes)
        if (nextButton != null) {
            setupButtonStyle(nextButton);
            nextButton.setVisible(false);
        }

        // Play the typewriter animation
        playStoryText(INTRO_TEXT);

        // Clicking anywhere on the screen speeds up typing or advances to next scene
        rootPane.setOnMouseClicked(this::handleScreenClick);

        // Support ESC to return to menu, and SPACE/ENTER to complete or advance
        rootPane.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(event -> {
                    if (event.getCode() == KeyCode.ESCAPE) {
                        onBackClicked();
                    } else if (event.getCode() == KeyCode.SPACE || event.getCode() == KeyCode.ENTER) {
                        handleScreenClick(null);
                    }
                });
            }
        });
    }

    private void setupButtonStyle(Button button) {
        button.setStyle(BUTTON_DEFAULT_STYLE);
        button.setOnMouseEntered(e -> button.setStyle(BUTTON_HOVER_STYLE));
        button.setOnMouseExited(e -> button.setStyle(BUTTON_DEFAULT_STYLE));
        button.setOnMousePressed(e -> button.setStyle(BUTTON_PRESSED_STYLE));
        button.setOnMouseReleased(e -> button.setStyle(button.isHover() ? BUTTON_HOVER_STYLE : BUTTON_DEFAULT_STYLE));
    }

    public void playStoryText(String text) {
        if (textTimeline != null) {
            textTimeline.stop();
        }

        charIndex = 0;
        isFinished = false;
        storyLabel.setText("");
        if (nextButton != null) {
            nextButton.setVisible(false);
        }

        // Typewriter effect: 40ms per character
        textTimeline = new Timeline(new KeyFrame(Duration.millis(40), e -> {
            if (charIndex < text.length()) {
                storyLabel.setText(text.substring(0, ++charIndex));
            } else {
                finishTyping(text);
            }
        }));
        textTimeline.setCycleCount(text.length());
        textTimeline.play();
    }

    private void finishTyping(String text) {
        if (textTimeline != null && textTimeline.getStatus() == Animation.Status.RUNNING) {
            textTimeline.stop();
        }
        storyLabel.setText(text);
        isFinished = true;
        if (nextButton != null) {
            nextButton.setVisible(true);
        }
    }

    private void handleScreenClick(MouseEvent event) {
        if (!isFinished) {
            finishTyping(INTRO_TEXT);
        } else {
            onNextClicked();
        }
    }

    @FXML
    private void onNextClicked() {
        if (textTimeline != null) {
            textTimeline.stop();
        }
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("dorm-view.fxml"));
            Parent root = loader.load();
            rootPane.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onBackClicked() {
        if (textTimeline != null) {
            textTimeline.stop();
        }
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            Parent root = loader.load();
            rootPane.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
