package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Test;

/**
 * @author Joshua Bicknese
 */
public class FoxTest
{

	@Test
	public void constructorTest()
	{
		Fox b = new Fox(null, 1, 2, 3);
		assertEquals(3, b.age);
		assertEquals(1, b.row);
		assertEquals(2, b.column);
	}

	@Test
	public void idTest()
	{
		Badger b = new Badger(null, 1, 2, 3);
		assertEquals(State.BADGER, b.getID());
	}
	
	@Test
	public void aTest()
	{
		World w = new World(3);
		w.randomInit();
		Fox b = new Fox(w, 0, 0, 6);
		assertTrue(b.next(w) instanceof Empty);
	}
	
	@Test
	public void bTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/fox b test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Badger);
	}
	
	@Test
	public void cTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/fox c test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Empty);
	}
	
	@Test
	public void dTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/fox d test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Fox);
	}
}
