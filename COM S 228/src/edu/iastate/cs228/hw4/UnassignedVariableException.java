package edu.iastate.cs228.hw4;

public class UnassignedVariableException extends Exception
{
	private static final long serialVersionUID = 1L;

	public UnassignedVariableException()
	{
		super();
	}
	  
	public UnassignedVariableException(String msg)
	{
	    super(msg);
	}
}