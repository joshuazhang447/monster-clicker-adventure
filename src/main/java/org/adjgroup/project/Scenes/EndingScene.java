package org.adjgroup.project.Scenes;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import org.adjgroup.project.Const;
import org.adjgroup.project.GameController;
import org.adjgroup.project.Panes.EndingPane;
import org.adjgroup.project.Panes.IntroOnePane;

public class EndingScene extends Scene
{

    public EndingScene()
    {
        super(new EndingPane(), Const.SCREEN_WIDTH * 3, Const.SCREEN_HEIGHT * 3);
        this.setOnKeyPressed(event ->
        {
            switch (event.getCode())
            {
                case ESCAPE:
                    GameController.mainStage.setScene(Const.mainMenu);
                    Const.audioManager.musicPlayer.stop();
                    Const.audioManager.MGMusic();
                    break;
            }
        });
    }


}
