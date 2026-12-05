package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.io.FileNotFoundException;

/**
 * @author Joshua Bicknese
 */
public class BadgerTest
{
	@Test
	public void constructorTest()
	{
		Badger b = new Badger(null, 1, 2, 3);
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
		Badger b = new Badger(w, 0, 0, 4);
		assertTrue(b.next(w) instanceof Empty);
	}
	
	@Test
	public void bTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/badger b test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Fox);
	}
	
	@Test
	public void cTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/badger c test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Empty);
	}
	
	@Test
	public void dTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/badger d test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Badger);
	}
}