package Controller;

public interface AudioPlayerInterface {

    public static final String BACKGROUND_MUSIC_FILE = "song.wav";
    public static final String SHOOT_SOUND = "Shoot.wav";
    public static final String DESTRUCTION_SOUND = "InvaderKilled.wav";
    
    String getShootSoundFilePath();
    String getBackgroundMusicFilePath();
    void playBackgroundMusic();
    void stopBackgroundMusic();
    boolean isPlayingBackgroundMusic();
    void playDestructionSound();
    boolean getDestructionSoundPlayed();

}
