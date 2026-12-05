package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Test;

/**
 * @author Joshua Bicknese
 */
public class WorldTest
{
	@Test
	public void constructorTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/living test.txt");
		assertTrue(w.grid[0][0] instanceof Grass);
		assertTrue(w.grid[0][1] instanceof Empty);
		assertTrue(w.grid[0][2] instanceof Empty);
		assertTrue(w.grid[1][0] instanceof Badger);
		assertTrue(w.grid[1][1] instanceof Badger);
		assertTrue(w.grid[1][2] instanceof Rabbit);
		assertTrue(w.grid[2][0] instanceof Fox);
		assertTrue(w.grid[2][1] instanceof Fox);
		assertTrue(w.grid[2][2] instanceof Fox);
	}

	@Test
	public void toStringTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/living test.txt");
		assertEquals("G  E  E  \nB0 B0 R0 \nF0 F0 F0 \n", w.toString());
	}
}