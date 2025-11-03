package View;




import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;

import Model.Dimension2D;
import Model.FireShot;
import Controller.GameController;
import Controller.KeyboardSteering;
import Model.Point2D;
import Controller.AudioPlayer;
import Model.Actor;
import Controller.MouseSteering;

/**
 * This class implements the user interface for steering the player missile. The
 * user interface is implemented as a Thread that is started by clicking the
 * start button on the tool bar and stops by the stop button.
 *
 */
public class GameView extends Canvas implements Runnable {
	private static final Color backgroundColor = Color.BLACK;
	private static final int SLEEP_TIME = 1000 / 25; // this gives us 25fps
	private static final Dimension2D DEFAULT_SIZE = new Dimension2D(800, 480);
	// attribute inherited by the JavaFX Canvas class
	private GraphicsContext graphicsContext = this.getGraphicsContext2D();

	// thread responsible for starting game
	private Thread theThread;

	// user interface objects
	private GameController gameController;
	private Dimension2D size;
	private Toolbar toolBar;
	
	// user control objects
	private KeyboardSteering keyboardSteering;

	private HashMap<Actor, Image> actorImages;
	private Image fireShotImage;
	private boolean spacebarPressed;
	public static boolean borderReached = false;

	/**
	 * Sets up all attributes, starts the mouse steering and sets up all graphics
	 * @param toolBar used to start and stop the game
	 */
	public GameView(Toolbar toolBar) {
		this.toolBar = toolBar;
		this.size = getPreferredSize();
		gameSetup();
	}

	/**
	 * Called after starting the game thread
	 * Constantly updates the game board and renders graphics
	 * @see Runnable#run()
	 */
	
	@Override
	public void run() {
		while (this.gameController.isRunning()) {
			// updates actor's positions and re-renders graphics
			this.gameController.update();
			// when this.gameBoard.hasWon() is null, do nothing
			if (this.gameController.hasWon() == Boolean.FALSE) {
				showAsyncAlert("Oh.. you lost.");
				this.stopGame();
			}
			else if (this.gameController.hasWon() == Boolean.TRUE) {
				showAsyncAlert("Congratulations! You won!!");
				this.stopGame();
			}
			paint(this.graphicsContext);
			try {
				Thread.sleep(SLEEP_TIME); // milliseconds to sleep
			} catch (InterruptedException ex) {
				ex.printStackTrace();
			}
		}
	}
	
	public static Dimension2D getDefaultSize() {
		return DEFAULT_SIZE;
	}


	public GameController getGameController() {
		return this.gameController;
	}
	
	/**
	 * 
	 * @return mouse steering control object
	 */
	
	public KeyboardSteering getKeyboardSteering() {
		return this.keyboardSteering;
	}

	/**
	 * @return preferred gameBoard size
	 */
	public static Dimension2D getPreferredSize() {
		return DEFAULT_SIZE;
	}
	
	public boolean getSpacebarPressed() {
		return spacebarPressed;
	}
	
	public void setSpacebarPressed(boolean spacebarPressed) {
		this.spacebarPressed = spacebarPressed;
	}

	/**
	 * Removes all existing actors from the game board and re-adds them. Status bar is
	 * set to default value. Player's missile is reset to default starting position.
	 * Renders graphics.
	 */
	public void gameSetup() {
		this.gameController = new GameController(this.size);
		this.gameController.setAudioPlayer(new AudioPlayer());
		this.widthProperty().set(this.size.getWidth());
		this.heightProperty().set(this.size.getHeight());
		this.size = new Dimension2D(getWidth(), getHeight());
		this.actorImages = new HashMap<>();
		this.keyboardSteering = new KeyboardSteering(this, this.gameController.getMissile());
		this.gameController.resetActors();
		
		this.gameController.getActors().forEach(actor -> this.actorImages.put(actor, this.getImage(actor.getIconLocation())));
		this.actorImages.put(this.gameController.getMissile(), this.getImage(this.gameController.getMissile().getIconLocation()));
		this.fireShotImage = this.getImage(this.gameController.getMissile().getFireShot().getIconLocation());
		
		paint(this.graphicsContext);
		this.toolBar.resetToolBarButtonStatus(false);
	}

    /**
     * Sets the actor's image
     *
     * @param actorImageFilePath: an image file path that needs to be available in the resources folder of the project
     */
    private Image getImage(String actorImageFilePath) {
        try {
        	String path = Path.of(actorImageFilePath).toAbsolutePath().getParent() + "\\resources\\" + actorImageFilePath;
        	URL actorImageUrl = null;
    		try {
    			actorImageUrl = new URL("file:/" + path);
    		} catch (MalformedURLException e) {
    			// TODO Auto-generated catch block
    			e.printStackTrace();
    		}
            //URL musicSourceUrl = getClass().getClassLoader().getResource(actorImageFilePath);
            
            if(actorImageUrl == null) {
                throw new RuntimeException("Please ensure that your resources folder contains the appropriate files for this exercise.");
            }
            InputStream inputStream = actorImageUrl.openStream();
            return new Image(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
	 * Starts the GameView Thread, if it wasn't running. Starts the game controller,
	 * which causes the actors to change their positions (i.e. move). Renders graphics
	 * and updates tool bar status.
	 */
	public void startGame() {
		if (!this.gameController.isRunning()) {
			this.gameController.startGame();
			this.theThread = new Thread(this);
			this.theThread.start();
			paint(this.graphicsContext);
			this.toolBar.resetToolBarButtonStatus(true);
		}
	}


	private void paint(GraphicsContext graphics) {
		graphics.setFill(backgroundColor);
		graphics.fillRect(0, 0, getWidth(), getHeight());

		for (Actor actor : this.gameController.getActors()) {
			paintActor(actor, graphics);
		}
		// render player car
		paintActor(this.gameController.getMissile(), graphics);
		getGameController().getMissile().getFireShot().setShot(spacebarPressed);
		
		if (this.spacebarPressed && !borderReached) {
			paintFireShot(this.gameController.getMissile().getFireShot(), graphics);
		}
	}

	/**
	 * Show image of an actor at the current position of the actor.
	 * @param car to be drawn
	 * @param graphics used to draw changes
	 */
	private void paintActor(Actor actor, GraphicsContext graphics) {
		Point2D carPosition = actor.getPosition();
		Point2D canvasPosition = convertPosition(carPosition);

		graphics.drawImage(this.actorImages.get(actor), canvasPosition.getX(), canvasPosition.getY(),
				actor.getSize().getWidth(), actor.getSize().getHeight());
	}
	
	public void paintFireShot(FireShot fireShot, GraphicsContext graphics) {
		graphics.drawImage(this.fireShotImage, fireShot.getPosition().getX(), fireShot.getPosition().getY(),
				fireShot.getSize().getWidth(), fireShot.getSize().getHeight());
	}

	/**
	 * Converts position of car to position on the canvas
	 * @param toConvert the point to be converted
	 */
	public Point2D convertPosition(Point2D toConvert) {
		return new Point2D(toConvert.getX(), getHeight() - toConvert.getY());
	}

	/**
	 * Stops the game board and set the tool bar to default values.
	 */
	public void stopGame() {
		if (this.gameController.isRunning()) {
			this.gameController.stopGame();
			spacebarPressed = false;
			this.toolBar.resetToolBarButtonStatus(false);
		}
	}

    
    public void showAsyncAlert(String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(message);
            alert.showAndWait();
            this.gameSetup();
        });
    }
}