package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Test;

/**
 * @author Joshua Bicknese
 */
public class EmptyTest
{
	@Test
	public void constructorTest()
	{
		Empty b = new Empty(null, 1, 2);
		assertEquals(1, b.row);
		assertEquals(2, b.column);
	}

	@Test
	public void idTest()
	{
		Empty b = new Empty(null, 1, 2);
		assertEquals(State.EMPTY, b.getID());
	}
	
	@Test
	public void aTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/empty a test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Rabbit);
	}
	
	@Test
	public void bTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/empty b test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Fox);
	}
	
	@Test
	public void cTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/empty c test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Badger);
	}
	
	@Test
	public void dTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/empty d test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Grass);
	}
	
	@Test
	public void eTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/empty e test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Empty);
	}
}
