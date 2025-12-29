package org.adjgroup.project.Panes;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import static org.adjgroup.project.Fonts.getPixelFont;

/**
 * The EndingPane class is the final screen displayed when the player defeats
 * the final boss. It shows a message along with a background, character image,
 * and instructions to return to the main menu.
 */
public class EndingPane extends Pane {

    /**
     * This is the EndingPane. This sets up the background, the Label message,
     * and the animated character sprite. The layout of all elements is set to display
     * the Label message and return the user to the main menu when they press the ESCAPE key.
     */
    public EndingPane()
    {
        // Load the pixel font used for the text
        Font pixelFont = getPixelFont(40);

        // Create and set up the background image
        ImageView background = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/LevelBackgrounds/Ending.png")));
        background.setFitWidth(320 * 3);
        background.setFitHeight(240 * 3);

        // Create a semi-transparent rectangle as a background for the text
        Rectangle textBackground = new Rectangle(635, 200, Color.rgb(0, 0, 0, 0.6));
        textBackground.setLayoutX(190);
        textBackground.setLayoutY(530);
        textBackground.setArcWidth(20);
        textBackground.setArcHeight(20);

        // Create the CONGRATULATIONS message
        Label label1 = new Label("CONGRATULATIONS! \n" +
                " You defeated the final boss! \n" +
                "You can now rest in this nice grass field :)\n" +
                "Press the Esc key to return to the main menu!");
        label1.setFont(pixelFont);
        label1.setTextFill(Color.WHITE);
        label1.setTextAlignment(TextAlignment.CENTER);
        label1.setLayoutX(200);
        label1.setLayoutY(550);

        // Load and set up the animated character sprite for the final scene
        ImageView mainCharacter = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/LevelBackgrounds/EndGameChar.gif")));
        mainCharacter.setLayoutX(200);
        mainCharacter.setLayoutY(370);

        // Add all elements
        this.getChildren().addAll(background, mainCharacter, textBackground, label1);
    }

}
