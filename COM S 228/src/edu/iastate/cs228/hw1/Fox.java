package edu.iastate.cs228.hw1;

/**
 * A fox eats rabbits and competes against a badger.
 * @author Joshua Bicknese
 */
public class Fox extends Animal 
{
	/**
	 * Constructor 
	 * @param w - world
	 * @param r - row position 
	 * @param c - column position
	 * @param a - age 
	 */
	public Fox(World w, int r, int c, int a) 
	{
		world = w;
		row = r;
		column = c;
		age = a;
	}

	/**
	 * A fox occupies the square. 	 
	 */
	@Override
	public State getID()
	{
		return State.FOX; 
	}

	/**
	 * A fox dies of old age or hunger, or from attack by numerically superior badgers. 
	 * @param wNew - world of the next cycle
	 * @return Living life form occupying the square in the next cycle. 
	 */
	@Override
	public Living next(World wNew)
	{
		int[] pop = census();
		if(age == 6)
			return new Empty(wNew, row, column); // a)
		else if(pop[0] > pop[2])
			return new Badger(wNew, row, column, 0); // b)
		else if(pop[0] + pop[2] > pop[4])
			return new Empty(wNew, row, column); // c)
		else
		{
			age++;
			return this; // d)
		}
	}
}