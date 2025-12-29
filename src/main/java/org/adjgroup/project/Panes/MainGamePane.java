package org.adjgroup.project.Panes;

import javafx.animation.KeyFrame;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.util.Duration;
import org.adjgroup.project.Const;
import org.adjgroup.project.Fonts;
import org.adjgroup.project.GameController;
import org.adjgroup.project.Levels.Levels;
import org.adjgroup.project.Monsters.MonsterRegular;
import java.util.ArrayList;
import java.util.Random;

/**
 * MainGamePane is the main game UI in the application.
 * It manages character animations, monster encounters, and game interactions.
 */
public class MainGamePane extends BorderPane
{
    // UI components
    private ImageView mainCharacter; // Main character image
    public Text goldAmount = new Text(); // Display for gold amount
    Text monsterHealth = new Text(); // Display for monster health
    ProgressBar healthBar = new ProgressBar(1.0); // Health bar UI
    Button monsterButton = new Button(); // Attack button
    public ImageView background = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/Level1Background.png")));
    // Const.player and game state
    Levels level = new Levels(); // Level manager instance
    public int currentLevel = 1; // Tracks current game level
    public int monsterNum = 0; // Index of the current monster
    ArrayList<MonsterRegular> lvlMonsters = level.levelPopulator(currentLevel); // List of monsters in the level

    // Array of attack animations for character
    private String[] attackAnimations = {
            "/org/adjgroup/project/MainGameUI/MainCharacter/AttackLeft1.gif",
            "/org/adjgroup/project/MainGameUI/MainCharacter/AttackLeft2.gif",
            "/org/adjgroup/project/MainGameUI/MainCharacter/AttackLeft3.gif",
            "/org/adjgroup/project/MainGameUI/MainCharacter/AttackLeft4.gif"
    };

    /**
     * The main game UI and sets up the interface components.
     */
    public MainGamePane()
    {
        //Pixel font
        Font pixelFont = Font.loadFont(getClass().getResourceAsStream("/org/adjgroup/project/Font/pixelFont.ttf"), 24); // Small font for labels
        // Background Image

        // Top UI bar
        ImageView topBar = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/TopBar.png")));
        topBar.setFitWidth(320 * 3);
        topBar.setLayoutX(0);

        // Gold Coin Image
        ImageView goldCoin = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/GoldCoin.png")));
        goldCoin.setX(750);
        goldCoin.setY(40);
        goldCoin.setFitWidth(50);
        goldCoin.setFitHeight(50);

        // Gold and health text display
        goldAmount.setX(810);
        goldAmount.setY(75);
        goldAmount.setFill(Color.GOLD);
        monsterHealth.setFill(Color.RED);

        // Main character idle animation
        mainCharacter = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/MainCharacter/IdleLeft.gif")));
        mainCharacter.setLayoutX(570);
        mainCharacter.setLayoutY(420);

        // shop backdrop
        ImageView shopBackDrop = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/ShopCave.png")));
        shopBackDrop.setLayoutX(0);  // Adjust position to match shop button
        shopBackDrop.setLayoutY(350);  // Adjust position to match shop button

        // Shop Button
        Image shopImg = new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/ShopGIF.gif"));
        Button shopBt = createImageButton(shopImg, 380, 170);
        buttonAffects(shopBt);
        shopBt.setLayoutX(200);
        shopBt.setLayoutY(635);

        // Form Audio Manager
        AudioClip shopSound = Const.audioManager.shopSound;

        shopBt.setOnAction(event -> {
            shopSound.play();
            GameController.mainStage.setScene(Const.shopMenu);}
        );

        // Settings Button
        ImageView settingsCogImg = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/SettingsCog.png")));
        Button settingsCogBtn = createImageButton(settingsCogImg.getImage(), 65, 65);
        buttonAffects(settingsCogBtn);

        settingsCogBtn.setOnAction(e -> GameController.mainStage.setScene(Const.settings));
        // Add elements to the UI pane
        this.getChildren().addAll(background, mainCharacter, shopBackDrop, shopBt, topBar);

        // Initialize UI elements for game state
        VBox healthBox = new VBox();
        goldAmount.setText("" + Const.player.getGoldAmount());
        Font smallPixelFont = Fonts.getPixelFont(40);
        goldAmount.setFont(smallPixelFont);
        monsterHealth.setFont(smallPixelFont);
        monsterButton.getStyleClass().clear();
        displayMonster(monsterNum);//Starts the display of the array of monsters for the user to click on

        // Set health bar placement
        healthBox.getChildren().addAll(healthBar,monsterHealth);
        healthBox.setAlignment(Pos.CENTER);
        healthBox.setTranslateX(-50);
        healthBox.setTranslateY(15);

        HBox goldbox = new HBox();
        goldbox.getChildren().addAll(goldCoin,goldAmount);
        goldbox.setAlignment(Pos.CENTER);
        goldbox.setSpacing(10);
        goldbox.setTranslateX(75);
        goldbox.setTranslateY(3);

        HBox infoBox = new HBox();
        infoBox.getChildren().addAll(settingsCogBtn,healthBox,goldbox);
        settingsCogBtn.setTranslateX(-190);
        settingsCogBtn.setTranslateY(5);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setSpacing(125);
        infoBox.setTranslateX(50);
        infoBox.setTranslateY(25);
        this.setTop(infoBox);
        this.setCenter(monsterButton);
    }

