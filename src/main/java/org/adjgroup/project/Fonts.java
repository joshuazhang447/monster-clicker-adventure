package org.adjgroup.project;

import javafx.scene.text.Font;

public class Fonts {

    // Removed the static field pixelFont

    public static Font getCustomFont(String fontName, double fontSize) {
        try {
            return Font.loadFont(Fonts.class.getResourceAsStream("/org/adjgroup/project/Font/"+ fontName + ".ttf"), fontSize);
        } catch (Exception e) {
            System.err.println("Error loading font: " + fontName);
            e.printStackTrace();
            return Font.getDefault(); // Return default font on error
        }
    }

    /**
     * A method that gets and returns the custom pixel font used in the game.
     *
     * @param fontSize The size of the font the user wants the text to be
     * @return returns the default font of JavaFX is there is an error
     */
    public static Font getPixelFont(double fontSize) {
        try {
            return Font.loadFont(Fonts.class.getResourceAsStream("/org/adjgroup/project/Font/"+ "pixelFont" + ".ttf"), fontSize);
        } catch (Exception e) {
            System.err.println("Error loading font: " + "Pixel Font");
            e.printStackTrace();
            return Font.getDefault(); // Return default font on error
        }
    }
}

