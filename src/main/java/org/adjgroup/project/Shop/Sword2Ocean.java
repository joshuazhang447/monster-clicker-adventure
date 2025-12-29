package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword2Ocean extends SwordRegular {

    public Sword2Ocean(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(2);
        setName("Ocean Sword");
        setPrice(93.0);
        setTier(2);
        setDamage(3);
        setIcon(shopIcons.sword2);
        setBuyable(false); // Locked initially
        setNextSword(nextSword);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}