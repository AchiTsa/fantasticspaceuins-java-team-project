package Model;

public class Alien extends Actor {
	
public static String DEFAULT_ALIEN_IMAGE_FILE = "Alien.gif";
	
	public Alien(int maxX, int maxY) {
		super(maxX, maxY);
		this.MIN_SPEED = 5;
		this.MAX_SPEED = 10;
		this.setRandomSpeed();
		this.setIcon(DEFAULT_ALIEN_IMAGE_FILE);
	}
	
}