    /**
     * Creates a button with an image as its graphic. This is used for all the buttons
     * @param image The image to display on the button.
     * @param width The width of the button.
     * @param height The height of the button.
     * @return A button with the specified image and dimensions.
     */
    private Button createImageButton(Image image, double width, double height)
    {
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(width);
        imageView.setFitHeight(height);

        Button button = new Button();
        button.setGraphic(imageView);
        button.setPrefSize(width, height);
        button.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-width: 0;");
        return button;
    }

    /**
     * Adds hover and click effects to a button, including a glow and scale animation.
     * @param button The button to apply effects to.
     */
    private void buttonAffects(Button button)
    {
        // Create a glow effect for the button
        DropShadow glow = new DropShadow(10, Color.ROSYBROWN);

        // Create a scaling transition when the mouse hovers over the button
        ScaleTransition st = new ScaleTransition(Duration.millis(300), button);
        st.setToX(1.1); // 1.1 = 110% in width
        st.setToY(1.1); // 1.1 = 110% in height
        st.setAutoReverse(true); // Make the scale transition reverse
        st.setCycleCount(2);

        // Play hover sound from AudioManager
        AudioClip hoverSound = Const.audioManager.hoverSound;

        // Event listener for when the mouse enters the button area
        button.setOnMouseEntered(e ->
        {
            st.play();
            button.setEffect(glow);
            button.setScaleX(1.1); // Increase width by 10%
            button.setScaleY(1.1); // Increase height by 10%
            hoverSound.play();  // Play hover sound
        });

        // Event listener for when the mouse exits the button area
        button.setOnMouseExited(e ->
        {
            button.setEffect(null);
            button.setScaleX(1.0); // Reset to normal size
            button.setScaleY(1.0);
        });

        // Event listener for mouse click to create a bounce effect
        button.setOnMouseClicked(e ->
        {
            ScaleTransition bounce = new ScaleTransition(Duration.millis(100), button);
            bounce.setToX(0.9);
            bounce.setToY(0.9);
            bounce.setAutoReverse(true);
            bounce.setCycleCount(2);
            bounce.play();
        });
    }

    /**
     * Updates the health bar based on current and max health.
     */
    public void updateHealth(double currentHealth, double maxHealth) {
        double healthPercentage = currentHealth / maxHealth;
        healthBar.setProgress(healthPercentage); // Ensure it never goes negative
    }

