package org.adjgroup.project.Scenes;

import javafx.scene.Scene;
import org.adjgroup.project.Const;
import org.adjgroup.project.Panes.IntroOnePane;

public class IntroOneScene extends Scene {

    public IntroOneScene() {
        super(new IntroOnePane(), Const.SCREEN_WIDTH*3, Const.SCREEN_HEIGHT*3);
    }
}
