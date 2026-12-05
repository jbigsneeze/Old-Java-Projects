package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;

import java.io.FileNotFoundException;

import org.junit.Test;

/**
 * @author Joshua Bicknese
 */
public class PredatorPreyTest
{
	@Test
	public void updateWorldTest() throws FileNotFoundException
	{
		World w1 = new World("C:/Users/josh/Documents/Fall 2015/COM S 228/pp test 1.txt");
		World w2 = new World(w1.getWidth());
		PredatorPrey.updateWorld(w1, w2);
		assertEquals("R1 R1 B1 \nG  G  G  \nG  G  G  \n", w2.toString());
	}
}
