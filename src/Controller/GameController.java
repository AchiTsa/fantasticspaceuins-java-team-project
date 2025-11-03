package Controller;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import Controller.AudioPlayerInterface;
import Model.Actor;
import Model.Alien;
import Model.Dimension2D;
import Model.Missile;
import Model.Player;
import View.GameView;
import javafx.scene.input.KeyCode;
import Controller.Destruction;

public class GameController {

	// list of all active actors
	private List<Actor> actors = new ArrayList<>();

	private Player player;

	private AudioPlayerInterface audioPlayer;

	private Dimension2D size;

	// list of all shot aliens 
	private List<Actor> losers = new ArrayList<>();

	// true if game is running, false if game is stopped
	private boolean isRunning;

	private Boolean gameWon;

	// constants
	public static int NUMBER_OF_ACTORS = 10;
	
	private Highscore highscore;
	
	private List<Highscore> listOfHighScores = new LinkedList<>();


	public GameController(Dimension2D size) {
		Missile missile = new Missile(250, 30);
		this.player = new Player(missile);
		this.size = size;
		this.addActors();
	}
	
	public List<Highscore> getListOfHighScore() {
		return listOfHighScores;
	}
	
	public void setListOfHighScore(List<Highscore> listOfHighScores) {
		this.listOfHighScores = listOfHighScores;
	}
	
	public void addScore(Highscore h) {
		if (highscore.writeDataInFile()) {
			listOfHighScores.add(h);
		}
	}

	/**
	 * Adds specified number of aliens to the actors list, creates new object for each
	 * actor
	 */
	public void addActors() {
		for (int i = 0; i < NUMBER_OF_ACTORS; i++) {
			this.actors.add(new Alien(this.size.getWidth(), this.size.getHeight()));
		}
	}

	/**
	 * Removes all existing actors from the actors list, resets the position of the
	 * missile, Invokes the creation of new actor objects by calling addActors()
	 */
	public void resetActors() {
		this.player.getActor().reset(this.size.getHeight());
		this.actors.clear();
		addActors();
	}

	/**
	 * Checks if game is currently running by checking if the thread is running
	 * 
	 * @return boolean isRunning
	 */
	public boolean isRunning() {
		return this.isRunning;
	}

	/**
	 * Used for testing only
	 */
	public void setRunning(boolean isRunning) {
		this.isRunning = isRunning;
	}

	/**
	 * 
	 * @return null if the game is running; true if the player has won; false if the
	 *         player has lost
	 */
	public Boolean hasWon() {
		return this.gameWon;
	}

	/**
	 * @return list of actors
	 */
	public List<Actor> getActors() {
		return this.actors;
	}

	/**
	 * @return the player's missile
	 */
	public Missile getMissile() {
		return this.player.getActor();
	}

	/**
	 * @return the game's instance of AudioPlayer
	 */
	public AudioPlayerInterface getAudioPlayer() {
		return this.audioPlayer;
	}

	public void setAudioPlayer(AudioPlayerInterface audioPlayer) {
		this.audioPlayer = audioPlayer;
	}

	/**
	 * Updates the position of each actor
	 */
	public void update() {
		moveActors();
	}

	/**
	 * Starts the game. Actors start to move and background music starts to play.
	 */
	public void startGame() {
		playMusic();
		this.isRunning = true;
	}

	/**
	 * Stops the game. Actors stop moving and background music stops playing.
	 */
	public void stopGame() {
		stopMusic();
		this.isRunning = false;
	}

	/**
	 * Starts the background music
	 */
	public void playMusic() {
		this.audioPlayer.playBackgroundMusic();
	}

	/**
	 * Stops the background music
	 */
	public void stopMusic() {
		this.audioPlayer.stopBackgroundMusic();
	}

	/**
	 * @return list of loser actors
	 */
	public List<Actor> getLosers() {
		return this.losers;
	}

	/**
	 * Iterate through list of actors (without the player's missile) and update each actor's
	 * position Update player's missile afterwards separately
	 * @throws InterruptedException 
	 */
	
	
	
	public void moveActors() {

		List<Actor> actors = getActors();

		// maximum x and y values an actor can have depending on the size of the game board
		int maxX = (int) size.getWidth();
		int maxY = (int) size.getHeight();

		// update the positions of the player's missile and the aliens
		for (Actor actor : actors) {
			actor.updatePosition(maxX, maxY / 6);
		}
		
		if (getMissile().getFireShot().getShot() == true) {
			this.getMissile().getFireShot().updatePosition();
		}
		else {
			GameView.borderReached = false;
		}

		//player.getActor().updatePosition(maxX, maxY);


		// iterate through all actors and check if it is crunched
		for (Actor actor : actors) {
			if (actor.isDestructed()) {
				continue; 	
			}

			Destruction destruction = new Destruction(player.getActor(), actor);

			if (destruction.isDestruction) {
				Actor winner = destruction.evaluate();
				Actor loser = destruction.evaluateLoser();
				System.out.println(winner);

				if (loser != null) {
					losers.add(loser);
					audioPlayer.playDestructionSound();
					loser.setDistructed();
				}
				
				if (loser == getMissile()) {
					System.out.println("You lost");
					gameWon = false;
					isWinner();
				}
				if (winner == getMissile() && isWinner()) {
					System.out.println("You won");
					gameWon = true;
					isWinner();
				}
			}
		}
	}

	private boolean isWinner() {
		for (Actor actor : getActors()) {
			if (!actor.isDestructed()) {
				return false;
			}
		}
		return true;
	}
}