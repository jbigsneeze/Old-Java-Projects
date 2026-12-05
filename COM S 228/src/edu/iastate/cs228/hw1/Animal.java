package edu.iastate.cs228.hw1;

/**
 * This class is to be extended by the Badger, Fox, and Rabbit classes.
 * @author Joshua Bicknese
 */
public abstract class Animal extends Living implements MyAge
{
	protected int age;

	/**
	 * @return age of the animal 
	 */
	@Override
	public int myAge()
	{
		return age; 
	}
}