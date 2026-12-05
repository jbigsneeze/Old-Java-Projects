package chess.main;

import java.awt.Point;

import chess.pieces.*;

public class Square
{
	private Piece piece;
	private Point loc;
	public Square(int x, int y)
	{
		loc = new Point(x, y);
	}
	
	public boolean isEmpty()
	{
		return getPiece() == null;
	}

	public Piece getPiece()
	{
		return piece;
	}

	public void setPiece(Piece piece)
	{
		this.piece = piece;
	}

	public Point getLoc()
	{
		return loc;
	}
}
