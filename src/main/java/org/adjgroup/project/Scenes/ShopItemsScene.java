package org.adjgroup.project.Scenes;

import javafx.scene.Scene;
import org.adjgroup.project.Const;
import org.adjgroup.project.Panes.ShopItemsPane;
import org.adjgroup.project.Shop.*;
import org.adjgroup.project.Monsters.PlayerClass;

public class ShopItemsScene extends Scene {
    public ShopItemsScene() {
        super(createShopItemsPane(), Const.SCREEN_WIDTH * 3, Const.SCREEN_HEIGHT * 3);
    }

    private static ShopItemsPane createShopItemsPane() {
        // Create instances of ShopIcons and PlayerClass
        ShopIcons shopIcons = new ShopIcons();


        // Instantiate the  SwordRegular subclasses, link  them to the  NextSword
        Sword9Cursed sword9Cursed = new Sword9Cursed(shopIcons, null); // Last sword, nextSword is null
        Sword8Banished sword8Banished = new Sword8Banished(shopIcons, sword9Cursed);
        Sword7Eyes sword7Eyes = new Sword7Eyes(shopIcons, sword8Banished);
        Sword6Wing sword6Wing = new Sword6Wing(shopIcons, sword7Eyes);
        Sword5Fire sword5Fire = new Sword5Fire(shopIcons, sword6Wing);
        Sword4Gold sword4Gold = new Sword4Gold(shopIcons, sword5Fire);
        Sword3Floral sword3Floral = new Sword3Floral(shopIcons, sword4Gold);
        Sword2Ocean sword2Ocean = new Sword2Ocean(shopIcons, sword3Floral);
        Sword1Ice sword1Ice = new Sword1Ice(shopIcons, sword2Ocean); // First sword in the chain

        // Make the first sword buyable
        sword1Ice.setBuyable(true);

        // Create and return ShopItemsPane with all dependencies
        return new ShopItemsPane(
                shopIcons, Const.player,
                sword1Ice, sword2Ocean, sword3Floral,
                sword4Gold, sword5Fire, sword6Wing,
                sword7Eyes, sword8Banished, sword9Cursed
        );
    }
}