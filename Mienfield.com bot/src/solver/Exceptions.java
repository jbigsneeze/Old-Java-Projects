package solver;

class ScreenNotMaximizedException extends Exception
{
	public ScreenNotMaximizedException(String msg)
	{
		super(msg);
	}
}

class UnexpectedImageSizeException extends Exception
{
    public UnexpectedImageSizeException(String msg)
    {
        super(msg);
    }
}
