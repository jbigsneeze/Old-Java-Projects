package edu.iastate.cs228.hw1;

/**
 * Grass remains if less than 3 rabbits in the neighborhood;
 * otherwise, it is eaten.
 * @author Joshua Bicknese
 */
public class Grass extends Living 
{
	/**
	 * Constructor 
	 * @param w - world
	 * @param r - row position 
	 * @param c - column position
	 */
	public Grass(World w, int r, int c) 
	{
		world = w;
		row = r;
		column = c;
	}

	@Override
	public State getID()
	{
		return State.GRASS; 
	}

	/**
	 * Grass can be eaten out by too many rabbits in the neighborhood. Rabbits may also 
	 * multiply fast enough to take over Grass. 
	 */
	@Override
	public Living next(World wNew)
	{
		int[] pop = census();
		if(pop[4] >= pop[3] * 3)
			return new Empty(wNew, row, column); // a)
		else if(pop[4] >= 3)
			return new Rabbit(wNew, row, column, 0); // b)
		else return this; // c)
	}
}