package org.adjgroup.project.Panes;

import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Popup;
import javafx.util.Duration;
import org.adjgroup.project.Const;
import org.adjgroup.project.GameController;
import org.adjgroup.project.Monsters.PlayerClass;
import org.adjgroup.project.Shop.*;

/**
 * This is the entire shop screen pane
 */
public class ShopItemsPane extends Pane
{
    private ShopIcons shopIcons;
    private Sword1Ice sword1Ice;
    private Sword2Ocean sword2Ocean;
    private Sword3Floral sword3Floral;
    private Sword4Gold sword4Gold;
    private Sword5Fire sword5Fire;
    private Sword6Wing sword6Wing;
    private Sword7Eyes sword7Eyes;
    private Sword8Banished sword8Banished;
    private Sword9Cursed sword9Cursed;

    Font pixelFont = Font.loadFont(getClass().getResourceAsStream("/org/adjgroup/project/Font/pixelFont.ttf"), 50);
    Label messageLabel = new Label(""); // Label to display messages in the window

    /**
     * Takes all sword
     * @param shopIcons
     * @param player
     * @param sword1Ice
     * @param sword2Ocean
     * @param sword3Floral
     * @param sword4Gold
     * @param sword5Fire
     * @param sword6Wing
     * @param sword7Eyes
     * @param sword8Banished
     * @param sword9Cursed
     */
    public ShopItemsPane(ShopIcons shopIcons, PlayerClass player,
                         Sword1Ice sword1Ice, Sword2Ocean sword2Ocean, Sword3Floral sword3Floral,
                         Sword4Gold sword4Gold, Sword5Fire sword5Fire, Sword6Wing sword6Wing,
                         Sword7Eyes sword7Eyes, Sword8Banished sword8Banished, Sword9Cursed sword9Cursed)
    {
        this.shopIcons = shopIcons;
        this.sword1Ice = sword1Ice;
        this.sword2Ocean = sword2Ocean;
        this.sword3Floral = sword3Floral;
        this.sword4Gold = sword4Gold;
        this.sword5Fire = sword5Fire;
        this.sword6Wing = sword6Wing;
        this.sword7Eyes = sword7Eyes;
        this.sword8Banished = sword8Banished;
        this.sword9Cursed = sword9Cursed;

        this.setPrefSize(320 * 3, 240 * 3);
        createContent();
    }

    /**
     * This takes the ID of the sword player have and update the icons  of the sword
     * @param swordNum
     */
    public void updateSwordsState(int swordNum)
    {
        SwordRegular[] swords = {sword1Ice, sword2Ocean, sword3Floral, sword4Gold, sword5Fire,
                sword6Wing, sword7Eyes, sword8Banished, sword9Cursed};
        for (int i = 0; i < swords.length; i++) {
            int swordId = i + 1; // Sword IDs: 1 to 9
            if (swordId <= swordNum)
            {
                swords[i].setBought(true);
                swords[i].setBuyable(false); // Already bought
            }
            else if (swordId == swordNum + 1)
            {
                swords[i].setBought(false);
                swords[i].setBuyable(true); // Next sword available to buy
            }
            else
            {
                swords[i].setBought(false);
                swords[i].setBuyable(false); // Locked
            }
        }
    }

