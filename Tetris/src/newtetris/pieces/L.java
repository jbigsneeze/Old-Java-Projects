package newtetris.pieces;

import static newtetris.util.Util.convert;

import java.awt.Point;

import newtetris.main.PieceCollisionException;

/**
 * The "L" Tetris piece
 * @author Joshua Bicknese
 */
public class L extends Piece
{
	/**
	 * The starting coordinates of this {@code Piece}.
	 */
	public static final Point[] L_COORDS = new Point[]
		{
			new Point(3, 1),
			new Point(4, 1),
			new Point(5, 1),
			new Point(5, 0)
		};

	public L(Integer[][] board) throws PieceCollisionException
	{
		super(convert(L_COORDS), 2, board);
	}
}