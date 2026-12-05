package newtetris.pieces;

import static newtetris.util.Util.convert;

import java.awt.Point;

import newtetris.main.PieceCollisionException;

/**
 * The "Z" Tetris piece
 * @author Joshua Bicknese
 */
public class Z extends Piece
{
	/**
	 * The starting coordinates of this {@code Piece}.
	 */
	public static final Point[] Z_COORDS = new Point[]
		{
		new Point(3, 0),
		new Point(4, 0),
		new Point(4, 1),
		new Point(5, 1)
	};
	
	public Z(Integer[][] board) throws PieceCollisionException
	{
		super(convert(Z_COORDS), 6, board);
	}
}