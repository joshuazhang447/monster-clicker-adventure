package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword6Wing extends SwordRegular {

    public Sword6Wing(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(6);
        setName("Wing Sword");
        setPrice(819.0); // Example price, adjust as needed
        setTier(6);
        setDamage(5);
        setIcon(shopIcons.sword6);
        setBuyable(false); // Locked initially
        setNextSword(nextSword);
        setSpecial(true);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}