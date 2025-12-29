package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword1Ice extends SwordRegular {

    public Sword1Ice(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(1);
        setName("Ice Sword");
        setPrice(28.0);
        setTier(1);
        setDamage(2);
        setIcon(shopIcons.sword1);
        setBuyable(true); // Available from the start
        setNextSword(nextSword);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}