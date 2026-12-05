package newtetris.pieces;

import static newtetris.util.Util.convert;

import java.awt.Point;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Arrays;

import newtetris.main.Game;
import newtetris.main.PieceCollisionException;

/**
 * Objects of this class represent a Tetris tetromino (S, Z, J, L, T, straight, box).
 * @author Joshua Bicknese
 */
public abstract class Piece
{
	private Point[] squares;
	private boolean landed = false;
	private Point2D.Double center = new Point2D.Double(4, 1);
	public final int id;

	/**
	 * Constucts a {@code Piece} object with the given parameters.
	 * @param squares - the coordinates of this {@code Piece}'s squares
	 * @param id - the ranking of this {@code Piece} alphabetically
	 * @throws PieceCollisionException 
	 */
	public Piece(Point[] squares, int id, Integer[][] board) throws PieceCollisionException
	{
		this.squares = squares;
		this.id = id;
		if(board == null)
			return;
		
		for(Point pt: squares)
		{
			if(board[pt.y][pt.x] == Game.LANDED)
				throw new PieceCollisionException();
		}
	}

	/**
	 * Simulates gravity; if the check for falling succeeds the
	 * y-coordinates of this {@code Piece}'s squares will be incremented by 1.
	 * @param board - the statuses of all the Tetris squares
	 */
	public void fall(Integer[][] board)
	{
		for(Point p: squares)
		{
			boolean atBottom = p.y == 19;
			boolean bumps = false;
			if(!atBottom) // avoid an ArrayIndexOutOfBoundsException
				bumps = board[p.y + 1][p.x] == Game.LANDED;
			if(atBottom || bumps)
			{
				//TODO shuffle period
				landed = true;
				return;
			}
		}
		for(Point p: squares)
			p.y++;
		center.y++;
	}
	
	/**
	 * Drops this {@code Piece} as far as it can go downward.
	 * @param board - the statuses of all the Tetris squares
	 */
	public void drop(Integer[][] board)
	{
		while(!landed)
			fall(board);
	}
	
	/**
	 * Moves this {@code Piece} left or right if the collision check succeeds.
	 * @param board - the statuses of all the Tetris squares
	 * @param dir - the direction to move: + for right and - for left
	 * @param ghost - whether collision should be considered
	 */
	public void move(Integer[][] board, int dir, boolean ghost)
	{
		if(landed) return;
		for(Point p: squares)
		{
			boolean atEdge = p.x + dir < 0 || p.x + dir > 9;
			boolean bumps = false;
			if(!atEdge)
				bumps = board[p.y][p.x + dir] == Game.LANDED;
			if((atEdge || bumps) && !ghost)
				return;
		}
		for(Point p: squares)
			p.x += dir;
		center.x += dir;
	}
	
	/**
	 * Helper method for rotate(). This method does not take boundary collisions into account.
	 * @param board - the statuses of all the Tetris squares
	 * @param dirX - the direction in x to move: + for right and - for left
	 * @param dirY - the direction in y to move: + for down and - for up
	 * @return whether this {@code Piece} can move to the specified location
	 */
	private boolean canMove(Integer[][] board, int dirX, int dirY)
	{
		for(Point p: squares)
			try
			{
				if(board[p.y + dirY][p.x + dirX] == Game.LANDED)
					return false;
			}
			catch(ArrayIndexOutOfBoundsException e) {}
		return true;
	}

	/**
	 * Rotates this {@code Piece} if the check for rotation succeeds.
	 * @param board - the statuses of all the Tetris squares
	 * @param dir - the direction to rotate: + for ccw and - for cw
	 */
	public void rotate(Integer[][] board, int dir)
	{
		if(landed) return;
		
		//AffineTransform assumes a right-handed coordinate system but we are
		//using a left-handed one (+y pointing downwards) so we invert dir
		AffineTransform transform = 
			AffineTransform.getQuadrantRotateInstance(-dir, center.x, center.y);
		
		//uses a rotated copy of squares to check for collisions
		Point2D[] temp = new Point2D[4];
		transform.transform(squares, 0, temp, 0, 4);
		Point[] check = convert(temp);
		for(Point p: check)
		{
			int x = (int) p.getX();
			int y = (int) p.getY();
			//avoid an ArrayIndexOutOfBoundsException
			if(x >= 0 && x <= 9 && y >= 0 && y <= 19)
				if(board[y][x] == Game.LANDED)
					return;
		}
		
		//manipulates a clone of this Piece and then checks for a collision
		//that results from a wall, ceiling, or floor kick
		Piece checkPiece = null;
		try {
			checkPiece = new Piece(check, -1, null) {};
		} catch (PieceCollisionException e) {}
		checkPiece.setCenter(center.x, center.y);
		boolean ok = true;
		for(Point p1: check)
		{
			if(p1.x > 9)
				while(checkPiece.center.x > 8 && checkPiece.canMove(board, -1, 0))
					checkPiece.move(board, -1, true);
			else if(p1.x < 0)
				while(checkPiece.center.x < 1 && checkPiece.canMove(board, 1, 0))
					checkPiece.move(board, 1, true);
			else if(p1.y < 0)
				while(checkPiece.center.y < 1 && checkPiece.canMove(board, 0, 1))
					checkPiece.fall(board);
			else if(p1.y > 19)
				while(checkPiece.center.y > 18 && checkPiece.canMove(board, 0, -1))
				{
					for(Point p2: check)
						p2.y--;
					checkPiece.center.y--;
				}
			if(p1.x < 0 || p1.x > 9 || p1.y < 0 || p1.y > 19)
				ok = false;
		}

		if(ok)
		{
			for(int i = 0; i < squares.length; i++)
			{
				squares[i].x = (int) check[i].getX();
				squares[i].y = (int) check[i].getY();
			}
			center = checkPiece.center;
		}
	}
	
	/**
	 * Erases the squares of this {@code Piece} at the specified row.
	 * @param row - the y coordinate of the row
	 */
	public void erase(int row)
	{
		for(int i = 0; i < 4; i++)
			if(squares[i] != null && squares[i].y == row)
				squares[i] = null;
	}
	
	/**
	 * @return whether all the squares of this {@code Piece} have been erased
	 */
	public boolean isErased()
	{
		for(Point p: squares)
			if(p != null)
				return false;
		return true;
	}

	/**
	 * @return the coordinates of this {@code Piece}'s squares
	 */
	public Point[] getSquares()
	{
		return squares;
	}

	/**
	 * @return whether this {@code Piece} has landed, either
	 * on the ground or on another {@code Piece}.
	 */
	public boolean isLanded()
	{
		return landed;
	}
	
	/**
	 * @param landed - the new state of this {@code Piece}
	 */
	public void setLanded(boolean landed)
	{
		this.landed = landed;
	}

	/**
	 * Sets this {@code Piece}'s center of rotation to the given coordinates.
	 * The package access of this method insures that the center will always
	 * correspond to this {@code Piece}'s location.
	 * @param x - the x coordinate
	 * @param y - the y coordinate
	 */
	void setCenter(double x, double y)
	{
		center = new Point2D.Double(x, y);
	}
	
	/**
	 * @return a copy of this {@code Piece}'s center of rotation.
	 */
	public Point2D getCenter()
	{
		return (Point2D) center.clone();
	}

	/**
	 * @return a {@code String} representation of this {@code Piece}.
	 */
	@Override
	public String toString()
	{
		return "Piece [squares=" + Arrays.toString(squares) + "]";
	}
}