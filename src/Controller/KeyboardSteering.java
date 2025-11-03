package Controller;

import java.awt.event.KeyListener;

import Model.FireShot;
import Model.Missile;
import Model.Point2D;
import View.GameView;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyboardSteering {
	
	private Missile playerMissile;
	private GameView GameView;
	
	public KeyboardSteering(GameView GameView, Missile playerMissile) {
		this.playerMissile = playerMissile;
		this.GameView = GameView;
	}
	
	public Missile getPlayerMissile() {
		return this.playerMissile;
	}
	
	public void setPlayerMissile(Missile playerMissile) {
		this.playerMissile = playerMissile;
	}
	
	public GameView getGameBoardUI() {
		return this.GameView;
	}
	
	public void setGameBoardUI(GameView GameView) {
		this.GameView = GameView;
	}
	
	public EventHandler<KeyEvent> getEventHandler() {
		EventHandler<KeyEvent> eventHandler = new EventHandler<KeyEvent>() {
			@Override
            public void handle(KeyEvent event) {
            	Missile playerMissile = GameView.getGameController().getMissile();
            	int xPos = playerMissile.getPosition().getX();
            	int yPos = playerMissile.getPosition().getY();
            	System.out.println("X pos: " + xPos + " Y pos: " + yPos);
            	
                switch (event.getCode()) {
                    case L: 
                    	// keyboard for moving left
                    	playerMissile.setDirection(270);
                    	System.out.println("You just pressed left!");
                    	if (xPos > 0) {
                    		playerMissile.updatePosition(xPos + (playerMissile.getSize().getWidth() - 5), yPos);
                    	}
                    	break;
                    	
                    case R: 
                    	// keyboard for moving right
                    	playerMissile.setDirection(90);
                    	System.out.println("You just pressed right!");
                    	if (xPos < GameView.getDefaultSize().getWidth() - playerMissile.getSize().getWidth()) {
                    		playerMissile.updatePosition(xPos + (playerMissile.getSize().getWidth() + 5), yPos);
                    	}
                    	break;
                    	
                    case S:
                    	FireShot fs = new FireShot(new Point2D(xPos, playerMissile.getSize().getHeight()));
                    	GameView.getGameController().getMissile().setFireShot(fs);
                    	
                    	GameView.setSpacebarPressed(true);
                    	// keyboard for shooting
                    	System.out.println("You just pressed space.");
                    	break;
                }
            }
		};
		return eventHandler;
	}
}
