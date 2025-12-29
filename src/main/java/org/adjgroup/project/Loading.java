package org.adjgroup.project;

import javafx.stage.FileChooser;
import org.adjgroup.project.Panes.ShopItemsPane;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class Loading
{
    /**
     * <p>
     * A method that prompts the user with a new file explorer window to select a file, when the user
     * selects a file from the saves directory the game will read the contents from the file and load the game
     * to the current state the game was in when the user loads the game with their gold, purchased sword, attack Damage,
     * current Level and monster number.
     * </p>
     *
     * @FileChooser fileChooser a new file explorer window that opens to the Saves directory in the project files.
     * @File selectedFile the file the user chooses in the fileChooser window
     */
    public static void loadGame()
    {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File("Saves/"));
        File selectedFile = fileChooser.showOpenDialog(GameController.mainStage);
        try
        {
            BufferedReader in = new BufferedReader(new FileReader(selectedFile));
            Const.player.setGoldAmount(Double.parseDouble(in.readLine()));
            Const.player.setSwordNum(Integer.parseInt(in.readLine()));
            Const.player.setAttackDamage(Integer.parseInt(in.readLine())); // Load attack damage
            Const.mainGamePane.currentLevel = Integer.parseInt(in.readLine());
            Const.mainGamePane.monsterNum = Integer.parseInt(in.readLine());
            Const.mainGamePane.displayMonster(Const.mainGamePane.monsterNum);
            Const.mainGamePane.goldAmount.setText("" + Const.player.getGoldAmount());
            // Update swords' states
            ((ShopItemsPane) Const.shopMenu.getRoot()).updateSwordsState(Const.player.getSwordNum());
            in.close();
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }//End Try-Catch
    }//End loadGame

    /**
     * <p>
     * A method that will reset the game when the user hits the end of the game. It resets
     * all the variables to their default values to when the game is launched
     * </p>
     */
    public static void resetGame()
    {
        Const.player.setGoldAmount(0);
        Const.player.setSwordNum(0);
        Const.player.setAttackDamage(1); // Load attack damage
        Const.mainGamePane.currentLevel = 1;
        Const.mainGamePane.monsterNum = 0;
        Const.mainGamePane.displayMonster(Const.mainGamePane.monsterNum);
        Const.mainGamePane.goldAmount.setText("" + Const.player.getGoldAmount());
        // Update swords' states
        ((ShopItemsPane) Const.shopMenu.getRoot()).updateSwordsState(Const.player.getSwordNum());

    }//End resetGame
}//End Class