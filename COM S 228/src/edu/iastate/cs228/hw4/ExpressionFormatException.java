package edu.iastate.cs228.hw4;

/**
 * Expression thrown in PostfixExample for an invalid expression.
 * 
 * @author Steve Kautz
 */
public class ExpressionFormatException extends Exception
{
	private static final long serialVersionUID = 1L;

	public ExpressionFormatException()
	{
		super();
	}

	public ExpressionFormatException(String msg)
	{
		super(msg);
	}
}