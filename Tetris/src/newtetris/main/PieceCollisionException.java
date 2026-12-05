package newtetris.main;

public class PieceCollisionException extends Exception
{
	public PieceCollisionException()
	{
		super();
	}

	public PieceCollisionException(String msg)
	{
		super(msg);
	}
}
