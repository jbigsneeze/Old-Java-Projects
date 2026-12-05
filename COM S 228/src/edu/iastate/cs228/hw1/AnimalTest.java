package edu.iastate.cs228.hw1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Test; 

/**
 * @author Joshua Bicknese
 */
public class AnimalTest
{
	@Test
	public void ageTest()
	{
		Animal a = new Badger(null, 0, 0, 2);
		assertEquals(2, a.myAge());
	}
}
