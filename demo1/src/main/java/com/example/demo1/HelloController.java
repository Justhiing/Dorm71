package com.example.demo1;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class HelloController {

    @FXML
    private AnchorPane rootPane;

    @FXML
    private ImageView loadingImageView;

    @FXML
    private Button startButton;

    @FXML
    private Button loadButton;

    @FXML
    private Button exitButton;

    @FXML
    public void initialize() {
        // Automatically extend loading image to match window/pane dimensions
        loadingImageView.fitWidthProperty().bind(rootPane.widthProperty());
        loadingImageView.fitHeightProperty().bind(rootPane.heightProperty());

        // Style the buttons
        initButtonStyle(startButton);
        initButtonStyle(loadButton);
        initButtonStyle(exitButton);

        // Dynamically update button bounds whenever the window/rootPane resizes
        rootPane.widthProperty().addListener((obs, oldVal, newVal) -> updateButtonLayout());
        rootPane.heightProperty().addListener((obs, oldVal, newVal) -> updateButtonLayout());
    }

    private void initButtonStyle(Button button) {
        button.setCursor(Cursor.HAND);
        button.setStyle("-fx-background-color: transparent; -fx-background-radius: 4;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: rgba(255, 255, 255, 0.2); -fx-background-radius: 4;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: transparent; -fx-background-radius: 4;"));
    }

    private void updateButtonLayout() {
        double w = rootPane.getWidth();
        double h = rootPane.getHeight();
        if (w <= 0 || h <= 0) return;

        // Position and size buttons over the START, LOAD, QUIT areas in Loading.jpg (1024x768)
        setButtonBounds(startButton, w * (424.0 / 1024.0), h * (389.0 / 768.0), w * (172.0 / 1024.0), h * (50.0 / 768.0));
        setButtonBounds(loadButton,  w * (424.0 / 1024.0), h * (458.0 / 768.0), w * (172.0 / 1024.0), h * (50.0 / 768.0));
        setButtonBounds(exitButton,  w * (424.0 / 1024.0), h * (520.0 / 768.0), w * (172.0 / 1024.0), h * (65.0 / 768.0));
    }

    private void setButtonBounds(Button button, double x, double y, double width, double height) {
        button.setLayoutX(x);
        button.setLayoutY(y);
        button.setPrefWidth(width);
        button.setPrefHeight(height);
    }

    @FXML
    private void onStartClicked() {
        GameState.reset();
        switchScene("black-screen-view.fxml");
    }

    @FXML
    private void onLoadClicked() {
        LoadGameController.returnScene = "hello-view.fxml";
        switchScene("load-game-view.fxml");
    }

    @FXML
    private void onExitClicked() {
        Platform.exit();
        System.exit(0);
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
