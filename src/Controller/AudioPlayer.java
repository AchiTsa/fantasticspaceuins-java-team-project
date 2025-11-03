package Controller;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;

/**
 * This class handles the background music played during the game
 *
 */
public class AudioPlayer implements AudioPlayerInterface {

    private MediaPlayer mediaPlayer;
    private boolean playingBackgroundMusic;
    public boolean destructionSoundPlayed = false;


	public AudioPlayer() {
		this.playingBackgroundMusic = false;
	}

    @Override
    public String getBackgroundMusicFilePath() {
        return BACKGROUND_MUSIC_FILE;
    }

    @Override
    public String getShootSoundFilePath() {
	    return SHOOT_SOUND;
    }

	public void playBackgroundMusic() {
		if (!this.playingBackgroundMusic) {
			this.playingBackgroundMusic = true;
			this.mediaPlayer = new MediaPlayer(loadAudioFile(getBackgroundMusicFilePath()));
			this.mediaPlayer.setAutoPlay(true);
			this.mediaPlayer.setOnEndOfMedia(() -> AudioPlayer.this.mediaPlayer.seek(Duration.ZERO));
			this.mediaPlayer.play();
		}
	}
	
	private Media loadAudioFile(String fileName) {
		String path = Path.of(fileName).toAbsolutePath().getParent() + "\\resources\\" + fileName;
		URL musicSourceUrl = null;
		try {
			musicSourceUrl = new URL("file:/" + path);
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    //URL musicSourceUrl = getClass().getClassLoader().getResource(fileName);
	    if(musicSourceUrl == null) {
            throw new RuntimeException("Please ensure that your resources folder contains the appropriate files for this exercise.");
        }
		String musicSource = musicSourceUrl.toString();
		return new Media(musicSource);
	}


	public void stopBackgroundMusic() {
		if (this.playingBackgroundMusic) {
			this.playingBackgroundMusic = false;
			this.mediaPlayer.stop();
		}
	}


	public boolean isPlayingBackgroundMusic() {
		return playingBackgroundMusic;
	}

    @Override
    public void playDestructionSound() {
        MediaPlayer mediaPlayerBang = new MediaPlayer(loadAudioFile(getShootSoundFilePath()));
        mediaPlayerBang.play();
        this.destructionSoundPlayed = true;
    }

    @Override
    public boolean getDestructionSoundPlayed() {
        return this.destructionSoundPlayed;
    }

}
