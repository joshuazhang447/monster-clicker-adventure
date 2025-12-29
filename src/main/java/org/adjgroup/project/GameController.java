package org.adjgroup.project;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.adjgroup.project.Scenes.IntroOneScene;
import java.io.IOException;

public class GameController extends Application {
    public static Stage mainStage;

    /**
     * The GameController that launches the game to the Intro Screen and sets the title and icon of the game
     *
     * @param stage the stage that JavaFX creates when the start method is launched
     */
    @Override
    public void start(Stage stage) throws IOException {
        mainStage = stage;
        mainStage.setTitle("Monster Clicker Adventure v1.02");
        mainStage.getIcons().add(new Image(getClass().getResourceAsStream("/org/adjgroup/project/Icon/Icon.png")));
        mainStage.setScene(new IntroOneScene()); //Runs from intro screen
        mainStage.show();
        mainStage.setResizable(false);
    }

    public static void main(String[] args) {
        Application.launch();
    }
}