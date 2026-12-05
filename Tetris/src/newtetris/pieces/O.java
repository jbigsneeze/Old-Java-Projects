package newtetris.pieces;

import static newtetris.util.Util.convert;

import java.awt.Point;

import newtetris.main.PieceCollisionException;

/**
 * The box Tetris piece
 * @author Joshua Bicknese
 */
public class O extends Piece
{
	/**
	 * The starting coordinates of this {@code Piece}.
	 */
	public static final Point[] O_COORDS = new Point[]
		{
			new Point(4, 0),
			new Point(5, 0),
			new Point(4, 1),
			new Point(5, 1)
		};

	public O(Integer[][] board) throws PieceCollisionException
	{
		super(convert(O_COORDS), 3, board);
		setCenter(4.5, 0.5);
	}
}