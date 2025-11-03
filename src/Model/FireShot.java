package Model;

import View.GameView;

public class FireShot {
	
	private Point2D position;
	private String iconLocation;
	private boolean shot;
	public static String DEFAULT_FIRESHOT_IMAGE_FILE = "FireShot.gif";
	private Dimension2D size = new Dimension2D(20, 80);
	
	public FireShot(Point2D position) {
		this.position = position;
		this.setIcon(DEFAULT_FIRESHOT_IMAGE_FILE);
	}
	
	public boolean getShot() { // :D
		return shot;
	}
	
	public void setShot(boolean shot) {
		this.shot = shot;
	}
	
	public Point2D getPosition() {
		return position;
	}
	
	public void setPosition(Point2D position) {
		this.position = position;
	}
	
	public String getIconLocation() {
        return this.iconLocation;
    }
	
	public Dimension2D getSize() {
		return size;
	}
	
	public void setSize(Dimension2D size) {
		this.size = size;
	}

    /**
     * Sets the image of the Actor
     *
     * @param iconLocation path of the image file
     * @throws IllegalArgumentException
     */
    protected void setIcon(String iconLocation) throws IllegalArgumentException {
        if (iconLocation == null) {
            throw new IllegalArgumentException("The chassis image of a Actors connot be null.");
        }
        this.iconLocation = iconLocation;
    }
	
	public void updatePosition() {
		if (this.getPosition().getY() + 5 < (GameView.getDefaultSize().getHeight() - this.getSize().getHeight() - 5)) {
			this.setPosition(new Point2D(this.getPosition().getX(), this.getPosition().getY() + 5));
		}
		else { // reached the border, making fireshot disappear
			GameView.borderReached = true;
		}
	}
}
