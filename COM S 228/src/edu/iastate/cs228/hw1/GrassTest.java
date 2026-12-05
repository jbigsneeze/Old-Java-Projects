package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Test;

/**
 * @author Joshua Bicknese
 */
public class GrassTest
{
	@Test
	public void constructorTest()
	{
		Grass b = new Grass(null, 1, 2);
		assertEquals(1, b.row);
		assertEquals(2, b.column);
	}

	@Test
	public void idTest()
	{
		Grass b = new Grass(null, 1, 2);
		assertEquals(State.GRASS, b.getID());
	}
	
	@Test
	public void aTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/grass a test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Empty);
	}
	
	@Test
	public void bTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/grass b test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Rabbit);
	}
	
	@Test
	public void cTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/grass c test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Grass);
	}
}
