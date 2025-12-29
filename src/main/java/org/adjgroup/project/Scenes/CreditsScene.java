package org.adjgroup.project.Scenes;

import javafx.scene.Scene;
import org.adjgroup.project.Const;
import org.adjgroup.project.Panes.CreditsPane;

public class CreditsScene extends Scene
{
    public CreditsScene()
    {
        super(new CreditsPane(), Const.SCREEN_WIDTH*3, Const.SCREEN_HEIGHT*3);
    }
}
