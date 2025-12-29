package org.adjgroup.project.Panes;

import javafx.animation.*;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;
import org.adjgroup.project.Const;
import org.adjgroup.project.GameController;
import org.adjgroup.project.Scenes.ClickToContinueIntroScene;

/**
 * This contains all intro animation functions
 */
public class IntroFuncs {
    /**
     * Takes parameters of the block
     * @param color
     * @param width
     * @param height
     * @param positionX
     * @param positionY
     * @return block
     */
    public static Rectangle createPixelBlock(Color color, double width, double height, double positionX, double positionY) {
        Rectangle block = new Rectangle(width, height);
        block.setFill(color);
        block.setTranslateX(positionX);
        block.setTranslateY(positionY);
        block.setOpacity(0);
        return block;
    }

    /**
     * takes four blocks and creates the animation using random
     * @param logo
     * @param companyName
     * @param presentsText
     * @param pixelBlock1
     * @param pixelBlock2
     * @param pixelBlock3
     * @param pixelBlock4
     */
    public static void setupAnimations(ImageView logo, Text companyName, Text presentsText, Rectangle pixelBlock1, Rectangle pixelBlock2, Rectangle pixelBlock3, Rectangle pixelBlock4) {
        ScaleTransition logoScaleTransition = new ScaleTransition(Duration.seconds(1.5), logo);
        logoScaleTransition.setFromX(0);
        logoScaleTransition.setFromY(0);
        logoScaleTransition.setToX(1);
        logoScaleTransition.setToY(1);

        RotateTransition logoRotateTransition = new RotateTransition(Duration.seconds(1), logo);
        logoRotateTransition.setByAngle(360);

        FadeTransition companyNameFadeIn = new FadeTransition(Duration.seconds(1.2), companyName);
        companyNameFadeIn.setFromValue(0);
        companyNameFadeIn.setToValue(1);

        FadeTransition presentsFadeIn = new FadeTransition(Duration.seconds(1), presentsText);
        presentsFadeIn.setFromValue(0);
        presentsFadeIn.setToValue(1);

        TranslateTransition presentsTranslateTransition = new TranslateTransition(Duration.seconds(1.2), presentsText);
        presentsTranslateTransition.setFromY(50);
        presentsTranslateTransition.setToY(0);
        ParallelTransition pixelBlocksAnimation = new ParallelTransition();

        Rectangle[] pixelBlocks = {pixelBlock1, pixelBlock2, pixelBlock3, pixelBlock4};

        for (Rectangle block : pixelBlocks) {
            FadeTransition blockFade = new FadeTransition(Duration.seconds(0.8), block);
            blockFade.setFromValue(0);
            blockFade.setToValue(0.8);

            TranslateTransition blockMove = new TranslateTransition(Duration.seconds(1.8), block);
            blockMove.setByX(Math.random() * 100 - 50);
            blockMove.setByY(Math.random() * 100 - 50);
            blockMove.setCycleCount(2);
            blockMove.setAutoReverse(true);

            ParallelTransition blockAnimation = new ParallelTransition(block, blockFade, blockMove);
            pixelBlocksAnimation.getChildren().add(blockAnimation);
        }

        ParallelTransition logoIntro = new ParallelTransition(logoScaleTransition, pixelBlocksAnimation);
        ParallelTransition textIntro = new ParallelTransition(companyNameFadeIn, presentsFadeIn, presentsTranslateTransition);

        ScaleTransition presentsPulse = new ScaleTransition(Duration.seconds(0.8), presentsText);
        presentsPulse.setFromX(1.0);
        presentsPulse.setFromY(1.0);
        presentsPulse.setToX(1.1);
        presentsPulse.setToY(1.1);
        presentsPulse.setCycleCount(1);
        presentsPulse.setAutoReverse(true);

        SequentialTransition introSequence = new SequentialTransition(
                logoIntro,
                logoRotateTransition,
                textIntro,
                presentsPulse
        );

        introSequence.play();
        introSequence.setOnFinished(e->{
            GameController.mainStage.setScene(new ClickToContinueIntroScene());
        });

    }
}
