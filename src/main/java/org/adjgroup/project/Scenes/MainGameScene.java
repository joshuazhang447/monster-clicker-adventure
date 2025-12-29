package org.adjgroup.project.Scenes;

import javafx.scene.Scene;
import org.adjgroup.project.Const;
import org.adjgroup.project.Panes.MainGamePane;

public class MainGameScene extends Scene
{
    public MainGameScene()
    {
        super(Const.mainGamePane, Const.SCREEN_WIDTH*3, Const.SCREEN_HEIGHT*3);
    }
}
