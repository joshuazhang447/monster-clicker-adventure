package org.adjgroup.project.Levels;

import org.adjgroup.project.Monsters.Boss.*;
import org.adjgroup.project.Monsters.MonsterRegular;
import java.util.ArrayList;
import java.util.Random;

public abstract class LevelRegular
{

    /**
     * A method that takes in an array list of monsters, a number and the current level that
     * will generate a random array list of monsters from the monster type array that holds
     * the number amount of monsters and finally adds a boss base of the users level.
     *
     * @param monsterTypeArray an array that has the types of monsters the level can have
     * @param number The number of monsters in the level
     * @param currentLevel the current level the user is on
     * @return returns the populatedMonsters array which has the current levels monsters and boss.
     */
    public static ArrayList<MonsterRegular> levelPopulator(ArrayList<MonsterRegular> monsterTypeArray, int number, int currentLevel)
    {
        Random r = new Random();
        ArrayList<MonsterRegular> populatedMonsters = new ArrayList<>();

        for(int i=0;i<number;i++)
        {
            populatedMonsters.add(monsterTypeArray.get(r.nextInt(monsterTypeArray.size())));
        }
        if(currentLevel == 1)
        {
            populatedMonsters.add(new Regina());
        }
        else if(currentLevel == 2)
        {
            populatedMonsters.add(new Lilith());
        }
        else if(currentLevel == 3)
        {
            populatedMonsters.add(new Astra());
        }
        else if(currentLevel == 4)
        {
            populatedMonsters.add(new Ravenna());
        }
        else if(currentLevel == 5)
        {
            populatedMonsters.add(new Leona());
        }
        else if(currentLevel == 6)
        {
            populatedMonsters.add(new Electra());
        }
        else if(currentLevel == 7)
        {
            populatedMonsters.add(new Celestia());
        }
        else if(currentLevel == 8)
        {
            populatedMonsters.add(new Lyra());
        }
        else if(currentLevel == 9)
        {
            populatedMonsters.add(new Luna());
        }
        else if(currentLevel == 10)
        {
            populatedMonsters.add(new Oriana());
        }
        return populatedMonsters;
    }
}
