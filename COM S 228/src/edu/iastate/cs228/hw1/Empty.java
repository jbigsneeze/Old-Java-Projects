package edu.iastate.cs228.hw1;

/** 
 * Empty squares are competed by various forms of life.
 * @author Joshua Bicknese
 */
public class Empty extends Living 
{
	/**
	 * Constructor 
	 * @param w - world
	 * @param r - row position 
	 * @param c - column position
	 */
	public Empty(World w, int r, int c)
	{
		world = w;
		row = r;
		column = c;
	}

	@Override
	public State getID()
	{
		return State.EMPTY; 
	}

	/**
	 * An empty square will be occupied by a neighboring Badger, Fox, Rabbit, or Grass, or 
	 * remain empty. 
	 * @param wNew - world of the next life cycle.
	 * @return Living life form in the next cycle.   
	 */
	@Override
	public Living next(World wNew)
	{
		int[] pop = census();
		if(pop[4] > 1)
			return new Rabbit(wNew, row, column, 0); // a)
		else if(pop[2] > 1)
			return new Fox(wNew, row, column, 0); // b)
		else if(pop[0] > 1)
			return new Badger(wNew, row, column, 0); // c)
		else if(pop[3] > 0)
			return new Grass(wNew, row, column); // d)
		else return this; // e)
	}
}