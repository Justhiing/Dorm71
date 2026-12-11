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

public class InGameMenuController {

    @FXML private AnchorPane rootPane;
    @FXML private ImageView bgImageView;
    @FXML private Label locationLabel;
    @FXML private Label saveStatusLabel;
    @FXML private Button resumeButton;
    @FXML private Button saveButton;
    @FXML private Button loadButton;
    @FXML private Button chaptersButton;
    @FXML private Button titleButton;

    // Ending Points status bars
    @FXML private ProgressBar truePointsBar;
    @FXML private Label truePointsLabel;
    @FXML private ProgressBar goodPointsBar;
    @FXML private Label goodPointsLabel;

    // The scene to return to when resuming or navigating back
    public static String returnScene = "dorm-view.fxml";

    /**
     * Helper to open this menu from any in-game scene controller
     */
    public static void openMenu(AnchorPane currentPane, String currentSceneFxml) {
        returnScene = currentSceneFxml;
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("in-game-menu-view.fxml"));
            Parent root = loader.load();
            currentPane.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        if (bgImageView != null) {
            bgImageView.fitWidthProperty().bind(rootPane.widthProperty());
            bgImageView.fitHeightProperty().bind(rootPane.heightProperty());
        }

        if (locationLabel != null) {
            locationLabel.setText(SaveManager.locationFor(returnScene));
        }

        // Bind ending points progress bars if present
        SceneStyles.attachEndingPointsBar(rootPane, truePointsBar, truePointsLabel, goodPointsBar, goodPointsLabel);

        // Apply styles to menu buttons
        styleMenuButton(resumeButton);
        styleMenuButton(saveButton);
        styleMenuButton(loadButton);
        styleMenuButton(chaptersButton);
        styleMenuButton(titleButton);

        // ESC returns to game (Resume)
        rootPane.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(event -> {
                    if (event.getCode() == KeyCode.ESCAPE) {
                        onResumeClicked();
                    }
                });
            }
        });
    }

    private void styleMenuButton(Button button) {
        if (button == null) return;
        String normalStyle =
            "-fx-background-color: #0E1B33, #223C63, #1A3152; " +
            "-fx-background-insets: 0, 1.5, 2.5; " +
            "-fx-background-radius: 6; " +
            "-fx-text-fill: #E8F2FF; " +
            "-fx-font-family: 'Segoe UI', sans-serif; " +
            "-fx-font-size: 14.5px; " +
            "-fx-font-weight: bold; " +
            "-fx-cursor: hand; " +
            "-fx-padding: 10 24;";

        String hoverStyle =
            "-fx-background-color: #000B20, #61A4E4, #2E629E; " +
            "-fx-background-insets: 0, 1.5, 2.5; " +
            "-fx-background-radius: 6; " +
            "-fx-text-fill: #FFFFFF; " +
            "-fx-font-family: 'Segoe UI', sans-serif; " +
            "-fx-font-size: 14.5px; " +
            "-fx-font-weight: bold; " +
            "-fx-cursor: hand; " +
            "-fx-padding: 10 24;";

        String pressedStyle =
            "-fx-background-color: #000B20, #4075B5, #1B385D; " +
            "-fx-background-insets: 0, 1.5, 3.5 1.5 1.5 1.5; " +
            "-fx-background-radius: 6; " +
            "-fx-text-fill: #D3E6FA; " +
            "-fx-font-family: 'Segoe UI', sans-serif; " +
            "-fx-font-size: 14.5px; " +
            "-fx-font-weight: bold; " +
            "-fx-cursor: hand; " +
            "-fx-padding: 11 24 9 24;";

        button.setStyle(normalStyle);
        button.setOnMouseEntered(e -> button.setStyle(hoverStyle));
        button.setOnMouseExited(e -> button.setStyle(normalStyle));
        button.setOnMousePressed(e -> button.setStyle(pressedStyle));
        button.setOnMouseReleased(e -> button.setStyle(button.isHover() ? hoverStyle : normalStyle));
    }

    @FXML
    private void onResumeClicked() {
        switchScene(returnScene);
    }

    @FXML
    private void onSaveClicked() {
        int slot = SaveManager.save(returnScene);
        SceneStyles.flashSaveStatus(saveStatusLabel, "Game saved to Slot " + slot + "!");
    }

    @FXML
    private void onLoadClicked() {
        LoadGameController.returnScene = "in-game-menu-view.fxml";
        switchScene("load-game-view.fxml");
    }

    @FXML
    private void onChaptersClicked() {
        ChaptersController.returnScene = "in-game-menu-view.fxml";
        switchScene("chapters-view.fxml");
    }

    @FXML
    private void onTitleClicked() {
        switchScene("hello-view.fxml");
    }

    private void switchScene(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
            Parent root = loader.load();
            rootPane.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
