package org.adjgroup.project.Animations;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.adjgroup.project.Fonts;
import org.adjgroup.project.Monsters.Boss.*;
import org.adjgroup.project.Monsters.Crow;
import org.adjgroup.project.Monsters.Werewolf;


//Please read through the animation test for how to use the animation
public class AnimationTest extends Application {
    @Override
    public void start(Stage stage) throws Exception {


        BorderPane root = new BorderPane();
        // Creates a new instance of the Werewolf class.
        Aurelia werewolf = new Aurelia();
        // Creates a new Label object to display the werewolf's health. It initializes the label text with "Health: " followed by the werewolf's current HP.
        Label label = new Label("Health: "+ werewolf.getHP());
        // Sets the font of the label using a custom pixel font of size 50 from the Fonts class.
        label.setFont(Fonts.getPixelFont(50));
        // Sets the label at the bottom region of the BorderPane layout.
        root.setBottom(label);
        // Aligns the label to the center of the bottom region in the BorderPane.
        BorderPane.setAlignment(label, Pos.CENTER);

        //!! Sets the animation ImageView of the werewolf in the center region of the BorderPane.
        root.setCenter(werewolf.getAnimation());
        BorderPane.setAlignment(werewolf.getAnimation(), Pos.CENTER);
        //!! Sets an event handler for mouse click events on the werewolf's animation ImageView. When the animation is clicked, the code within this lambda expression will be executed.
        werewolf.getAnimation().setOnMouseClicked(event -> {

            //!! Calls the takeDamage method of the werewolf object, dealing 2 damage to it. TEST
            werewolf.takeDamage(2);
            // Updates the text of the label to display the werewolf's updated health after taking damage.
            label.setText("Health: "+ werewolf.getHP());
            //Check if the werewolf is dead
            if (werewolf.isKilled()) {
                // If the werewolf is dead, calls the died method to trigger the death animation or action.
                werewolf.died();
            }
        });




        Scene scene = new Scene(root,320 * 3, 240 * 3);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}