package chess.pieces;

import java.awt.Point;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import chess.main.*;

public class King extends Piece
{
	private static BufferedImage[] imgs = new BufferedImage[2];
	
	public King(String coords, String color)
	{
		this(Piece.parseCoords(coords), color);
	}
	
	public King(Point loc, String color)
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
		Point loc = getLoc();
		Point p = s.getLoc();
		if(p.equals(loc)) return false;
		
		if(p.x < 0 || p.x > 7 || p.y < 0 || p.y > 7)
		{
//			setErrorMsg("Can't move outside the board.");
			return false;
		}

		boolean adjacent = Math.hypot(loc.x - p.x, loc.y - p.y) <= Math.sqrt(2);
		if(!adjacent)
		{
//			setErrorMsg("Can't move more than one spot.");
			return false;
		}

		if(s.getPiece() != null && !ghost)
			if(s.getPiece().getColor() == this.getColor())
			{
//				setErrorMsg("Can't move to an occupied square.");
				return false;
			}

		if(!ghost)
			if(moveResultsInCheck(s, board))
			{
//				setErrorMsg("Can't move into check.");
				return false;
			}
//		setErrorMsg("It is the other color's turn.");
		return true;
	}

	//TODO check
	//TODO checkmate
	//helper method for canMoveTo
	public boolean moveResultsInCheck(Square s, Square[][] board)
	{
		ArrayList<Piece> enemies = new ArrayList<>();
		//populates the enemy ArrayList
		for(int y = 0; y < ChessBoard.BOARD_DIA; y++)
		{
			for(int x = 0; x < ChessBoard.BOARD_DIA; x++)
			{
				boolean occupied = !board[y][x].isEmpty();
				if(occupied)
				{
					boolean hostile = board[y][x].getPiece().getColor() != this.getColor();
					if(hostile)	enemies.add(board[y][x].getPiece());
				}
			}
		}
		for(Piece e: enemies)
		{
			if(e instanceof Pawn)
			{
				Point p = s.getLoc(), loc = e.getLoc();
				int d = ((Pawn) e).getYDirection();
				boolean aheadL = (p.x == loc.x - 1) && (p.y == loc.y + d);
				boolean aheadR = (p.x == loc.x + 1) && (p.y == loc.y + d);
				if(aheadL || aheadR) return true;
			}
			else if(e.canMoveTo(s, true, board)) return true;
		}
		return false;
	}

	public static void setImgs(BufferedImage[] imgs)
	{
		King.imgs = imgs;
	}
}