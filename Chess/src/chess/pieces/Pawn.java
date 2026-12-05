package chess.pieces;

import java.awt.Point;
import java.awt.image.BufferedImage;

import chess.main.Square;

public class Pawn extends Piece
{
	private int yDirection;
	private static BufferedImage[] imgs = new BufferedImage[2];

	public Pawn(String coords, String color)
	{
		this(Piece.parseCoords(coords), color);
	}

	public Pawn(Point loc, String color)
	{
		super(loc, color);
		int y = getLoc().y;
		if(y != 1 && y != 6)
			moved();
		if(color.equals("White"))
		{
			yDirection = -1;
			setImg(imgs[1]);
		}
		else //color == Color.BLACK)
		{
			yDirection = 1;
			setImg(imgs[0]);
		}
	}

	@Override
	public boolean canMoveTo(Square s, boolean ghost, Square[][] board)
	{
		Point loc = getLoc();
		Point p = s.getLoc();
		if(p.equals(loc)) return false;
		if(p.x < 0 || p.y < 0 || p.x > 7 || p.y > 7) return false;
		boolean ahead1 = (p.x == loc.x)     && (p.y == loc.y + yDirection);
		boolean ahead2 = (p.x == loc.x)     && (p.y == loc.y + yDirection*2);
		boolean aheadL = (p.x == loc.x - 1) && (p.y == loc.y + yDirection);
		boolean aheadR = (p.x == loc.x + 1) && (p.y == loc.y + yDirection);
		boolean destinationIsEmpty = s.isEmpty() || ghost;
		boolean ahead1IsEmpty = board[loc.y + yDirection][loc.x].isEmpty();
		boolean sameColor = true;
		if(!destinationIsEmpty)
			sameColor = s.getPiece().getColor() == this.getColor();
		if(ahead1 && destinationIsEmpty)
			return true;
		if(ahead2 && destinationIsEmpty && ahead1IsEmpty && !hasMoved())
			return true;
		if((aheadL || aheadR) && !sameColor)
			return true;

		return false;
	}

	public int getYDirection()
	{
		return yDirection;
	}

	public static void setImgs(BufferedImage[] imgs)
	{
		Pawn.imgs = imgs;
	}
}