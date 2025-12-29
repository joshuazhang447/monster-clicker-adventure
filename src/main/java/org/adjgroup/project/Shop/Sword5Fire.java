package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword5Fire extends SwordRegular {

    public Sword5Fire(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(5);
        setName("Fire Sword");
        setPrice(420.0); // Example price, adjust as needed
        setTier(5);
        setDamage(5);
        setIcon(shopIcons.sword5);
        setBuyable(false); // Locked initially
        setNextSword(nextSword);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}