package org.adjgroup.project.audio;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * AudioManager manages the various audio clips in the game,
 * including background music (BGM) and sound effects (SFX). It handles volume control
 * for both the music and SFX, allowing adjustments in the settings screen.
 */
public class AudioManager
{

    private double masterVolume = 1.0; // Default master volume (1.0 means full volume)
    private double musicVolume = 0.5; // Default music volume (50%)
    private double sfxVolume = 0.5; // Default sound effects volume (50%)

    // MediaPlayer and AudioClip instances for music and sound effects
    public MediaPlayer musicPlayer;
    public AudioClip hoverSound;
    public AudioClip shopSound;
    public AudioClip[] attackSound;
    public Media mainBGM = new Media(getClass().getResource("/org/adjgroup/project/audio/MainMenuBGM.mp3").toExternalForm());
    public Media ctcBGM = new Media(getClass().getResource("/org/adjgroup/project/audio/clickToAudio.mp3").toExternalForm());
    public Media endingBGM = new Media(getClass().getResource("/org/adjgroup/project/audio/endingBGM.mp3").toExternalForm());

    /**
     * This initializes the audio components,
     * sets up the background music, and applies the volume settings.
     */
    public AudioManager()
    {
        // Initialize audio components for sound effects
        hoverSound = new AudioClip(getClass().getResource("/org/adjgroup/project/audio/hoverBt.mp3").toExternalForm());
        shopSound = new AudioClip(getClass().getResource("/org/adjgroup/project/audio/ShopSound.mp3").toExternalForm());
        attackSound = new AudioClip[]{
                new AudioClip(getClass().getResource("/org/adjgroup/project/audio/SlashSound.mp3").toExternalForm()),
                new AudioClip(getClass().getResource("/org/adjgroup/project/audio/SlashSound2.mp3").toExternalForm()),
                new AudioClip(getClass().getResource("/org/adjgroup/project/audio/SlashSound3.mp3").toExternalForm()),
                new AudioClip(getClass().getResource("/org/adjgroup/project/audio/SlashSound4.mp3").toExternalForm())
        };

        // Set music player to loop
        musicPlayer = new MediaPlayer(ctcBGM);

        // Apply initial volume settings
        updateAudioVolumes();
    }

    /**
     * Starts the "click to continue" background music, setting it to loop indefinitely.
     */
    public void ctcMusic()
    {
        musicPlayer = new MediaPlayer(ctcBGM);
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        musicPlayer.play();
    }

    /**
     * Starts the ending background music, setting it to loop indefinitely.
     */
    public void endingBGM()
    {
        musicPlayer = new MediaPlayer(endingBGM);
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        musicPlayer.play();
    }

    /**
     * Starts the main game background music, setting it to loop indefinitely.
     */
    public void MGMusic()
    {
        musicPlayer = new MediaPlayer(mainBGM);
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        musicPlayer.play();
    }

    /**
     * Updates the volume levels for all audio components based on the current settings.
     * The master volume affects both music and sound effects.
     */
    public void updateAudioVolumes()
    {
        musicPlayer.setVolume(musicVolume * masterVolume);  // Apply master volume to music
        hoverSound.setVolume(sfxVolume * masterVolume);  // Apply master volume to sound effects
        shopSound.setVolume(sfxVolume * masterVolume);
        for (AudioClip clip : attackSound)
        {
            clip.setVolume(sfxVolume * masterVolume);
        }
    }

    /**
     * Sets the master volume for all audio.
     *
     * @param volume The new master volume (0.0 to 1.0).
     */
    public void setMasterVolume(double volume)
    {
        this.masterVolume = volume;
        updateAudioVolumes();  // Apply updated volume to all audio
    }

    /**
     * Sets the volume for background music.
     *
     * @param volume The new music volume (0.0 to 1.0).
     */
    public void setMusicVolume(double volume)
    {
        this.musicVolume = volume;
        updateAudioVolumes();  // Apply updated volume to music
    }

    /**
     * Sets the volume for sound effects.
     *
     * @param volume The new sound effects volume (0.0 to 1.0).
     */
    public void setSfxVolume(double volume)
    {
        this.sfxVolume = volume;
        updateAudioVolumes();  // Apply updated volume to sound effects
    }

    // Getters for volume settings
    /**
     * Gets the current master volume level.
     *
     * @return The current master volume.
     */
    public double getMasterVolume()
    {
        return masterVolume;
    }

    /**
     * Gets the current background music volume level.
     *
     * @return The current music volume.
     */
    public double getMusicVolume()
    {
        return musicVolume;
    }

    /**
     * Gets the current sound effects volume level.
     *
     * @return The current sound effects volume.
     */
    public double getSfxVolume()
    {
        return sfxVolume;
    }

}
