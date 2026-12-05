package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Test;

/**
 * @author Joshua Bicknese
 */
public class RabbitTest
{
	@Test
	public void constructorTest()
	{
		Rabbit b = new Rabbit(null, 1, 2, 2);
		assertEquals(2, b.age);
		assertEquals(1, b.row);
		assertEquals(2, b.column);
	}

	@Test
	public void idTest()
	{
		Rabbit b = new Rabbit(null, 1, 2, 3);
		assertEquals(State.RABBIT, b.getID());
	}
	
	@Test
	public void aTest()
	{
		World w = new World(3);
		w.randomInit();
		Rabbit b = new Rabbit(w, 0, 0, 3);
		assertTrue(b.next(w) instanceof Empty);
	}
	
	@Test
	public void bTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/rabbit b test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Empty);
	}
	
	@Test
	public void cTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/rabbit c test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Fox);
	}
	
	@Test
	public void dTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/rabbit d test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Badger);
	}
	
	@Test
	public void eTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/rabbit e test.txt");
		assertTrue(w.grid[1][1].next(null) instanceof Rabbit);
	}
}