    /**
     * This method creates the pane
     */
    private void createContent() {
        // Background setup
        ImageView background = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/LevelBackgrounds/Level9.png")));
        background.setFitWidth(320 * 3);
        background.setFitHeight(240 * 3);

        // Shop panel setup
        ImageView shopImg = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/Shop/ShopBox.png")));
        shopImg.setFitWidth(500);
        shopImg.setFitHeight(600);
        shopImg.setLayoutX(230);
        shopImg.setLayoutY(40);

        // Back label
        Label backLabel = new Label("Back");
        backLabel.setFont(pixelFont);
        backLabel.setTextFill(Color.WHITE);
        backLabel.setLayoutX(445);
        backLabel.setLayoutY(559);

        backLabel.setOnMouseClicked(event -> GameController.mainStage.setScene(Const.mainGame));

        // Create tier labels
        Label tier1Label = createTierLabel("Tier 1");
        Label tier2Label = createTierLabel("Tier 2");
        Label tier3Label = createTierLabel("Tier 3");

        // Create HBoxes for sword items
        HBox tier1SwordsContainer = createTierHBox();
        tier1SwordsContainer.getChildren().addAll(
                createSwordButton(sword1Ice),
                createSwordButton(sword2Ocean),
                createSwordButton(sword3Floral)
        );

        HBox tier2SwordsContainer = createTierHBox();
        tier2SwordsContainer.getChildren().addAll(
                createSwordButton(sword4Gold),
                createSwordButton(sword5Fire),
                createSwordButton(sword6Wing)
        );

        HBox tier3SwordsContainer = createTierHBox();
        tier3SwordsContainer.getChildren().addAll(
                createSwordButton(sword7Eyes),
                createSwordButton(sword8Banished),
                createSwordButton(sword9Cursed)
        );

        // Setup tiersAndSwords VBox
        VBox tiersAndSwords = new VBox(10);
        tiersAndSwords.getChildren().addAll(
                tier1Label, tier1SwordsContainer,
                tier2Label, tier2SwordsContainer,
                tier3Label, tier3SwordsContainer
        );
        tiersAndSwords.setAlignment(Pos.CENTER);

        // Setup messageLabel
        messageLabel.setFont(pixelFont);
        messageLabel.setTextFill(Color.WHITE);

        // Create ContentVbox
        VBox contentVBox = new VBox(20);
        contentVBox.setAlignment(Pos.CENTER);
        contentVBox.setPrefWidth(500);
        contentVBox.getChildren().addAll(tiersAndSwords, messageLabel);

        // Position ContentVbox
        contentVBox.setLayoutX(230);
        contentVBox.setLayoutY(140);

        // Add all everything  to the pane
        this.getChildren().addAll(background, shopImg, contentVBox, backLabel);
    }

    private Label createTierLabel(String text) {
        Label label = new Label(text);
        label.setFont(pixelFont);
        label.setTextFill(Color.WHITE);
        return label;
    }

    private HBox createTierHBox() {
        HBox hbox = new HBox(20);
        hbox.setAlignment(Pos.CENTER); // Center items inside HBox
        return hbox;
    }

    private Button createSwordButton(SwordRegular sword) {
        String popupText = sword.getName() + " - " + sword.getPrice() + " Gold";
        Button button = new Button();
        button.setGraphic(sword.getIcon()); // Use sword's icon directly
        button.setPrefSize(40, 40);
        button.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-width: 0;");

        // Bind disable property to !buyable || bought
        button.disableProperty().bind(sword.buyableProperty().not().or(sword.boughtProperty()));

        Popup popup = new Popup();
        Label label = new Label(popupText);
        label.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 5; -fx-border-color: white; -fx-border-radius: 5;");
        StackPane pane = new StackPane(label);
        popup.getContent().add(pane);

        DropShadow glow = new DropShadow(10, Color.ROSYBROWN);
        ScaleTransition hoverEffect = new ScaleTransition(Duration.millis(300), button);
        hoverEffect.setToX(1.1);
        hoverEffect.setToY(1.1);
        hoverEffect.setAutoReverse(true);
        hoverEffect.setCycleCount(2);

        button.setOnMouseEntered(e -> {
            if (!button.isDisabled())
            {
                hoverEffect.play();
                button.setEffect(glow);
            }
            popup.show(button, e.getScreenX() + 10, e.getScreenY() + 10);
        });

        button.setOnMouseExited(e -> {
            button.setEffect(null);
            popup.hide();
        });

        button.setOnMouseClicked(e -> {
            if (!sword.isBought()) {
                sword.buy(shopIcons); // Buy logic in SwordRegular
                if (sword.isBought()) {
                    displayMessage("Success!");
                } else {
                    displayMessage("Not enough gold!");
                }
            } else {
                displayMessage(sword.getName() + " Already Bought");
            }
        });

        return button;
    }

    private void displayMessage(String message) {
        messageLabel.setText(message);
    }
}