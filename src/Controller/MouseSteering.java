package Controller;


import Model.Missile;
import Model.Point2D;
import View.GameView;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

/**
 * This class is responsible for the handling the MOUSE_PRESSED Event, 
 * i.e. the steering of the UserCar 
 */

public class MouseSteering {

	//private Missile userCar;
	//private GameView GameView;
	
	/**
	 * Constructor, creates a MouseSteering instance with a specific playingFlied and userCar
	 * @param playingField
	 * @param userCar
	 */
	/*public MouseSteering(GameView GameView, Missile userCar) {
		this.userCar = userCar;
		this.GameView = GameView;
		this.GameView.addEventHandler(KeyEvent.KEY_PRESSED, this.keyHandler);
	}
	
	public Missile getUserCar() {
		return this.userCar;
	}
	
	public void setUserCar(Missile userCar) {
		this.userCar = userCar;
	}
	
	public GameView getGameBoardUI() {
		return this.GameView;
	}
	
	public void setGameBoardUI(GameView GameView) {
		this.GameView = GameView;
	}*/
	
	/*EventHandler<KeyEvent> keyHandler = new EventHandler<KeyEvent>() {
		
		
		@Override
		public void handle(KeyEvent event) {
			System.out.println("hmmm");
			if (event.getCode().equals(KeyCode.RIGHT)) {
				System.out.println("Right key pressed.");
				userCar.updatePosition(userCar.getPosition().getX() + 5, userCar.getPosition().getY());
			}
			else if (event.getCode().equals(KeyCode.LEFT)) {
				System.out.println("Left key pressed.");
				userCar.updatePosition(userCar.getPosition().getX() - 5, userCar.getPosition().getY());
			}
		}
	};	
		/*@Override
        public void handle(MouseEvent e) {
			System.out.println("Hmmmmm");
        	Point2D carPosition = MouseSteering.this.getUserCar().getPosition();
        	Point2D clickPosition = MouseSteering.this.getGameBoardUI().convertPosition(new Point2D(e.getX(), e.getY()));
    		int deltaX = (int) (clickPosition.getX() - carPosition.getX());
    		deltaX = Math.abs(deltaX);
    		int deltaY = (int) (clickPosition.getY() - carPosition.getY());
    		double diff = ((double)deltaY) / ((double)deltaX);
    		double theta = Math.atan(diff);
    		int degree = (int)Math.toDegrees(theta);

    		if(clickPosition.getX() > carPosition.getX()) {
    			degree = 90 - degree;
    		} else {
    			degree = 270 + degree;
    		}
    		userCar.setDirection(degree);
        }*/
}
