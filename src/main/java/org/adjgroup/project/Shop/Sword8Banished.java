package org.adjgroup.project.Shop;

import javafx.scene.image.ImageView;

public class Sword8Banished extends SwordRegular {

    public Sword8Banished(ShopIcons shopIcons, SwordRegular nextSword) {
        setID(8);
        setName("Banished Sword");
        setPrice(1687.0); // Example price, adjust as needed
        setTier(8);
        setDamage(4);
        setIcon(shopIcons.sword8);
        setBuyable(false); // Locked initially
        setNextSword(nextSword);
    }

    @Override
    protected void unlockNextSword(ShopIcons shopIcons) {
        super.unlockNextSword(shopIcons);
    }
}