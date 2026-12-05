package edu.iastate.cs228.hw5;

/**
 * Exception is thrown if a requested movie has no video copy left in the store.
 *
 * @author Yan-Bin Jia
 */
public class AllCopiesRentedOutException extends Exception
{
	public AllCopiesRentedOutException()
	{
		super();
	}

	public AllCopiesRentedOutException(String msg)
	{
		super(msg);
	}
}