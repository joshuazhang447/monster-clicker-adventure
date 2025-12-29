package org.adjgroup.project;

import javax.swing.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class Saving
{
    /**
     * <p>
     * saveGame method prompts the for a file name from the user and saves the data
     * from the game into a brand-new or old file named what the user inputs.
     * If the user enters a file name that exists it will prompt the user if they
     * want to override the current file.
     *</p>
     * @String fileName a String variable that gets a string input from the user for the save file
     * @int choice gets the choice from the user whether they want to override the file or not
     */
    public static void saveGame() {
        String fileName = JOptionPane.showInputDialog("Enter File Name:");
        if(!(fileName == null))
        {
            File file = new File("Saves/" + fileName);
            if (file.exists() && !file.isDirectory())
            {
                int choice = JOptionPane.showConfirmDialog(null, fileName + " Already exists. Do you want to override?",
                        "Confirmation", JOptionPane.YES_NO_CANCEL_OPTION);
                if (choice == JOptionPane.YES_OPTION)
                {
                    saveText(file);
                }
            } else
            {
                saveText(file);
            }
        }
    }

    /**
     * <p>
     * A method that takes the file with the file name that the user inputted
     * and writes the data of the player's game into the file, overwriting any
     * data in the file.
     *</p>
     * @param file a file given to the parameter for the writer to write into
     */
    public static void saveText(File file) {
        try {
            BufferedWriter out = new BufferedWriter(new FileWriter(file));
            out.write(Const.player.getGoldAmount() + "\n");
            out.write(Const.player.getSwordNum() + "\n");
            out.write(Const.player.getAttackDamage() + "\n"); // Save attack damage
            out.write(Const.mainGamePane.currentLevel + "\n");
            out.write(Const.mainGamePane.monsterNum + "\n");
            out.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}