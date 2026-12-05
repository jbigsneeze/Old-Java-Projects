package edu.iastate.cs228.hw5;

/**
 * Expression thrown for a video not in the inventory.
 *
 * @author Yan-Bin Jia
 */
public class FilmNotInInventoryException extends Exception
{
	public FilmNotInInventoryException()
	{
		super();
	}

	public FilmNotInInventoryException(String msg)
	{
		super(msg);
	}
}