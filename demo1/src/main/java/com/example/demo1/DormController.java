package com.example.demo1;

import javafx.animation.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.io.IOException;

public class DormController {

    @FXML private AnchorPane rootPane;
    @FXML private ImageView dormImageView;
    @FXML private VBox dialogueBox;
    @FXML private Label dialogueLabel;
    @FXML private Button continueButton;
    @FXML private Button menuButton;
    @FXML private Button saveButton;
    @FXML private Label saveStatusLabel;
    @FXML private VBox choicesContainer;
    @FXML private Button choiceAButton;
    @FXML private Button choiceBButton;

    // Ending points bar
    @FXML private ProgressBar truePointsBar;
    @FXML private Label truePointsLabel;
    @FXML private ProgressBar goodPointsBar;
    @FXML private Label goodPointsLabel;

    private static final String SCENE_FXML = "dorm-view.fxml";
    private static final String DORM_DIALOGUE =
        "This is the dorm where Fritz and Riyana lives and right next to it is the cafe where Eli works";

    private Timeline textTimeline;
    private int charIndex = 0;
    private boolean isFinished = false;
    private boolean choiceMade = false;

    @FXML
    public void initialize() {
        dormImageView.fitWidthProperty().bind(rootPane.widthProperty());
        dormImageView.fitHeightProperty().bind(rootPane.heightProperty());

        SceneStyles.applyMenuButton(menuButton);
        SceneStyles.applyMenuButton(saveButton);
        SceneStyles.applyChoiceButton(choiceAButton);
        SceneStyles.applyChoiceButton(choiceBButton);
        SceneStyles.applyContinueButton(continueButton);
        if (continueButton != null) continueButton.setVisible(true);

        // Bind the ending points progress bars and labels
        SceneStyles.attachEndingPointsBar(rootPane, truePointsBar, truePointsLabel, goodPointsBar, goodPointsLabel);

        playDialogue(DORM_DIALOGUE);
        rootPane.setOnMouseClicked(this::handleScreenClick);

        rootPane.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(event -> {
                    if (event.getCode() == KeyCode.ESCAPE) onMenuClicked();
                    else if (event.getCode() == KeyCode.SPACE || event.getCode() == KeyCode.ENTER) handleScreenClick(null);
                });
            }
        });
    }

    public void playDialogue(String text) {
        if (textTimeline != null) textTimeline.stop();
        charIndex = 0;
        isFinished = false;
        dialogueLabel.setText("");
        textTimeline = new Timeline(new KeyFrame(Duration.millis(35), e -> {
            if (charIndex < text.length()) dialogueLabel.setText(text.substring(0, ++charIndex));
            else finishTyping(text);
        }));
        textTimeline.setCycleCount(text.length());
        textTimeline.play();
    }

    private void finishTyping(String text) {
        if (textTimeline != null && textTimeline.getStatus() == Animation.Status.RUNNING) textTimeline.stop();
        dialogueLabel.setText(text);
        isFinished = true;
    }

    private void handleScreenClick(MouseEvent event) {
        if (!isFinished) finishTyping(DORM_DIALOGUE);
        else onContinueClicked();
    }

    @FXML
    private void onSaveClicked() {
        SaveManager.save(SCENE_FXML);
        SceneStyles.flashSaveStatus(saveStatusLabel, "Game saved!");
    }

    @FXML
    private void onContinueClicked() {
        if (textTimeline != null) textTimeline.stop();
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("coffee-shop-view.fxml"));
            rootPane.getScene().setRoot(loader.load());
        } catch (IOException e) { e.printStackTrace(); }
    }

    @FXML
    private void onChoiceAClicked() {
        if (choiceMade) return;
        choiceMade = true;
        disableChoices(choiceAButton);
        // Choice A adds +10 True Ending points (needed: 100)
        GameState.addTrueEndingPoints(10);
        SceneStyles.flashSaveStatus(saveStatusLabel, "+10 True Ending Points!");
    }

    @FXML
    private void onChoiceBClicked() {
        if (choiceMade) return;
        choiceMade = true;
        disableChoices(choiceBButton);
        // Choice B adds +5 True Ending points
        GameState.addTrueEndingPoints(5);
        SceneStyles.flashSaveStatus(saveStatusLabel, "+5 True Ending Points!");
    }

    private void disableChoices(Button selectedBtn) {
        if (choiceAButton != null) {
            choiceAButton.setDisable(true);
            if (choiceAButton != selectedBtn) {
                choiceAButton.setOpacity(0.5);
            }
        }
        if (choiceBButton != null) {
            choiceBButton.setDisable(true);
            if (choiceBButton != selectedBtn) {
                choiceBButton.setOpacity(0.5);
            }
        }
    }

    @FXML
    private void onMenuClicked() {
        if (textTimeline != null) textTimeline.stop();
        InGameMenuController.openMenu(rootPane, SCENE_FXML);
    }
}
