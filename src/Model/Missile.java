package Model;
import Model.Actor;

public class Missile extends Actor {
	public static String DEFAULT_MISSILE_IMAGE_FILE = "missile.gif";
	
	private FireShot fireShot = new FireShot(new Point2D(this.getPosition().getX(), this.getPosition().getY()));

	public Missile(int maxX, int maxY) {
		super(maxX, maxY);
		this.MIN_SPEED = 5;
		this.MAX_SPEED = 10;
		this.setIcon(DEFAULT_MISSILE_IMAGE_FILE);
		this.setDirection(90); // missile only moves horizontally
	}

	public FireShot getFireShot() {
		return fireShot;
	}
	
	public void setFireShot(FireShot fireShot) {
		this.fireShot = fireShot;
	}
}
