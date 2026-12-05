package newtetris.pieces;

import static newtetris.util.Util.convert;

import java.awt.Point;

import newtetris.main.PieceCollisionException;

/**
 * The "S" Tetris piece
 * @author Joshua Bicknese
 */
public class S extends Piece
{
	/**
	 * The starting coordinates of this {@code Piece}.
	 */
	public static final Point[] S_COORDS = new Point[]
		{
		new Point(4, 0),
		new Point(5, 0),
		new Point(3, 1),
		new Point(4, 1)
	};
	
	public S(Integer[][] board) throws PieceCollisionException
	{
		super(convert(S_COORDS), 4, board);
	}
}