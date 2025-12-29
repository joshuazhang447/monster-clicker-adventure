package org.adjgroup.project.Panes;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;
import javafx.util.Duration;
import org.adjgroup.project.Const;
import org.adjgroup.project.Fonts;
import org.adjgroup.project.GameController;
import java.util.Random;

/**
 * The ClickToContinueIntroPane class is a introductory screen that
 * displays a "Click to Continue" message with a randomly changing background.
 * The background changes every 5 seconds with a fade-out and fade-in transition.
 * Clicking on the pane transitions the game to the main menu.
 */
public class ClickToContinueIntroPane extends StackPane {
    /**
     * Array of background image file paths.
     */
    public static String[] backgroundImages = {
            "/org/adjgroup/project/LevelBackgrounds/Level2.png",
            "/org/adjgroup/project/LevelBackgrounds/Level3.png",
            "/org/adjgroup/project/LevelBackgrounds/Level4.png",
            "/org/adjgroup/project/LevelBackgrounds/Level5.png",
            "/org/adjgroup/project/LevelBackgrounds/Level6.png",
            "/org/adjgroup/project/LevelBackgrounds/Level7.png",
            "/org/adjgroup/project/LevelBackgrounds/Level8.png",
            "/org/adjgroup/project/LevelBackgrounds/Level9.png",
            "/org/adjgroup/project/LevelBackgrounds/Level10.png"
    };

    /**
     * Constructor that makes the pane, sets up background transitions, and handles click events.
     */
    public ClickToContinueIntroPane()
    {
        Const.audioManager.ctcMusic();
        // Set the initial background image (set to a random one)
        setRandomBackgroundImage();

        // Create the "Click to Continue" text
        Label clickToContinueLabel = new Label("Click to Continue");
        clickToContinueLabel.setFont(Fonts.getPixelFont(72));
        clickToContinueLabel.setTextFill(Color.WHITE);
        clickToContinueLabel.setTextAlignment(TextAlignment.CENTER);

        // Add the label to the StackPane (centered by default)

        this.getChildren().add(clickToContinueLabel);

        fadeIn();

        // Create a Timeline to change the background image at intervals
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                fadeOutAndChangeBackground(); // Trigger fade-out and background change
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        // Add click handler to proceed to the main game
        this.setOnMouseClicked(event -> {
                GameController.mainStage.setScene(Const.mainMenu);
                Const.audioManager.musicPlayer.stop();
                Const.audioManager.MGMusic();
        });
    }

    /**
     * Sets a random background image from the predefined array.
     */
    private void setRandomBackgroundImage() {
        Random rand = new Random();
        int randomIndex = rand.nextInt(backgroundImages.length); // Random index for available background images

        // Set the new background image for the StackPane
        String randomImagePath = backgroundImages[randomIndex];
        Image backgroundImg = new Image(getClass().getResourceAsStream(randomImagePath));
        this.setBackground(new Background(new BackgroundImage(backgroundImg, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,BackgroundPosition.CENTER,BackgroundSize.DEFAULT)));
    }

    /**
     * Handles the transition effect for changing the background image.
     * Fades out the current image before setting a new one and fading it in.
     */
    private void fadeOutAndChangeBackground() {
        // Fade out the current background image
        FadeTransition fadeOut = new FadeTransition(Duration.seconds(2), this);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.1);

        // When fade out finishes, change the background image and fade it in
        fadeOut.setOnFinished(event -> {
            setRandomBackgroundImage(); // Change background image
            fadeIn(); // Start fade-in for the new background
        });

        fadeOut.play();
    }

    /**
     * Fades in the new background image.
     */
    private void fadeIn() {
        // Fade in the new background image
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), this);
        fadeIn.setFromValue(0.1);
        fadeIn.setToValue(1.0);
        fadeIn.play();
    }
}
