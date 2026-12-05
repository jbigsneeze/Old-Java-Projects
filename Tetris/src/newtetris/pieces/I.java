package newtetris.pieces;

import static newtetris.util.Util.convert;

import java.awt.Point;

import newtetris.main.PieceCollisionException;

/**
 * The coveted straight Tetris piece.
 * @author Joshua Bicknese
 */
public class I extends Piece
{
	/**
	 * The starting coordinates of this {@code Piece}.
	 */
	public static final Point[] I_COORDS = new Point[]
		{
		new Point(3, 0),
		new Point(4, 0),
		new Point(5, 0),
		new Point(6, 0)
	};
	
	public I(Integer[][] board) throws PieceCollisionException
	{
		super(convert(I_COORDS), 0, board);
		setCenter(4.5, 0.5);
	}
}