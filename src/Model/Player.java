package Model;


import Model.Missile;;

/**
 * This class defines the player. Each player has its own car.
 *
 */
public class Player {

	private Missile missile;

	/**
	 * Constructor that allocates a car to the player
	 * 
	 * @param car the car that should be the player's car
	 */
	public Player(Missile missile) {
		this.missile = missile;
	}

	/**
	 * @param car the player's new car
	 */
	public void setActor(Missile missile) {
		this.missile = missile;
	}

	/**
	 * @return The player's current car
	 */
	public Missile getActor() {
		return this.missile;
	}

}
