package org.adjgroup.project.Monsters;

/**
 * Note
 * I don't really know what to call this class or how to 100% implement it properly
 * I wanted to make an affective way to track the monsters killed and when to spawn the boss
 *
 */
public class PlayerClass{
    private int monsterKillCount = 0; //Each monster killed will update the monsterKillCount
    private int currentLevel = 1; //Tracks level
    private double goldAmount = 0;
    private int attackDamage = 1;
    private int swordNum = 0;

    public int getSwordNum()
    {
        return swordNum;
    }

    public void setSwordNum(int swordNum)
    {
        this.swordNum = swordNum;
    }

    public int getMonsterKillCount()
    {
        return monsterKillCount;
    }

    public void setMonsterKillCount(int monsterKillCount)
    {
        this.monsterKillCount = monsterKillCount;
    }

    public double getGoldAmount()
    {
        return goldAmount;
    }

    public void setGoldAmount(double goldAmount)
    {
        this.goldAmount = goldAmount;
    }

    public int getCurrentLevel()
    {
        return currentLevel;
    }

    public void setCurrentLevel(int currentLevel)
    {
        this.currentLevel = currentLevel;
    }

    public int getAttackDamage()
    {
        return attackDamage;
    }

    public void setAttackDamage(int attackDamage)
    {
        this.attackDamage = attackDamage;
    }
}
