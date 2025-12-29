package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword7Eyes extends SwordRegular {

    public Sword7Eyes(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(7);
        setName("Eyes Sword");
        setPrice(1224.0); // Example price, adjust as needed
        setTier(7);
        setDamage(6);
        setIcon(shopIcons.sword7);
        setBuyable(false); // Locked initially
        setNextSword(nextSword);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}