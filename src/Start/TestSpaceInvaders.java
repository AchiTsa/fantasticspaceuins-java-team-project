package Start;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import Controller.GameController;
import Model.Actor;
import Model.Alien;
import Model.Dimension2D;
import Model.FireShot;
import Model.Missile;
import Model.Point2D;
import View.GameView;

class TestSpaceInvaders {

	@Test
	void testAddActors() {
		GameController gameController = new GameController(new Dimension2D(200, 200));
		int sizeBefore = gameController.getActors().size();
		gameController.addActors();
		assertEquals("Actors not added correctly!", sizeBefore + GameController.NUMBER_OF_ACTORS, gameController.getActors().size());
	}
	
	@Test
	void testIncrementSpeed() {
		Actor actor = new Alien(20, 20);
		int alienSpeedBefore = actor.getSpeed();
		
		actor.incrementSpeed();
		assertEquals("Alien's speed was supposed to be incremented.", alienSpeedBefore + 1, actor.getSpeed());
	}
	
	@Test 
	void testSetDestructed() {
		// checks whether a destructer actor really stops
		Actor actor = new Alien(20, 20);
		actor.setDistructed();
		
		assertTrue("Car must stop if destructed, but doesn't.", actor.getSpeed() == 0);
		// meaning that actor stops due to the destruction
	}
	
	@Test
	void testUpdatePosition() { // tests updatePosition method of FireShot class
		FireShot fs = new FireShot(new Point2D(0, 0));
		int yCoordinateBefore = fs.getPosition().getY();
		fs.updatePosition();
		
		// when position of fire shot is updated, it only moves by 5 to positive y direction (considering that
		// moving backward for a fireshot doesn't make sense, if it's already shot
		
		assertTrue("Position of fireshot is not updated correctly.", yCoordinateBefore + 5 == fs.getPosition().getY());
	}
	
	@Test
	void testUpdatePositionBorderReached() { // tests updatePosition method of FireShot class
		FireShot fs = new FireShot(new Point2D(0, GameView.getDefaultSize().getHeight() + 5)); // Border reached
		int yCoordinateBefore = fs.getPosition().getY();
		fs.updatePosition();
		
		// if border of game board is reached, then fire shot shouldn't move further
		
		assertTrue("Position of fireshot is not updated correctly.", yCoordinateBefore == fs.getPosition().getY());
	}
	
	@Test
	void testFireShotOfMissile() { // tests whether fire shot and missile have the same x coordinates
		Missile missile = new Missile(0, 0);
		FireShot fireShot = missile.getFireShot();
		
		assertEquals("Fireshot and Missile should have the same x coordinates!", fireShot.getPosition().getX(), missile.getPosition().getX());
	}
	
	@Test
	void testSetDirection() { 
		Actor actor = new Missile(0, 0);
		
		actor.setDirection(350);
		assertEquals("Direction was supposed to be assigned correctly, but isn't", actor.getDirection(), 350);
	}
	
	@Test
	void testSetInvalidDirection() {
		Actor actor = new Missile(0, 0);
		assertThrows(IllegalArgumentException.class, () -> actor.setDirection(-50), "IllegalArgumentException was supposed to be thrown.");
	}
	
	// remaining 2 test cases are in TestGameController class
}
