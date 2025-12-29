package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword3Floral extends SwordRegular {

    public Sword3Floral(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(3);
        setName("Floral Sword");
        setPrice(137.0); // Example price, adjust as needed
        setTier(3);
        setDamage(2);
        setIcon(shopIcons.sword3);
        setBuyable(false); // Locked initially
        setNextSword(nextSword);
        setSpecial(true);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}