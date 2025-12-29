package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword4Gold extends SwordRegular {

    public Sword4Gold(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(4);
        setName("Gold Sword");
        setPrice(196.0); // Example price, adjust as needed
        setTier(4);
        setDamage(3);
        setIcon(shopIcons.sword4);
        setBuyable(false); // Locked initially
        setNextSword(nextSword);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}