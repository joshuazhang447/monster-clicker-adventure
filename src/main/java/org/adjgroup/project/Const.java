package org.adjgroup.project;

import org.adjgroup.project.Monsters.PlayerClass;
import org.adjgroup.project.Panes.*;
import org.adjgroup.project.Scenes.*;
import org.adjgroup.project.audio.AudioManager;

/**
 * A constant file that creates instances of all the panes and screens that need to be
 * created when the game launches.
 */
public class Const
{
    public static final int SCREEN_WIDTH = 320;
    public static final int SCREEN_HEIGHT = 240;
    public static final PlayerClass player = new PlayerClass();
    public static final AudioManager audioManager = new AudioManager();
    public static final MainMenuPane mainMenuPane = new MainMenuPane();
    public static final MainMenuScene mainMenu = new MainMenuScene();
    public static final MainGamePane mainGamePane = new MainGamePane();
    public static final MainGameScene mainGame = new MainGameScene();
    public static final SettingsPane settingsPane = new SettingsPane();
    public static final SettingsScene settings = new SettingsScene();
    public static final CreditsScene credits = new CreditsScene();
    public static final ShopItemsScene shopMenu = new ShopItemsScene();
}
