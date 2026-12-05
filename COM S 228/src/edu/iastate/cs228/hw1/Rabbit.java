package edu.iastate.cs228.hw1;

/**
 * A rabbit eats grass and lives no more than three years.
 * @author Joshua Bicknese
 */
public class Rabbit extends Animal 
{
	/**
	 * Constructor 
	 * @param w - world
	 * @param r - row position 
	 * @param c - column position
	 * @param a - age 
	 */
	public Rabbit(World w, int r, int c, int a) 
	{
		world = w;
		row = r;
		column = c;
		age = a;
	}

	// Rabbit occupies the square.
	@Override
	public State getID()
	{
		return State.RABBIT; 
	}

	/**
	 * A rabbit dies of old age or hunger, or it is eaten if there are as many 
	 * foxes and badgers in the neighborhood.  
	 * @param wNew - world of the next cycle 
	 * @return Living new life form occupying the same square
	 */
	@Override
	public Living next(World wNew)
	{
		int[] pop = census();
		if(age == 3)
			return new Empty(wNew, row, column); // a)
		else if(pop[3] == 0)
			return new Empty(wNew, row, column); // b)
		else if(pop[0] + pop[2] >= pop[4] && pop[2] > pop[0]) //FIXME is it || or && ???
			return new Fox(wNew, row, column, 0); // c)
		else if(pop[0] > pop[4])
			return new Badger(wNew, row, column, 0); // d)
		else
		{
			age++;
			return this; // e)
		}
	}
}