package edu.iastate.cs228.hw1;

/**
 * A badger eats a rabbit and competes against a fox.
 * @author Joshua Bicknese
 */
public class Badger extends Animal
{
	/**
	 * Constructor 
	 * @param w - world
	 * @param r - row position 
	 * @param c - column position
	 * @param a - age 
	 */
	public Badger(World w, int r, int c, int a) 
	{
		world = w;
		row = r;
		column = c;
		age = a;
	}

	/**
	 * A badger occupies the square. 	 
	 */
	@Override
	public State getID()
	{
		return State.BADGER;
	}

	/**
	 * A badger dies of old age or hunger, from isolation and attack by a group of foxes. 
	 * @param wNew - world of the next cycle
	 * @return Living life form occupying the square in the next cycle. 
	 */
	@Override
	public Living next(World wNew)
	{
		int[] pop = census();
		if(age >= 4)
			return new Empty(wNew, row, column); // a)
		else if(pop[0] == 1 && pop[2] > 1)
			return new Fox(wNew, row, column, 0); // b)
		else if(pop[0] + pop[2] > pop[4])
			return new Empty(wNew, row, column); // c)
		else
		{
			age++;
			return this; // d)
		}
	}
}