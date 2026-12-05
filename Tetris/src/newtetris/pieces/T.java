package newtetris.pieces;

import static newtetris.util.Util.convert;

import java.awt.Point;

import newtetris.main.PieceCollisionException;

/**
 * The "T" Tetris piece
 * @author Joshua Bicknese
 */
public class T extends Piece
{
	/**
	 * The starting coordinates of this {@code Piece}.
	 */
	public static final Point[] T_COORDS = new Point[]
		{
		new Point(3, 1),
		new Point(4, 1),
		new Point(5, 1),
		new Point(4, 0)
	};
	
	public T(Integer[][] board) throws PieceCollisionException
	{
		super(convert(T_COORDS), 5, board);
	}
}