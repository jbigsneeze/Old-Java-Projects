package chess.pieces;

import java.awt.Point;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import chess.main.*;

public abstract class Piece
{
	private Point loc;
	private Point2D.Double anim;
	private String color;
	private BufferedImage img;
	private boolean hasMoved;
	private ArrayList<Point> pos = new ArrayList<>();

	public Piece(Point loc, String color)
	{
		this.loc = loc;
		resetAnim();
		setColor(color);
		hasMoved = false;
	}

	public abstract boolean canMoveTo(Square s, boolean ghost, Square[][] board);

	public void findPossibilities(ChessBoard cb, Square[][] board)
	{
		pos.clear();
		for(int y = 0; y < ChessBoard.BOARD_DIA; y++)
		{
			for(int x = 0; x < ChessBoard.BOARD_DIA; x++)
			{
				if(canMoveTo(board[y][x], false, board))
				{
					pos.add(board[y][x].getLoc());
				}
			}
		}
		int w = cb.getWhitesTurn();
		if(this instanceof King && !hasMoved()) //castling
		{
			int bw = (int) (3.5 + 3.5 * w);
			Piece rl = board[bw][0].getPiece();
			Piece rr = board[bw][7].getPiece();
			boolean rookLReady = rl instanceof Rook && !rl.hasMoved();
			boolean rookRReady = rr instanceof Rook && !rr.hasMoved();
			boolean checkL1 = ((King) this).moveResultsInCheck(board[bw][3], board);
			boolean checkL2 = ((King) this).moveResultsInCheck(board[bw][2], board);
			boolean checkR1 = ((King) this).moveResultsInCheck(board[bw][5], board);
			boolean checkR2 = ((King) this).moveResultsInCheck(board[bw][6], board);
			boolean clearL1 = board[bw][3].getPiece() == null;
			boolean clearL2 = board[bw][2].getPiece() == null;
			boolean clearL3 = board[bw][1].getPiece() == null;
			boolean clearR1 = board[bw][5].getPiece() == null;
			boolean clearR2 = board[bw][6].getPiece() == null;
			boolean clearL = clearL1 && clearL2 && clearL3;
			boolean clearR = clearR1 && clearR2;
			if(rookLReady && clearL && !checkL1 && !checkL2)
				pos.add(new Point(2, bw));
			if(rookRReady && clearR && !checkR1 && !checkR2)
				pos.add(new Point(6, bw));
		}
		else if(this instanceof Pawn) //en passant
		{
			int bw1 = (int) (3.5 - 2.5 * w);
			int bw2 = (int) (3.5 - 1.5 * w);
			int bw3 = (int) (3.5 - 0.5 * w);
			Point p = getLoc();
			Point p1 = cb.getLastMove()[0];
			Point p2 = cb.getLastMove()[1];
			boolean goodStart = p1.y == bw1;
			boolean goodEnd = p2.y == bw3;
			boolean pawnL = false, pawnR = false;
			if(p.x != 0)
			{
				Piece pl = board[p.y][p.x - 1].getPiece();
				boolean nextTo = p.x - p2.x == 1;
				boolean enemy = false;
				if(pl != null) enemy = !pl.getColor().equals(this.getColor());
				pawnL = pl instanceof Pawn && nextTo && enemy;
			}
			if(p.x != 7)
			{
				Piece pr = board[p.y][p.x + 1].getPiece();
				boolean nextTo = p.x - p2.x == -1;
				boolean enemy = false;
				if(pr != null) enemy = !pr.getColor().equals(this.getColor());
				pawnR = pr instanceof Pawn && nextTo && enemy;
			}
			if(goodStart && goodEnd && pawnL)
				pos.add(new Point(p.x - 1, bw2));
			else if(goodStart && goodEnd && pawnR)
				pos.add(new Point(p.x + 1, bw2));
		}
	}

	public static Point parseCoords(String coords)
	{
		boolean rightLength = coords.length() == 2;
		boolean firstIsLetter = Character.isLetter(coords.charAt(0));
		boolean secondIsNumber = Character.isDigit(coords.charAt(1));
		if(!rightLength || !firstIsLetter || !secondIsNumber)
			throw new IllegalArgumentException("bad String argument");

		int x = coords.charAt(0) - 97;
		int y = 8 - (coords.charAt(1) - 48);
		if(x<0 || y<0 || x>7 || y>7)
			throw new IllegalArgumentException("coordinate argument out of range");

		return new Point(x, y);
	}

	public Point getLoc()
	{
		return loc;
	}

	public void setLoc(Point p)
	{
		loc = p;
	}

	public String getColor()
	{
		return color;
	}

	public void setColor(String color)
	{
		if(!color.equals("White") && !color.equals("Black"))
			throw new IllegalArgumentException("color must be black or white");
		this.color = color;
	}

	public BufferedImage getImg()
	{
		return img;
	}

	public void setImg(BufferedImage img)
	{
		this.img = img;
	}

	public boolean hasMoved()
	{
		return hasMoved;
	}

	public void moved()
	{
		hasMoved = true;
	}

	public void resetAnim()
	{
		int d = ChessBoard.PANEL_DIA / ChessBoard.BOARD_DIA;
		setAnim(loc.x * d, loc.y * d);
	}

	public void setAnim(double x, double y)
	{
		this.anim = new Point2D.Double(x, y);
	}

	public Point2D.Double getAnim()
	{
		return anim;
	}

	public ArrayList<Point> getPossibilities()
	{
		return pos;
	}
}