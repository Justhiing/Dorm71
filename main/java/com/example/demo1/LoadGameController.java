package com.example.demo1;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class LoadGameController {

    @FXML private AnchorPane rootPane;
    @FXML private ImageView loadGameImageView;
    @FXML private Button backButton;
    @FXML private Button loadSelectedButton;
    @FXML private Button deleteButton;
    @FXML private ScrollPane saveScrollPane;
    @FXML private VBox saveListContainer;

    private int selectedSlot = -1;
    public static String returnScene = "hello-view.fxml";

    // ── Exact proportional coordinates from Load_Game.jpg (1195 × 896) ──

    // Header bar ("Saved Date and Time" / "Location") is located at y: 139–177.
    // The inner parchment list area sits strictly below y=182, and above the button bar y=815.
    private static final double LIST_LEFT   =   35.0 / 1195.0;
    private static final double LIST_RIGHT  =   35.0 / 1195.0;
    private static final double LIST_TOP    =  185.0 /  896.0;   // Well below the 139-177 header bar
    private static final double LIST_BOTTOM =   88.0 /  896.0;   // Above the bottom buttons

    // "Load Selected Game" button in Load_Game.jpg: x in [751, 918], y in [833, 875]
    private static final double LOAD_X = 751.0 / 1195.0;
    private static final double LOAD_Y = 833.0 /  896.0;
    private static final double LOAD_W = 168.0 / 1195.0;
    private static final double LOAD_H =  43.0 /  896.0;

    // "Delete Save" button in Load_Game.jpg: x in [936, 1047], y in [833, 875]
    private static final double DEL_X =  936.0 / 1195.0;
    private static final double DEL_Y =  833.0 /  896.0;
    private static final double DEL_W =  112.0 / 1195.0;
    private static final double DEL_H =   43.0 /  896.0;

    // "Back" button in Load_Game.jpg: x in [1065, 1176], y in [833, 875]
    private static final double BACK_X = 1065.0 / 1195.0;
    private static final double BACK_Y =  833.0 /  896.0;
    private static final double BACK_W =  112.0 / 1195.0;
    private static final double BACK_H =   43.0 /  896.0;

    // ── Transparent button styling with hover glow for image-based buttons ──
    private static final String BTN_IDLE =
        "-fx-background-color: transparent; " +
        "-fx-background-radius: 4; " +
        "-fx-border-color: transparent;";

    private static final String BTN_HOVER =
        "-fx-background-color: rgba(255, 255, 255, 0.22); " +
        "-fx-background-radius: 4; " +
        "-fx-border-color: rgba(200, 220, 255, 0.6); " +
        "-fx-border-radius: 4; " +
        "-fx-border-width: 1.5;";

    private static final String BTN_PRESSED =
        "-fx-background-color: rgba(255, 255, 255, 0.35); " +
        "-fx-background-radius: 4; " +
        "-fx-border-color: rgba(255, 255, 255, 0.9); " +
        "-fx-border-radius: 4; " +
        "-fx-border-width: 1.5;";

    // ── Slot row styling ──
    private static final String SLOT_NORMAL =
        "-fx-background-color: rgba(14, 25, 48, 0.90); " +
        "-fx-text-fill: #DCE8F8; " +
        "-fx-font-family: 'Segoe UI', sans-serif; " +
        "-fx-font-size: 13.5px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 8 18; " +
        "-fx-border-color: #385072; " +
        "-fx-border-width: 1; " +
        "-fx-alignment: CENTER_LEFT;";

    private static final String SLOT_HOVER =
        "-fx-background-color: rgba(32, 60, 108, 0.95); " +
        "-fx-text-fill: #FFFFFF; " +
        "-fx-font-family: 'Segoe UI', sans-serif; " +
        "-fx-font-size: 13.5px; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 8 18; " +
        "-fx-border-color: #8AB8EE; " +
        "-fx-border-width: 1.5; " +
        "-fx-font-weight: bold; " +
        "-fx-alignment: CENTER_LEFT;";

    private static final String SLOT_SELECTED =
        "-fx-background-color: rgba(45, 95, 175, 0.95); " +
        "-fx-text-fill: #FFFFFF; " +
        "-fx-font-family: 'Segoe UI', sans-serif; " +
        "-fx-font-size: 13.5px; " +
        "-fx-font-weight: bold; " +
        "-fx-cursor: hand; " +
        "-fx-padding: 8 18; " +
        "-fx-border-color: #E2EEFC; " +
        "-fx-border-width: 2; " +
        "-fx-alignment: CENTER_LEFT;";

    private static final String SLOT_EMPTY =
        "-fx-background-color: rgba(60, 60, 60, 0.65); " +
        "-fx-text-fill: #A0A0A0; " +
        "-fx-font-family: 'Segoe UI', sans-serif; " +
        "-fx-font-size: 13.5px; " +
        "-fx-padding: 8 18; " +
        "-fx-border-color: #555555; " +
        "-fx-border-width: 1; " +
        "-fx-alignment: CENTER_LEFT;";

    @FXML
    public void initialize() {
        // Automatically extend background image to match rootPane dimensions
        loadGameImageView.fitWidthProperty().bind(rootPane.widthProperty());
        loadGameImageView.fitHeightProperty().bind(rootPane.heightProperty());

        // Overlay buttons: make them transparent so the artwork under them shines through cleanly
        initOverlayButton(backButton);
        initOverlayButton(loadSelectedButton);
        initOverlayButton(deleteButton);

        // Make ScrollPane transparent
        saveScrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        // Reposition all components proportionally whenever window is resized or initially shown
        rootPane.widthProperty().addListener((obs, o, n) -> repositionAll());
        rootPane.heightProperty().addListener((obs, o, n) -> repositionAll());
        Platform.runLater(this::repositionAll);

        // Populate the save slots
        populateSaveSlots();

        // Keyboard navigation: ESC goes back
        rootPane.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(event -> {
                    if (event.getCode() == KeyCode.ESCAPE) onBackClicked();
                });
            }
        });
    }

    private void initOverlayButton(Button button) {
        if (button == null) return;
        button.setCursor(Cursor.HAND);
        button.setStyle(BTN_IDLE);
        button.setOnMouseEntered(e -> button.setStyle(BTN_HOVER));
        button.setOnMouseExited(e -> button.setStyle(BTN_IDLE));
        button.setOnMousePressed(e -> button.setStyle(BTN_PRESSED));
        button.setOnMouseReleased(e -> button.setStyle(button.isHover() ? BTN_HOVER : BTN_IDLE));
    }

    /** Position all dynamic elements proportionally over the background image. */
    private void repositionAll() {
        double w = rootPane.getWidth();
        double h = rootPane.getHeight();
        if (w <= 0 || h <= 0) return;

        // Position the scrollpane containing save slots cleanly between the header and bottom buttons
        AnchorPane.setLeftAnchor(saveScrollPane,   w * LIST_LEFT);
        AnchorPane.setRightAnchor(saveScrollPane,  w * LIST_RIGHT);
        AnchorPane.setTopAnchor(saveScrollPane,    h * LIST_TOP);
        AnchorPane.setBottomAnchor(saveScrollPane, h * LIST_BOTTOM);

        // Position transparent overlay buttons directly over the drawn artwork
        setButtonBounds(loadSelectedButton, w * LOAD_X, h * LOAD_Y, w * LOAD_W, h * LOAD_H);
        setButtonBounds(deleteButton,       w * DEL_X,  h * DEL_Y,  w * DEL_W,  h * DEL_H);
        setButtonBounds(backButton,         w * BACK_X, h * BACK_Y, w * BACK_W, h * BACK_H);
    }

    private void setButtonBounds(Button button, double x, double y, double width, double height) {
        button.setLayoutX(x);
        button.setLayoutY(y);
        button.setPrefWidth(width);
        button.setPrefHeight(height);
    }

    private void populateSaveSlots() {
        if (saveListContainer == null) return;
        saveListContainer.getChildren().clear();
        selectedSlot = -1;

        List<SaveManager.SaveEntry> saves = SaveManager.loadAll();

        for (int i = 0; i < saves.size(); i++) {
            SaveManager.SaveEntry entry = saves.get(i);
            Button slotBtn;

            if (entry != null) {
                // Format with consistent spacing
                slotBtn = new Button(
                    String.format("Slot %d    %-22s    %s", entry.slot, entry.dateTime, entry.location)
                );
                slotBtn.setStyle(SLOT_NORMAL);

                final int slot = entry.slot;
                slotBtn.setOnMouseEntered(e -> {
                    if (selectedSlot != slot) slotBtn.setStyle(SLOT_HOVER);
                });
                slotBtn.setOnMouseExited(e -> {
                    if (selectedSlot != slot) slotBtn.setStyle(SLOT_NORMAL);
                });
                slotBtn.setOnAction(e -> {
                    selectedSlot = slot;
                    // Reset all slots, highlight selected
                    saveListContainer.getChildren().forEach(n -> {
                        if (n instanceof Button b && !b.isDisable()) b.setStyle(SLOT_NORMAL);
                    });
                    slotBtn.setStyle(SLOT_SELECTED);
                });
            } else {
                slotBtn = new Button(String.format("Slot %d    — Empty —", (i + 1)));
                slotBtn.setDisable(true);
                slotBtn.setStyle(SLOT_EMPTY);
            }

            slotBtn.setMaxWidth(Double.MAX_VALUE);
            saveListContainer.getChildren().add(slotBtn);
        }
    }

    // ── Bottom-row button handlers ──

    @FXML
    private void onLoadSelectedClicked() {
        if (selectedSlot < 1) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Please select a saved slot to load.");
            alert.setHeaderText(null);
            alert.setTitle("Load Game");
            alert.showAndWait();
            return;
        }
        loadGame(selectedSlot);
    }

    @FXML
    private void onDeleteClicked() {
        if (selectedSlot < 1) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Please select a saved slot to delete.");
            alert.setHeaderText(null);
            alert.setTitle("Delete Save");
            alert.showAndWait();
            return;
        }

        // Confirm before deleting
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete Slot " + selectedSlot + "?",
                ButtonType.YES, ButtonType.NO);
        confirm.setTitle("Delete Save");
        confirm.setHeaderText(null);
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.YES) {
            SaveManager.delete(selectedSlot);
            populateSaveSlots(); // refresh list
        }
    }

    @FXML
    private void onBackClicked() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(returnScene));
            rootPane.getScene().setRoot(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ── Load game logic ──

    private void loadGame(int slot) {
        String sceneFxml = SaveManager.getScene(slot);
        if (sceneFxml == null) return;
        SaveManager.loadPointsForSlot(slot);
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(sceneFxml));
            Parent root = loader.load();
            rootPane.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
