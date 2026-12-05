package chess.pieces;

import java.awt.Point;
import java.awt.image.BufferedImage;

import chess.main.Square;

public class Rook extends Piece
{
	private static BufferedImage[] imgs = new BufferedImage[2];

	public Rook(String coords, String color)
	{
		this(Piece.parseCoords(coords), color);
	}

	public Rook(Point loc, String color)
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
		if(p.x != loc.x && p.y != loc.y)
		{
//			setErrorMsg("Can only move in a straight line.");
			return false;
		}
		if(pieceInTheWay(p, board, ghost))
		{
//			setErrorMsg("There's a piece in the way.");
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
	
	//determines whether there is a Piece on a Square between this one and the destination
	private boolean pieceInTheWay(Point p, Square[][] board, boolean ghost)
	{
		Point loc = getLoc();
		int xMult = 0, yMult = 0;
		if(loc.x > p.x)
		{
			xMult = -1;
			yMult = 0;
		}
		if(loc.x < p.x)
		{
			xMult = 1;
			yMult = 0;
		}
		if(loc.y > p.y)
		{
			xMult = 0;
			yMult = -1;
		}
		if(loc.y < p.y)
		{
			xMult = 0;
			yMult = 1;
		}
		for(int i = 1; i < Math.hypot(loc.x - p.x, loc.y - p.y); i++)
		{
			int x = loc.x + i*xMult;
			int y = loc.y + i*yMult;
			Square s = board[y][x];
			if(!s.isEmpty() && !((s.getPiece() instanceof King) && ghost))
				return true;
		}
		return false;
	}

	public static void setImgs(BufferedImage[] imgs)
	{
		Rook.imgs = imgs;
	}
}
