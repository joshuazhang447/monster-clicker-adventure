package org.adjgroup.project.Levels;


import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import org.adjgroup.project.Const;
import org.adjgroup.project.GameController;
import org.adjgroup.project.Loading;
import org.adjgroup.project.Monsters.*;
import org.adjgroup.project.Scenes.EndingScene;

import java.util.ArrayList;
import java.util.Random;

public class Levels
{
    public static String[] backgroundImages = {
            "/org/adjgroup/project/LevelBackgrounds/Level2.png",
            "/org/adjgroup/project/LevelBackgrounds/Level3.png",
            "/org/adjgroup/project/LevelBackgrounds/Level4.png",
            "/org/adjgroup/project/LevelBackgrounds/Level5.png",
            "/org/adjgroup/project/LevelBackgrounds/Level6.png",
            "/org/adjgroup/project/LevelBackgrounds/Level7.png",
            "/org/adjgroup/project/LevelBackgrounds/Level8.png",
            "/org/adjgroup/project/LevelBackgrounds/Level9.png",
            "/org/adjgroup/project/LevelBackgrounds/Level10.png"
    };
    private int currentLevel = 1;

    public Levels()
    {

    }

    public Levels(int currentLevel)
    {
        this.currentLevel = currentLevel;
    }

    //Getters and Setters
    //=========================
    public int getCurrentLevel()
    {
        return currentLevel;
    }

    public void setCurrentLevel(int currentLevel)
    {
        this.currentLevel = currentLevel;
    }

    /**
     * A function that takes in the users current level in the game and returns
     * a method call to the levelPopulator function in LevelsRegular that
     * takes in the monsterTypeArray, numberOfMonsters and the current level
     *
     * @param currentLevel gets the current level the user is on.
     * @return returns an array list of monsters for the level the user is on
     */
    public ArrayList<MonsterRegular> levelPopulator(int currentLevel)
    {
        Random r = new Random();

        int numberOfMonsters;
        if (currentLevel == 1)
        {
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 6;
            monsterTypeArray.add(new LadyGlacia());
            monsterTypeArray.add(new Rosearia());
            monsterTypeArray.add(new Viper());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 2)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[0])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 6;
            monsterTypeArray.add(new IroncladVarnis());
            monsterTypeArray.add(new Kaelgor());
            monsterTypeArray.add(new Bulwark());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 3)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[1])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 7;
            monsterTypeArray.add(new Aquarina());
            monsterTypeArray.add(new WailingBride());
            monsterTypeArray.add(new Effulgent());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 4)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[2])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 7;
            monsterTypeArray.add(new Mortis());
            monsterTypeArray.add(new Nyxos());
            monsterTypeArray.add(new Nox());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 5)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[3])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 8;
            monsterTypeArray.add(new ShadowLegionnaire());
            monsterTypeArray.add(new TheForgottenKing());
            monsterTypeArray.add(new Thanatos());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 6)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[4])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 9;
            monsterTypeArray.add(new Michaelia());
            monsterTypeArray.add(new Skye());
            monsterTypeArray.add(new Sage());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 7)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[5])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 9;
            monsterTypeArray.add(new Skywrath());
            monsterTypeArray.add(new Aetheri());
            monsterTypeArray.add(new Juggernaut());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 8)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[6])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 10;
            monsterTypeArray.add(new Banshee());
            monsterTypeArray.add(new Moonshade());
            monsterTypeArray.add(new DreadknightMorvain());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 9)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[7])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 12;
            monsterTypeArray.add(new CryosTyrant());
            monsterTypeArray.add(new Beacon());
            monsterTypeArray.add(new Deathflare());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        } else if (currentLevel == 10)
        {
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream(backgroundImages[8])));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 13;
            monsterTypeArray.add(new Phantomage());
            monsterTypeArray.add(new Pyreheart());
            monsterTypeArray.add(new Frostheart());
            monsterTypeArray.add(new Oathbreaker());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        }
        else if (currentLevel == 11)
        {
            Const.audioManager.musicPlayer.stop();
            Const.audioManager.endingBGM();
            GameController.mainStage.setScene(new EndingScene());
            Loading.resetGame();
            Const.mainGamePane.background.setImage(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/Level1Background.png")));
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            numberOfMonsters = 6;
            monsterTypeArray.add(new LadyGlacia());
            monsterTypeArray.add(new Rosearia());
            monsterTypeArray.add(new Viper());
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        }
        else
        {
            ArrayList<MonsterRegular> monsterTypeArray = new ArrayList<>();
            //Temp Placeholder
            numberOfMonsters = 5;
            return LevelRegular.levelPopulator(monsterTypeArray, numberOfMonsters, currentLevel); //Returns default
        }
    }
}
