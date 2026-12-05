package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;

import java.io.FileNotFoundException;

import org.junit.Test; 

/**
 * @author Joshua Bicknese
 */
public class LivingTest
{
	@Test
	public void CensusTest() throws FileNotFoundException
	{
		World w = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/living test.txt");
		int[] pop = w.grid[1][1].census();
		assertEquals(2, pop[0]);
		assertEquals(2, pop[1]);
		assertEquals(3, pop[2]);
		assertEquals(1, pop[3]);
		assertEquals(1, pop[4]);
	}
}