    /**
     * A method that will take in the monster number (Which default is 0 but loading can change that)
     * and gets an array of monsters for the current level the user is on using the levelPopulator method
     * from the level class. The method will check to see if the monster number is bigger than the lvlMonsters
     * array size in case of errors. If not the list will get a variable called monster which is the current monster
     * the user is on and generate a random health and gold boost -1,+0,+1 of the monsters default health and gold boost
     * and will display the monster on the users screen with the health bar matching the health of the current monster.
     * as well as the sets a final variable with the number of the next monster
     *
     * @param monsterNum the current monster number the user is on.
     */
    public void displayMonster(int monsterNum)
    {
        lvlMonsters = level.levelPopulator(currentLevel);
        if (monsterNum >= lvlMonsters.size())
        {
            currentLevel++; //Increases the current level
            lvlMonsters = level.levelPopulator(currentLevel); //Gets the next level monsters
            this.monsterNum = 0; // Reset monsterNum for the new level
            monsterNum = 0; // Reset local monsterNum for display
        }
        if (monsterNum < lvlMonsters.size())
        {
            Random r = new Random();
            final int nextMonster = monsterNum + 1; //Sets the next monster
            MonsterRegular monster = lvlMonsters.get(monsterNum); //Creates a new monster instance with the current monster number
            double randomHealthBoost = (r.nextInt(3)-1) + monster.getHealthBoost();
            monster.setHP(monster.getBaseHP() + randomHealthBoost); //sets the monsters health to the base health plus -1,0 or +1 the healthboost
            double randomGoldBoost = (r.nextInt(3)-1)+monster.getGoldDropBoost();
            monster.setGoldDrop(monster.getBaseGoldDrop()+randomGoldBoost);
            monsterHealth.setText("Health: " + monster.getHP()); //Sets the text to the monsters current health
            healthBar.setProgress(1.0);
            healthBar.setPrefWidth(200); // Set width of health bar
            healthBar.setPrefHeight(25);
            healthBar.setStyle("-fx-accent: red;-fx-control-inner-background: rgba(128,0,0,0.9); -fx-text-box-border: black;");
            monsterButton.setGraphic(monster.getAnimation()); //Sets the button graphic to the animation of the monster
            monsterButton.setDisable(false);// Enable button for the new monster

            // Array form the audio manager
            AudioClip[] attackSound = Const.audioManager.attackSound;
            Random rand = new Random();
            int randomSoundIndex = rand.nextInt(attackSound.length); // Pick a random index

            /**
             * Makes the monster on the screen a clickable button, when the user clicks the monster
             * it will play a random attack sound effect and then run the takeDamage method inside
             * MonsterRegular for the monster to take the users attack damage. The health bar will update
             * with the new health of the monster and decrease as it goes and when the gold amount is updated
             */
            monsterButton.setOnAction(e -> {
                monsterButton.setDisable(true);
                attackSound[randomSoundIndex].play();
                monster.takeDamage(Const.player.getAttackDamage()); // Apply damage
                monsterHealth.setText("Health: " + monster.getHP()); // Update health display
                updateHealth(monster.getHP(), (monster.getBaseHP() + randomHealthBoost));
                goldAmount.setText("" + Const.player.getGoldAmount());

                // Randomly pick an attack animation for the main character
                String randomAttack = attackAnimations[(int) (Math.random() * attackAnimations.length)]; // Math.random to pick a random animation
                mainCharacter.setImage(new Image(getClass().getResourceAsStream(randomAttack)));

                // Attack swipe animation effect
                ImageView atkSwipeRed = new ImageView(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/MainCharacter/AttackSwipe.gif")));
                atkSwipeRed.setFitWidth(250);
                atkSwipeRed.setFitHeight(250);
                atkSwipeRed.setLayoutX(monsterButton.getLayoutX() + 60); // Positioning
                atkSwipeRed.setLayoutY(monsterButton.getLayoutY() + 20);
                this.getChildren().add(atkSwipeRed);

                // Revert back to idle animation after 0.3 seconds
                Timeline revertIdle = new Timeline(new KeyFrame(Duration.seconds(0.3), event -> {
                    mainCharacter.setImage(new Image(getClass().getResourceAsStream("/org/adjgroup/project/MainGameUI/MainCharacter/IdleLeft.gif")));
                    this.getChildren().remove(atkSwipeRed); // Remove attack effect from scene
                }));
                revertIdle.setCycleCount(1); // Make sure the animation runs only once
                revertIdle.play(); // Starts the timeline

                /**
                 * When the monsters health is less than or equal to 0, the players gold amount will
                 * increase by the amount of gold dropped by the user if the nextMonster is greater than
                 * the length of the lvlMonsters size then increase the currentLevel variable and get a new
                 * array list with new monsters and a recurrsion called to the displayMonster method
                 */
                if (monster.getHP() <= 0) {
                    Const.player.setGoldAmount(Const.player.getGoldAmount() + monster.getGoldDrop());
                    goldAmount.setText("" + Const.player.getGoldAmount()); // Update gold display immediately

                    monsterButton.setGraphic(monster.died()); // Death animation
                    Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.3), event -> {
                        if (nextMonster > lvlMonsters.size()) {
                            currentLevel++;
                            lvlMonsters = level.levelPopulator(currentLevel);
                            displayMonster(0);
                            this.monsterNum = 0; // Reset class member monsterNum
                        } else {
                            displayMonster(nextMonster);
                            this.monsterNum = nextMonster; // Update class member monsterNum
                        }
                    }));
                    timeline.play();
                } else {
                    monsterButton.setDisable(false); // Re-enable button if monster is still alive
                }
            });
        }
    }//End displayMonster
}