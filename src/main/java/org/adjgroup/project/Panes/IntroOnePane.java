package org.adjgroup.project.Panes;

import javafx.geometry.Pos;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import org.adjgroup.project.Const;

import static org.adjgroup.project.Fonts.getPixelFont;

/**
 * This is the intro animation
 */
public class IntroOnePane extends StackPane {
    private MediaPlayer mediaPlayer;

    public IntroOnePane() {
        // Create BorderPane as root
        BorderPane root = new BorderPane();

        // Get the Pixel fonts
        Font pixelFont = getPixelFont(68);
        Font smallerPixelFont = getPixelFont(48);

        // Background
        Rectangle background = new Rectangle(Const.SCREEN_WIDTH * 3, Const.SCREEN_HEIGHT * 3);
        background.setFill(Color.BLACK);

        // Group Text
        Text companyName = new Text("Group");
        companyName.setFont(pixelFont);
        companyName.setFill(Color.WHITE);
        companyName.setOpacity(0);

        // Logo
        Image logoImage = new Image(getClass().getResourceAsStream("/org/adjgroup/project/UI/CreditsUI/ADJLogo.png"));
        ImageView logo = new ImageView(logoImage);
        logo.setFitWidth(0);
        logo.setFitHeight(0);
        logo.setPreserveRatio(true);

        // Present Text
        Text presentsText = new Text("Presents");
        presentsText.setFont(smallerPixelFont);
        presentsText.setFill(Color.LIGHTBLUE);
        presentsText.setOpacity(0);

        // Make four blocks from the Intro Functions.
        Rectangle pixelBlock1 = IntroFuncs.createPixelBlock(Color.BLUE, 40, 40, -200, 100);
        Rectangle pixelBlock2 = IntroFuncs.createPixelBlock(Color.ORANGE, 30, 30, 200, 150);
        Rectangle pixelBlock3 = IntroFuncs.createPixelBlock(Color.RED, 25, 25, -150, -100);
        Rectangle pixelBlock4 = IntroFuncs.createPixelBlock(Color.GREEN, 35, 35, 150, -120);

        // Set up a VBox, make it center
        VBox center = new VBox(logo, companyName, presentsText);
        center.setSpacing(20);
        center.setAlignment(Pos.CENTER);
        root.setCenter(center);

        this.getChildren().addAll(background, pixelBlock1, pixelBlock2, pixelBlock3, pixelBlock4, root);

        // Apply glow on the present text
        Glow glow = new Glow();
        glow.setLevel(0.7);
        presentsText.setEffect(glow);

        // Play Intro Music
        playIntroMusic();

        // Load the animation from the intro function
        IntroFuncs.setupAnimations(logo, companyName, presentsText, pixelBlock1, pixelBlock2, pixelBlock3, pixelBlock4);
    }


    // This will be removed when I integrate it with audio manager
    private void playIntroMusic() {
        try {
            String musicFile = "/org/adjgroup/project/audio/IntroAudio1.mp3";
            Media sound = new Media(getClass().getResource(musicFile).toExternalForm());
            mediaPlayer = new MediaPlayer(sound);
            mediaPlayer.setVolume(0.7);
            mediaPlayer.play();
        } catch (Exception e) {
            System.out.println("Error loading intro music: " + e.getMessage());
        }
    }
}
