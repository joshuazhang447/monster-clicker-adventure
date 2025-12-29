package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword9Cursed extends SwordRegular {

    public Sword9Cursed(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(9);
        setName("Cursed Sword");
        setPrice(2999.0); // Example price, adjust as needed
        setTier(9);
        setDamage(9);
        setIcon(shopIcons.sword9);
        setBuyable(false); // Locked initially
        setNextSword(nextSword);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}