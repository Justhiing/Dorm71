package com.example.demo1;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class ChaptersController {

    @FXML private AnchorPane rootPane;
    @FXML private ImageView bgImageView;
    @FXML private Button backButton;

    // Chapter 1
    @FXML private Button playChapter1Button;

    // Chapter 2-4 buttons
    @FXML private Button lockedChapter2Button;
    @FXML private Button lockedChapter3Button;
    @FXML private Button lockedChapter4Button;

    // Ending points status
    @FXML private ProgressBar truePointsBar;
    @FXML private Label truePointsLabel;
    @FXML private ProgressBar goodPointsBar;
    @FXML private Label goodPointsLabel;

    public static String returnScene = "in-game-menu-view.fxml";

    @FXML
    public void initialize() {
        if (bgImageView != null) {
            bgImageView.fitWidthProperty().bind(rootPane.widthProperty());
            bgImageView.fitHeightProperty().bind(rootPane.heightProperty());
        }

        SceneStyles.applyMenuButton(backButton);

        // Bind points
        SceneStyles.attachEndingPointsBar(rootPane, truePointsBar, truePointsLabel, goodPointsBar, goodPointsLabel);

        // Style Play button for Chapter 1
        stylePlayButton(playChapter1Button);

        // Style Locked buttons for Chapters 2-4
        styleLockedButton(lockedChapter2Button);
        styleLockedButton(lockedChapter3Button);
        styleLockedButton(lockedChapter4Button);

        // ESC returns to previous scene
        rootPane.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(event -> {
                    if (event.getCode() == KeyCode.ESCAPE) {
                        onBackClicked();
                    }
                });
            }
        });
    }

    private void stylePlayButton(Button button) {
        if (button == null) return;
        String normal =
            "-fx-background-color: #1A3E26, #2E7D48, #246B3C; " +
            "-fx-background-insets: 0, 1.5, 2.5; " +
            "-fx-background-radius: 6; " +
            "-fx-text-fill: #E6FFEC; " +
            "-fx-font-family: 'Segoe UI', sans-serif; " +
            "-fx-font-size: 13.5px; " +
            "-fx-font-weight: bold; " +
            "-fx-cursor: hand; " +
            "-fx-padding: 8 22;";

        String hover =
            "-fx-background-color: #0E2516, #48BB78, #38A169; " +
            "-fx-background-insets: 0, 1.5, 2.5; " +
            "-fx-background-radius: 6; " +
            "-fx-text-fill: #FFFFFF; " +
            "-fx-font-family: 'Segoe UI', sans-serif; " +
            "-fx-font-size: 13.5px; " +
            "-fx-font-weight: bold; " +
            "-fx-cursor: hand; " +
            "-fx-padding: 8 22;";

        button.setStyle(normal);
        button.setOnMouseEntered(e -> button.setStyle(hover));
        button.setOnMouseExited(e -> button.setStyle(normal));
    }

    private void styleLockedButton(Button button) {
        if (button == null) return;
        button.setDisable(true);
        button.setStyle(
            "-fx-background-color: rgba(30, 42, 60, 0.6); " +
            "-fx-border-color: #3C4A5E; " +
            "-fx-border-width: 1; " +
            "-fx-border-radius: 6; " +
            "-fx-background-radius: 6; " +
            "-fx-text-fill: #7E90A6; " +
            "-fx-font-family: 'Segoe UI', sans-serif; " +
            "-fx-font-size: 13px; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 8 20;"
        );
    }

    @FXML
    private void onPlayChapter1Clicked() {
        try {
            // Start Chapter 1 from the dorm scene
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("dorm-view.fxml"));
            Parent root = loader.load();
            rootPane.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onBackClicked() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(returnScene));
            Parent root = loader.load();
            rootPane.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
