package org.adjgroup.project.Panes;

import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.util.Duration;
import org.adjgroup.project.Const;
import org.adjgroup.project.GameController;

/**
 * THis contains all credit screen animation
 */
public class CreditsPane extends StackPane {

    //Variables
    private SequentialTransition mainSequence;
    private VBox centerVbox;
    private HBox developerHbox;
    private HBox developers; // HBox containing allDevs Text
    private HBox thanksHbox;
    private HBox thanksListHBox; // HBox containing thanksList Text

    // Animation initial values (for resetting)
    private final double INITIAL_CENTER_VBOX_OPACITY = 0;
    private final double INITIAL_CENTER_VBOX_TRANSLATE_Y = 50;
    private final double INITIAL_HEADER_OPACITY = 0;
    private final double INITIAL_HEADER_TRANSLATE_Y = 30;
    private final double INITIAL_DEVLIST_OPACITY = 0;
    private final double INITIAL_DEVLIST_TRANSLATE_X = -300;
    private final double INITIAL_THANKSLIST_OPACITY = 0;
    private final double INITIAL_THANKSLIST_TRANSLATE_X = 300;


    public CreditsPane() {
        // Image for the background
        Image backgroundImage = new Image(getClass().getResourceAsStream("/org/adjgroup/project/UI/CreditsUI/CreditsBorder.jpg"));
        ImageView backgroundImageView = new ImageView(backgroundImage);

        // Font
        Font pixelFont = Font.loadFont(getClass().getResourceAsStream("/org/adjgroup/project/Font/pixelFont.ttf"), 18);
        Font symbolFont = Font.loadFont(getClass().getResourceAsStream("/org/adjgroup/project/Font/Retromoticons.ttf"), 24);

        //Center Vbox
        centerVbox = new VBox();
        centerVbox.setAlignment(Pos.CENTER);
        // Initial state set in resetAnimation

        //Developer Text
        developerHbox = new HBox();
        developerHbox.setAlignment(Pos.CENTER);

        Text developer = new Text(" Developer");
        developer.setFill(Color.WHITESMOKE);
        developer.setFont(pixelFont);

        Text star = new Text("N");
        star.setFont(symbolFont);
        star.setFill(Color.WHITESMOKE);

        // All Developers in the HBox
        developers = new HBox();
        developers.setAlignment(Pos.CENTER);
        Text devText1 = new Text("Developer: ");
        Text dev1 = new Text("Adam Larsh");
        HBox dev1Box = new HBox(devText1,dev1);
        Text devText2 = new Text("Developer: ");
        Text dev2 = new Text("Dillon Bell");
        HBox dev2Box = new HBox(devText2,dev2);
        Text devText3 = new Text("Developer: ");
        Text dev3 = new Text("Joshua Z");
        HBox dev3Box = new HBox(devText3,dev3);
        VBox devs = new VBox(dev1Box,dev2Box,dev3Box);
        devText1.setFont(pixelFont);
        devText2.setFont(pixelFont);
        devText3.setFont(pixelFont);
        dev1.setFont(pixelFont);
        dev2.setFont(pixelFont);
        dev3.setFont(pixelFont);
        devText1.setFill(Color.WHITESMOKE);
        devText2.setFill(Color.WHITESMOKE);
        devText3.setFill(Color.WHITESMOKE);
        dev1.setFill(Color.GREEN);
        dev2.setFill(Color.RED);
        dev3.setFill(Color.BLUE);
        developers.getChildren().addAll(devs);


        //The entire developer Text HBox (Header)
        developerHbox.getChildren().addAll(star, developer);
        // Initial state set in resetAnimation


        //Special Thanks Text
        thanksHbox = new HBox();
        thanksHbox.setAlignment(Pos.CENTER);

        //Special Thanks Text (Header)
        Text specialThanks = new Text(" Special Thanks");
        specialThanks.setFont(pixelFont);
        specialThanks.setFill(Color.WHITESMOKE);
        //Heart symbol
        Text heart = new Text("$");
        heart.setFont(symbolFont);
        heart.setFill(Color.RED);
        //ThanksList
        thanksListHBox = new HBox();
        thanksListHBox.setAlignment(Pos.CENTER);

        //Add more credits here!!!
        Text thanksList = new Text("Fonts: \n" + "  PixelFont by m5x7\n" + "  Retro Icons by RPLv\n" + "Assets:\n" + "  Icons/Pattern pack by Piixl\n" + "  CombatRPG by BKX1" + "  Slash Animation by Frostwindz\n" + "  Shop Asset by SlowDevelopment\n" + "  Sword Icons by ELV Games\n" + "  BGM by David Fesliyan");

        thanksList.setFont(pixelFont);
        thanksList.setFill(Color.WHITESMOKE);

        thanksHbox.getChildren().addAll(heart, specialThanks);
        // Initial state set in resetAnimation
        thanksListHBox.getChildren().addAll(thanksList);
        // Initial state set in resetAnimation

        //Vbox adds all nodes
        centerVbox.getChildren().addAll(developerHbox, developers, thanksHbox, thanksListHBox);
        centerVbox.setScaleX(2);
        centerVbox.setScaleY(2);
        // Initial translation set in resetAnimation


        // Use the stack pane for the background as the first layer, while the second layer being BorderPane
        BorderPane creditScreenLayer2 = new BorderPane();
        this.getChildren().addAll(backgroundImageView, creditScreenLayer2);

        // Developer credits
        creditScreenLayer2.setCenter(centerVbox);

        //!!!!!!!!! Adjust the size if we want to add more credits
        BorderPane.setMargin(centerVbox, new Insets(-42, 0, 0, 0));


        // The return button
        Image returnButton = new Image(getClass().getResourceAsStream("/org/adjgroup/project/UI/CreditsUI/ReturnBack.png"));
        ImageView returnButtonImageView = new ImageView(returnButton);
        creditScreenLayer2.setBottom(returnButtonImageView);
        BorderPane.setAlignment(returnButtonImageView, Pos.BOTTOM_RIGHT);
        BorderPane.setMargin(returnButtonImageView, new Insets(0, 47, 42, 0));
        returnButtonImageView.setOnMouseClicked(event -> {
            // Stop animation if user clicks back during animation playing
            if (mainSequence != null && mainSequence.getStatus() == Animation.Status.RUNNING) {
                mainSequence.stop();
            }
            GameController.mainStage.setScene(Const.mainMenu);
        });
        returnButtonImageView.setOnMouseEntered(
                event -> {
                    ScaleTransition bounce = new ScaleTransition(Duration.millis(100), returnButtonImageView);
                    bounce.setToX(0.9);
                    bounce.setToY(0.9);
                    bounce.setAutoReverse(true);
                    bounce.setCycleCount(2);
                    bounce.play();
                }
        );

        // All animations

        //Fade in animation for the centerBox
        FadeTransition centerFade = new FadeTransition(Duration.seconds(0.5), centerVbox);
        centerFade.setFromValue(INITIAL_CENTER_VBOX_OPACITY);
        centerFade.setToValue(1);

        //Slide centerVbox vertically
        TranslateTransition centerSlide = new TranslateTransition(Duration.seconds(1.5), centerVbox);
        centerSlide.setFromY(INITIAL_CENTER_VBOX_TRANSLATE_Y);
        centerSlide.setToY(0);

        //Fade in the two section headers
        FadeTransition devHeaderFade = new FadeTransition(Duration.seconds(1), developerHbox);
        devHeaderFade.setFromValue(INITIAL_HEADER_OPACITY);
        devHeaderFade.setToValue(1);

        FadeTransition thanksHeaderFade = new FadeTransition(Duration.seconds(1), thanksHbox);
        thanksHeaderFade.setFromValue(INITIAL_HEADER_OPACITY);
        thanksHeaderFade.setToValue(1);

        //Slide the headers up to their positions (Note: These seem unused in the original sequence, but kept for potential future use)
        TranslateTransition devHeaderSlideUp = new TranslateTransition(Duration.seconds(0.8), developerHbox);
        devHeaderSlideUp.setFromY(INITIAL_HEADER_TRANSLATE_Y);
        devHeaderSlideUp.setToY(0);

        TranslateTransition thanksHeaderSlideUp = new TranslateTransition(Duration.seconds(0.8), thanksHbox);
        thanksHeaderSlideUp.setFromY(INITIAL_HEADER_TRANSLATE_Y);
        thanksHeaderSlideUp.setToY(0);

        //Developer list from the left
        TranslateTransition devListSlide = new TranslateTransition(Duration.seconds(1), developers);
        devListSlide.setFromX(INITIAL_DEVLIST_TRANSLATE_X);
        devListSlide.setToX(0);

        FadeTransition devListFade = new FadeTransition(Duration.seconds(0.8), developers);
        devListFade.setFromValue(INITIAL_DEVLIST_OPACITY);
        devListFade.setToValue(1);

        ParallelTransition devListAnimation = new ParallelTransition(devListSlide, devListFade);

        //Thanks list from the right
        TranslateTransition thanksListSlide = new TranslateTransition(Duration.seconds(1), thanksListHBox);
        thanksListSlide.setFromX(INITIAL_THANKSLIST_TRANSLATE_X);
        thanksListSlide.setToX(0);

        FadeTransition thanksListFade = new FadeTransition(Duration.seconds(0.8), thanksListHBox);
        thanksListFade.setFromValue(INITIAL_THANKSLIST_OPACITY);
        thanksListFade.setToValue(1);

        ParallelTransition thanksListAnimation = new ParallelTransition(thanksListSlide, thanksListFade);

        // Sequence Animation
        mainSequence = new SequentialTransition(
                centerFade,
                centerSlide,
                new ParallelTransition(
                        devListAnimation,
                        thanksListAnimation
                )
        );


        this.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                resetAnimation();
            } else {
                if (mainSequence != null && mainSequence.getStatus() == Animation.Status.RUNNING) {
                    mainSequence.stop();
                }
            }
        });
        resetAnimation();
    }

    /**
     * This method resets and plays the animation
     */
    public void playAnimation() {
        resetAnimation();
        mainSequence.play();
    }

    /**
     * Stops all animation and resets everything
     */
    private void resetAnimation() {
        // System.out.println("resetAnimation called");
        // Stop the animation if it's running
        if (mainSequence != null && mainSequence.getStatus() == Animation.Status.RUNNING) {
            mainSequence.stop();
        }

        // Reset VBox container
        if (centerVbox != null) {
            centerVbox.setOpacity(INITIAL_CENTER_VBOX_OPACITY);
            centerVbox.setTranslateY(INITIAL_CENTER_VBOX_TRANSLATE_Y);
            centerVbox.setTranslateX(0); // Ensure X is reset if ever animated
        }

        // Reset Developer Header HBox
        if (developerHbox != null) {
            developerHbox.setOpacity(1);
            developerHbox.setTranslateY(0);
            developerHbox.setTranslateX(0);
        }

        // Reset Developer List HBox
        if (developers != null) {
            developers.setOpacity(INITIAL_DEVLIST_OPACITY);
            developers.setTranslateX(INITIAL_DEVLIST_TRANSLATE_X);
            developers.setTranslateY(0);
        }

        // Reset Thanks Header HBox
        if (thanksHbox != null) {
            thanksHbox.setOpacity(1);
            thanksHbox.setTranslateY(0);
            thanksHbox.setTranslateX(0);
        }

        // Reset Thanks List HBox
        if (thanksListHBox != null) {
            thanksListHBox.setOpacity(INITIAL_THANKSLIST_OPACITY);
            thanksListHBox.setTranslateX(INITIAL_THANKSLIST_TRANSLATE_X);
            thanksListHBox.setTranslateY(0);
        }
    }
}