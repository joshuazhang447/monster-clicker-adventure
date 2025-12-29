package org.adjgroup.project.Panes;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;
import org.adjgroup.project.Const;
import org.adjgroup.project.GameController;
import org.adjgroup.project.Saving;

/**
 * SettingsPane is a StackPane that is the settings menu of the game.
 * It allows you to adjust volume settings and navigate between scenes.
 */
public class SettingsPane extends StackPane
{

    /**
     * This is the SettingsPane, this uses the UI components such as sliders, buttons, and labels.
     */
    public SettingsPane()
    {
        this.setPrefSize(320 * 3, 240 * 3);

        // Background Image
        ImageView background = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/LevelBackgrounds/SettingsBackground.png")));
        background.setFitWidth(320 * 3); // Scale the background to fit the screen
        background.setFitHeight(240 * 3);

        // Centered Image (Panel for settings UI)
        ImageView panelImage = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/Settings/SettingsBox.png")));
        panelImage.setFitWidth(500); // Set width of the panel image
        panelImage.setFitHeight(600); // Set height of the panel image

        // Font
        Font pixelFont = Font.loadFont(getClass().getResourceAsStream("/org/adjgroup/project/Font/pixelFont.ttf"), 24); // Small font for labels
        Font pixelFont1 = Font.loadFont(getClass().getResourceAsStream("/org/adjgroup/project/Font/pixelFont.ttf"), 50); // Larger font for title

        // Settings title label
        Label settingsLabel = new Label("Game Settings");
        settingsLabel.setFont(pixelFont1);
        settingsLabel.setTextFill(Color.WHITE);
        StackPane.setAlignment(settingsLabel, Pos.TOP_CENTER);
        settingsLabel.setPadding(new Insets(110, 0, 0, 0)); // Add padding at the top to push the title down

        // Volume Controls
        // Main volume label and slider
        Label mainVolumeLabel = new Label("Main Volume:");
        mainVolumeLabel.setFont(pixelFont);
        Slider mainVolumeSlider = new Slider(0, 100, 50); // Slider from 0 to 100 with a default value of 50
        mainVolumeSlider.setMinWidth(200);
        mainVolumeSlider.setMaxWidth(300);

        // Music volume label and slider
        Label musicLabel = new Label("Music Volume:");
        musicLabel.setFont(pixelFont);
        Slider musicSlider = new Slider(0, 100, 50);
        musicSlider.setMinWidth(200);
        musicSlider.setMaxWidth(300);

        // Sound effects volume label and slider
        Label sfxLabel = new Label("Sound Effects Volume:");
        sfxLabel.setFont(pixelFont);
        Slider sfxSlider = new Slider(0, 100, 50);
        sfxSlider.setMinWidth(200);
        sfxSlider.setMaxWidth(300);

        // HBox to align the label and slider horizontally
        HBox masterBox = new HBox(10, mainVolumeLabel, mainVolumeSlider);
        masterBox.setAlignment(Pos.CENTER);

        HBox musicBox = new HBox(10, musicLabel, musicSlider);
        musicBox.setAlignment(Pos.CENTER);

        HBox sfxBox = new HBox(10, sfxLabel, sfxSlider);
        sfxBox.setAlignment(Pos.CENTER);

        // Add listeners to sliders

        // Master volume slider listener
        mainVolumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            double masterVolume = newValue.doubleValue() / 100.0;  // Convert the slider value (0-100) to a range (0.0-1.0) for the volume
            Const.audioManager.setMasterVolume(masterVolume);  // Set the master volume using the AudioManager instance
        });

        // Music volume slider listener
        musicSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            double musicVolume = newValue.doubleValue() / 100.0; // Convert the slider value (0-100) to a range (0.0-1.0) for the volume
            Const.audioManager.setMusicVolume(musicVolume); // Set the music volume using the AudioManager instance
        });

        // Sound effects volume slider listener
        sfxSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            double sfxVolume = newValue.doubleValue() / 100.0; // Convert the slider value (0-100) to a range (0.0-1.0) for the volume
            Const.audioManager.setSfxVolume(sfxVolume); // Set the sound effects volume using the AudioManager instance
        });

        // Buttons for Save and main menu
        Image backImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/Settings/BackButton.png"));
        Image mainMenuImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/Settings/MainMenuButton.png"));
        Image saveImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/Settings/SaveButton.png"));

        Button backButton = createImageButton(backImg, 140, 50);
        Button mainMenuButton = createImageButton(mainMenuImg, 140, 50);
        Button saveButton = createImageButton(saveImg, 140, 50);

        buttonAffects(backButton);
        buttonAffects(mainMenuButton);
        buttonAffects(saveButton);

        backButton.setOnMouseClicked(e ->
        {
            if(Const.mainMenuPane.fromMM == true)
            {
                GameController.mainStage.setScene(Const.mainMenu);
                Const.mainMenuPane.fromMM = false;
            }
            else {
                GameController.mainStage.setScene(Const.mainGame);
            }
        });
        mainMenuButton.setOnMouseClicked(event -> GameController.mainStage.setScene(Const.mainMenu));
        saveButton.setOnMouseClicked(event -> Saving.saveGame());

        // VBox Layout for the entire settings UI
        VBox settingsContainer = new VBox(40, masterBox, musicBox, sfxBox, saveButton, backButton, mainMenuButton);
        settingsContainer.setAlignment(Pos.CENTER);
        settingsContainer.setPadding(new Insets(20)); // Add padding around the container

        // Stack elements (Background -> Panel -> Settings UI)
        StackPane panelContainer = new StackPane(panelImage, settingsContainer);
        StackPane.setAlignment(panelContainer, Pos.CENTER);

        this.getChildren().addAll(background, panelContainer, settingsLabel);
    }

    /**
     * Creates a button with an image as its graphic. This is used for all the buttons
     * @param image The image to display on the button.
     * @param width The width of the button.
     * @param height The height of the button.
     * @return A button with the specified image and dimensions.
     */
    private Button createImageButton(Image image, double width, double height) {
        ImageView imageView = new ImageView(image);  // Create an ImageView with the given image
        imageView.setFitWidth(width);  // Set the width of the ImageView
        imageView.setFitHeight(height);  // Set the height of the ImageView

        Button button = new Button();  // Create a new button
        button.setGraphic(imageView);  // Set the image as the button graphic
        button.setPrefSize(width, height);  // Set preferred size of the button
        button.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-width: 0;");  // Remove background and borders
        return button;  // Return the button
    }

    /**
     * Adds hover and click effects to a button, including a glow and scale animation.
     * @param button The button to apply effects to.
     */
    private void buttonAffects(Button button)
    {
        // Create a glow effect for the button
        DropShadow glow = new DropShadow(10, Color.ROSYBROWN);

        // Create a scaling transition when the mouse hovers over the button
        ScaleTransition st = new ScaleTransition(Duration.millis(300), button);
        st.setToX(1.1); // 1.1 = 110% in width
        st.setToY(1.1); // 1.1 = 110% in height
        st.setAutoReverse(true); // Make the scale transition reverse
        st.setCycleCount(2);

        // Play hover sound from AudioManager
        AudioClip hoverSound = Const.audioManager.hoverSound;

        // Event listener for when the mouse enters the button area
        button.setOnMouseEntered(e ->
        {
            st.play();
            button.setEffect(glow);
            button.setScaleX(1.1); // Increase width by 10%
            button.setScaleY(1.1); // Increase height by 10%
            hoverSound.play();  // Play hover sound
        });

        // Event listener for when the mouse exits the button area
        button.setOnMouseExited(e ->
        {
            button.setEffect(null);
            button.setScaleX(1.0); // Reset to normal size
            button.setScaleY(1.0);
        });

        // Event listener for mouse click to create a bounce effect
        button.setOnMouseClicked(e ->
        {
            ScaleTransition bounce = new ScaleTransition(Duration.millis(100), button);
            bounce.setToX(0.9);
            bounce.setToY(0.9);
            bounce.setAutoReverse(true);
            bounce.setCycleCount(2);
            bounce.play();
        });
    }
}
