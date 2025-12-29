package org.adjgroup.project.Scenes;

import javafx.scene.Scene;
import org.adjgroup.project.Const;
import org.adjgroup.project.Panes.MainMenuPane;

public class MainMenuScene extends Scene
{
    public MainMenuScene()
    {
        super(Const.mainMenuPane, Const.SCREEN_WIDTH*3, Const.SCREEN_HEIGHT*3);
    }
}
