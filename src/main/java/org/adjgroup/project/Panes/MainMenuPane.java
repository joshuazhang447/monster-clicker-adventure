package org.adjgroup.project.Panes;

import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import org.adjgroup.project.Const;
import org.adjgroup.project.GameController;
import org.adjgroup.project.Loading;
import org.adjgroup.project.Saving;

/**
 * The MainMenuPane class is the main menu screen of the game.
 * It includes buttons for navigating to different game sections, like play, load, save,
 * options, credits, and quit.
 *
 * @author Dillon Bell
 * @version 1.0
 * @since 2025-03-04
 */

public class MainMenuPane extends Pane {
    /**
     * A flag to track if the user navigated from the Main Menu.
     */
    boolean fromMM = false;

    /**
     * Creates the main menu with a background and buttons.
     */
    public MainMenuPane()
    {
        this.setPrefSize(320 * 3, 240 * 3);

        // Background Image
        ImageView background = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainMenu/Background.png")));
        background.setFitWidth(320 * 3); // Scale the background to fit the screen
        background.setFitHeight(240 * 3);

        //images for each button
        Image playImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainMenu/Play.png"));
        Image loadImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainMenu/Load.png"));
        Image saveImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainMenu/Save.png"));
        Image optionsImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainMenu/Options.png"));
        Image creditsImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainMenu/Credits.png"));
        Image quitImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainMenu/Quit.png"));

        // Create buttons here
        Button playButton = createImageButton(playImg, 170, 70);
        Button loadButton = createImageButton(loadImg, 170, 70);
        Button saveButton = createImageButton(saveImg, 170, 70);
        Button optionsButton = createImageButton(optionsImg, 170, 70);
        Button creditsButton = createImageButton(creditsImg, 170, 70);
        Button quitButton = createImageButton(quitImg, 170, 70);

        // Set action for each button
        playButton.setOnAction(e -> GameController.mainStage.setScene(Const.mainGame));
        loadButton.setOnAction(e -> Loading.loadGame());
        saveButton.setOnAction(e -> Saving.saveGame());
        optionsButton.setOnAction(e ->
        {
            GameController.mainStage.setScene(Const.settings);
            fromMM = true;
        });
        creditsButton.setOnAction(e -> {
            // Cast Const.credits to CreditsPane to access the playAnimation method
            CreditsPane creditsPane = (CreditsPane) Const.credits.getRoot();
            creditsPane.playAnimation();
            GameController.mainStage.setScene(Const.credits);
        });

        quitButton.setOnAction(e ->
        {
            System.out.println("Quit button clicked!");
            Platform.exit(); // Exit the game
        });

        // Apply hover and click effects to all buttons
        buttonAffects(playButton);
        buttonAffects(loadButton);
        buttonAffects(saveButton);
        buttonAffects(optionsButton);
        buttonAffects(creditsButton);
        buttonAffects(quitButton);

        // Layout the buttons inside a GridPane
        GridPane menuButtons = new GridPane();
        menuButtons.setHgap(30);
        menuButtons.setVgap(50);
        menuButtons.setAlignment(Pos.CENTER);

        // Add buttons to the grid, evey 2 buttons are next to each other
        menuButtons.add(playButton, 0, 0);
        menuButtons.add(loadButton, 1, 0);
        menuButtons.add(saveButton, 0, 1);
        menuButtons.add(optionsButton, 1, 1);
        menuButtons.add(creditsButton, 0, 2);
        menuButtons.add(quitButton, 1, 2);

        // Position the grid of buttons
        menuButtons.setLayoutX((this.getPrefWidth() - 350) / 2);
        menuButtons.setLayoutY((this.getPrefHeight() - 80) / 2);

        this.getChildren().addAll(background, menuButtons);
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
