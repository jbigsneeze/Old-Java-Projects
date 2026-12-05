package newtetris.pieces;

import static newtetris.util.Util.convert;

import java.awt.Point;

import newtetris.main.PieceCollisionException;

/**
 * The "J" Tetris piece
 * @author Joshua Bicknese
 */
public class J extends Piece
{
	/**
	 * The starting coordinates of this {@code Piece}.
	 */
	public static final Point[] J_COORDS = new Point[]
		{
		new Point(3, 1),
		new Point(4, 1),
		new Point(5, 1),
		new Point(3, 0)
	};
	
	public J(Integer[][] board) throws PieceCollisionException
	{
		super(convert(J_COORDS), 1, board);
	}
}