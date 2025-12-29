package org.adjgroup.project.Shop;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.binding.Bindings;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.ImageView;
import org.adjgroup.project.Const;


public abstract class SwordRegular {

    private int ID;
    private String name;
    private double price;
    private double tier;
    private boolean special;
    private double damage;
    private ImageView icon;
    private ColorAdjust grayscaleEffect; // Effect to apply when locked
    private ColorAdjust noEffect;        // Represents no effect (fully colored)
    private SwordRegular nextSword;

    // Use BooleanProperty for dynamic updates and bindings
    private BooleanProperty buyableProperty = new SimpleBooleanProperty(false);
    private BooleanProperty boughtProperty = new SimpleBooleanProperty(false);

    /**
     * Constructor for SwordRegular. Initializes the visual effects.
     */
    public SwordRegular() {
        // Initialize effects
        this.grayscaleEffect = new ColorAdjust();
        this.grayscaleEffect.setSaturation(-1.0); // Make it gray (locked)

        this.noEffect = new ColorAdjust();        // Default adjustments (no visual change)
        this.noEffect.setSaturation(0.0);         // Ensure it's fully colored
        this.noEffect.setBrightness(0.0);
        this.noEffect.setContrast(0.0);
        this.noEffect.setHue(0.0);
    }

    // --- Property Getters (for binding) ---

    public BooleanProperty buyableProperty() {
        return buyableProperty;
    }

    public BooleanProperty boughtProperty() {
        return boughtProperty;
    }

    // --- Standard Getters and Setters ---

    public boolean isBuyable() {
        return buyableProperty.get();
    }

    public void setBuyable(boolean buyable) {
        buyableProperty.set(buyable);
    }

    public boolean isBought() {
        return boughtProperty.get();
    }

    public void setBought(boolean bought) {
        boughtProperty.set(bought);
    }

    public int getID() { return ID; }
    public void setID(int ID) { this.ID = ID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getTier() { return tier; }
    public void setTier(double tier) { this.tier = tier; }

    public boolean isSpecial() { return special; }
    public void setSpecial(boolean special) { this.special = special; }

    public double getDamage() { return damage; }
    public void setDamage(double damage) { this.damage = damage; }

    public ImageView getIcon() { return icon; }

    /**
     * Sets the icon for the sword and binds its visual effect (grayscale or none)
     * based on whether the sword is bought or currently buyable.
     * Grayscale is applied ONLY if the sword is neither bought nor buyable (locked).
     *
     * @param icon The ImageView to use as the icon.
     */
    public void setIcon(ImageView icon) {
        this.icon = icon;
        if (icon != null) {
            // ***** CORRECTED BINDING LOGIC *****
            // Apply grayscaleEffect ONLY if the item is NOT bought AND NOT buyable (i.e., locked).
            // Otherwise (if bought OR buyable), apply noEffect (fully colored).
            icon.effectProperty().bind(
                    Bindings.when(boughtProperty.not().and(buyableProperty.not())) // Condition for being locked
                            .then(grayscaleEffect) // Apply grayscale if locked
                            .otherwise(noEffect)    // Apply no effect if bought OR buyable
            );
            // ***** END OF CORRECTION *****
        }
    }

    public SwordRegular getNextSword() { return nextSword; }
    public void setNextSword(SwordRegular nextSword) { this.nextSword = nextSword; }


    /**
     * Handles the logic for buying the sword. Checks if the sword is already bought,
     * if it's currently buyable, and if the Const.player has enough gold.
     * Updates Const.player stats and sword states upon successful purchase.
     *
     * @param player The Const.playerClass instance making the purchase.
     * @param shopIcons Reference to ShopIcons (might not be needed here if icons are set elsewhere,
     *                  but kept based on original signature).
     */
    public void buy(ShopIcons shopIcons) {
        if (isBought()) {
            System.out.println(this.name + " has already been purchased.");
            return; // Already bought, do nothing more
        }

        if (!isBuyable()) {
            System.out.println(this.name + " is currently locked and cannot be bought.");
            return; // Not buyable, do nothing more
        }

        // At this point, the sword is buyable and not yet bought
        if (Const.player.getGoldAmount() >= this.price) {
            // Sufficient gold - process purchase

            Const.player.setGoldAmount(Const.player.getGoldAmount() - this.price);
            Const.mainGamePane.goldAmount.setText("" + Const.player.getGoldAmount());
            Const.player.setAttackDamage(Const.player.getAttackDamage() + (int) this.damage);
            Const.player.setSwordNum(this.ID); // Update Const.player's current sword level/ID

            System.out.println("Bought sword: " + this.name);
            System.out.println("Remaining Gold: " + Const.player.getGoldAmount());
            System.out.println("Updated Attack Damage: " + Const.player.getAttackDamage());

            // Update the state of this sword AFTER the purchase logic
            setBought(true);   // Mark as bought
            setBuyable(false); // It's no longer buyable once purchased

            // Unlock the next sword in the chain
            unlockNextSword(shopIcons);

        } else {
            // Insufficient gold
            System.out.println("Not enough gold to buy " + this.name +
                    ". Needs: " + this.price + ", Has: " + Const.player.getGoldAmount());
        }
    }

    /**
     * Unlocks the next sword in the sequence, making it buyable,
     * provided it exists and hasn't already been bought.
     *
     * @param shopIcons Reference to ShopIcons (potentially for future use).
     */
    protected void unlockNextSword(ShopIcons shopIcons) {
        if (nextSword != null) {
            // Only make the next sword buyable if it hasn't already been bought
            // (Safety check, might be redundant depending on overall game flow)
            if (!nextSword.isBought()) {
                nextSword.setBuyable(true);
                System.out.println("Unlocked: " + nextSword.getName());
            }
        } else {
            System.out.println("Reached the end of the sword chain.");
        }
    }
}