package chess.pieces;

import java.awt.Point;
import java.awt.image.BufferedImage;

import chess.main.Square;

public class Knight extends Piece
{
	private static BufferedImage[] imgs = new BufferedImage[2];
	
	public Knight(String coords, String color)
	{
		this(Piece.parseCoords(coords), color);
	}
	
	public Knight(Point loc, String color)
	{
		super(loc, color);
		if(color.equals("Black"))
			setImg(imgs[0]);
		else // color == Color.WHITE
			setImg(imgs[1]);
	}

	@Override
	public boolean canMoveTo(Square s, boolean ghost, Square[][] board)
	{
		Point loc = this.getLoc();
		Point p = s.getLoc();
		if(p.equals(loc)) return false;
		
		if(p.x < 0 || p.x > 7 || p.y < 0 || p.y > 7)
		{
//			setErrorMsg("Can't move outside the board.");
			return false;
		}

		if(Math.hypot(loc.x - p.x, loc.y - p.y) != Math.sqrt(5))
		{
//			setErrorMsg("Knights can only move like an 'L'.");
			return false;
		}
		if(s.getPiece() != null && !ghost)
		{
			if(s.getPiece().getColor() == this.getColor())
			{
//				setErrorMsg("Can't move to an occupied square.");
				return false;
			}
		}

		return true;
	}
	
	public static void setImgs(BufferedImage[] imgs)
	{
		Knight.imgs = imgs;
	}
}