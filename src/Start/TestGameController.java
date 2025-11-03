package Start;

import static org.easymock.EasyMock.*;
import static org.junit.Assert.*;

import org.easymock.*;
import org.junit.Test;
import org.junit.runner.RunWith;

import Controller.GameController;
import Controller.Highscore;
import Model.Dimension2D;

@RunWith(EasyMockRunner.class) 
public class TestGameController {

	@TestSubject
	private GameController g = new GameController(new Dimension2D(200, 200));
	
	@Mock
	private Highscore h;
	
	@Test
	public void testAddScoreSucceed() {
		int sizeBefore = g.getListOfHighScore().size();
		expect(h.writeDataInFile()).andReturn(true);
		replay(h);
		g.addScore(h);
		
		assertEquals("Score was supposed to be added, but isn't.", sizeBefore + 1, g.getListOfHighScore().size());
	}
	
	@Test
	public void testAddScoreFail() {
		int sizeBefore = g.getListOfHighScore().size();
		expect(h.writeDataInFile()).andReturn(false);
		replay(h);
		g.addScore(h);
		
		assertEquals("Score was supposed to be added, but isn't.", sizeBefore, g.getListOfHighScore().size());
	}
}
