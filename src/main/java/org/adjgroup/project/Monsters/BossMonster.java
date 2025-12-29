package org.adjgroup.project.Monsters;

/**
 * I also wanted to try and add a boss monster
 */


/**
 * set higher baseHP, more gold and killed false, playerClass to see when the boss is killed
 * can change the amount of hp and gold, idk how much it should be
 */
public class BossMonster extends MonsterRegular {
    public BossMonster(PlayerClass playerClass) {
        super(100, 100, false, playerClass);
    }


    /**
     * overrides takeDamage to track if the boss is dead or not
     *
     */
//    @Override
//    public void takeDamage(double damage) {
//
//        super.takeDamage(damage); // calls takeDamage to reduces HP
//
//        if (isKilled()) {
//            System.out.println("Boss defeated!");
//            getPlayerClass().bossDefeated(); // Lets PlayerClass know the boss is dead
//        }
//    }

    public PlayerClass getPlayerClass() {
        return super.getPlayerClass();
    }


}