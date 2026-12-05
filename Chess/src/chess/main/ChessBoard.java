package chess.main;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.WindowConstants;

import chess.pieces.Bishop;
import chess.pieces.King;
import chess.pieces.Knight;
import chess.pieces.Pawn;
import chess.pieces.Piece;
import chess.pieces.Queen;
import chess.pieces.Rook;

public class ChessBoard extends JPanel
{
	public static final int PANEL_DIA = 600; //divisible by 8
	public static final int BOARD_DIA = 8;
	private Square[][] board = new Square[BOARD_DIA][BOARD_DIA];
	private BufferedImage[] pcImages, miscImages;
	private Point sel;
	private int whitesTurn = 1;
	private Point[] lastMove = {new Point(-1, -1), new Point(-1, -1)};

	public ChessBoard()
	{
		for(int y = 0; y < BOARD_DIA; y++)
		{
			for(int x = 0; x < BOARD_DIA; x++)
			{
				board[y][x] = new Square(x, y);
			}
		}
		//for eclipse
		try
		{
			pcImages = readImages("bin/images/pieces");
			miscImages = readImages("bin/images/misc");
		}
		//for exported jar
		catch(FileNotFoundException e)
		{
			try
			{
				pcImages = readImages("Chess/images/pieces");
				miscImages = readImages("Chess/images/misc");
			}
			catch(FileNotFoundException e1)
			{
				Toolkit.getDefaultToolkit().beep();
				e1.printStackTrace();
				System.exit(1);
			}
		}
		Bishop.setImgs(new BufferedImage[] {pcImages[0], pcImages[6]});
		King.setImgs(  new BufferedImage[] {pcImages[1], pcImages[7]});
		Knight.setImgs(new BufferedImage[] {pcImages[2], pcImages[8]});
		Pawn.setImgs(  new BufferedImage[] {pcImages[3], pcImages[9]});
		Queen.setImgs( new BufferedImage[] {pcImages[4], pcImages[10]});
		Rook.setImgs(  new BufferedImage[] {pcImages[5], pcImages[11]});
		setUpPieces();
		setPreferredSize(new Dimension(PANEL_DIA, PANEL_DIA));
	}

	//assigns Pieces to to Squares on the board
	private void setUpPieces()
	{
		setPiece(new Pawn("a2", "White"));
		setPiece(new Pawn("b2", "White"));
		setPiece(new Pawn("c2", "White"));
		setPiece(new Pawn("d2", "White"));
		setPiece(new Pawn("e2", "White"));
		setPiece(new Pawn("f2", "White"));
		setPiece(new Pawn("g2", "White"));
		setPiece(new Pawn("h2", "White"));
		setPiece(new Knight("b1", "White"));
		setPiece(new Knight("g1", "White"));
		setPiece(new Bishop("c1", "White"));
		setPiece(new Bishop("f1", "White"));
		setPiece(new Rook("a1", "White"));
		setPiece(new Rook("h1", "White"));
		setPiece(new Queen("d1", "White"));
		setPiece(new King("e1", "White"));

		setPiece(new Pawn("a7", "Black"));
		setPiece(new Pawn("b7", "Black"));
		setPiece(new Pawn("c7", "Black"));
		setPiece(new Pawn("d7", "Black"));
		setPiece(new Pawn("e7", "Black"));
		setPiece(new Pawn("f7", "Black"));
		setPiece(new Pawn("g7", "Black"));
		setPiece(new Pawn("h7", "Black"));
		setPiece(new Knight("b8", "Black"));
		setPiece(new Knight("g8", "Black"));
		setPiece(new Bishop("c8", "Black"));
		setPiece(new Bishop("f8", "Black"));
		setPiece(new Rook("a8", "Black"));
		setPiece(new Rook("h8", "Black"));
		setPiece(new Queen("d8", "Black"));
		setPiece(new King("e8", "Black"));
	}

	//helper method for setUpPieces
	private void setPiece(Piece p)
	{
		int x = p.getLoc().x;
		int y = p.getLoc().y;
		board[y][x].setPiece(p);
	}

	//helper method for the constructor
	private static BufferedImage[] readImages(String folderPath) throws FileNotFoundException
	{
		File imgFolder = new File(folderPath);
		if(!imgFolder.exists())
			throw new FileNotFoundException(folderPath + " does not exist");
		File[] imagesFiles = imgFolder.listFiles();

		ArrayList<BufferedImage> images = new ArrayList<>();
		for(File img: imagesFiles)
		{
			try
			{
				images.add(ImageIO.read(img));
			}
			catch(IOException e)
			{
				System.out.println("trouble reading image: " + img.getPath());
				e.printStackTrace();
			}
		}
		return images.toArray(new BufferedImage[] {});
	}

	public int getWhitesTurn()
	{
		return whitesTurn;
	}

	public Point[] getLastMove()
	{
		return lastMove;
	}

	//moves a piece from one Square to another
	private void move(Point p1, Point p2)
	{
		Piece p = board[p1.y][p1.x].getPiece();
		if(p == null)
			throw new IllegalArgumentException("Can't move a piece from this Square!");
		boolean wTurn = whitesTurn == 1 && p.getColor().equals("White");
		boolean bTurn = whitesTurn == -1 && p.getColor().equals("Black");
		if(p.getPossibilities().contains(p2) && (wTurn || bTurn))
		{
			int bw = (int) (3.5 + 3.5 * whitesTurn);
			final Animator anim = new Animator(p1, p2);
			if(p instanceof King && Math.abs(p1.x - p2.x) == 2) //castling
			{
				int lr = (int) (3.5 + 3.5 * ((p2.x - p1.x) / 2));
				new Animator(new Point(lr, bw), new Point((p1.x + p2.x)/2, bw)).start();
				anim.start();
			}
			else if(p instanceof Pawn && Math.abs(bw - p2.y) == 7) //pawn promotion
				new PromotionDialog().displayDialog(anim);
			//			else if(new Boolean(false)) //en passant FIXME
			//			{
			//				
			//			}
			else anim.start();
			whitesTurn = -whitesTurn;
			p.moved();
			lastMove[0] = p1;
			lastMove[1] = p2;
		}
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		g.drawImage(miscImages[0], 0, 0, PANEL_DIA, PANEL_DIA, null);
		int d = PANEL_DIA / BOARD_DIA;
		for(int y = 0; y < BOARD_DIA; y++)
		{
			for(int x = 0; x < BOARD_DIA; x++)
			{
				Square s = board[y][x];
				if(!s.isEmpty())
				{
					Piece p = s.getPiece();
					int xa = (int) Math.round(p.getAnim().x);
					int ya = (int) Math.round(p.getAnim().y);
					g.drawImage(p.getImg(), xa, ya, d, d, null);
				}
			}
		}
		if(sel != null)
		{
			g.drawImage(miscImages[2], sel.x*d, sel.y*d, d, d, null);
			for(Point p: board[sel.y][sel.x].getPiece().getPossibilities())
			{
				g.drawImage(miscImages[1], p.x * d, p.y * d, d, d, null);
			}
		}
	}

	//selects a Piece on the board
	protected void click(Point p)
	{
		if(sel != null)
		{
			move(sel, p);
			sel = null;
		}
		else if(!board[p.y][p.x].isEmpty())
		{
			sel = p;
			board[p.y][p.x].getPiece().findPossibilities(this, board);
		}
		repaint();
	}

	//animates the movement of Pieces on the board; stops the animation at the proper time
	private class Animator implements ActionListener
	{
		public static final int INCREMENT_DIVISOR = 100;
		private Point p1, p2;
		private double theta, dx, dy, ds, sum, d;
		private Timer t = new Timer(5, this);
		private String special = null;

		private Animator(Point p1, Point p2)
		{
			this.p1 = p1;
			this.p2 = p2;
			theta = Math.atan2(p2.y - p1.y, p2.x - p1.x);
			d = Math.hypot(p2.y - p1.y, p2.x - p1.x) * (PANEL_DIA / BOARD_DIA);
			ds = d / INCREMENT_DIVISOR;
			dx = ds * Math.cos(theta);
			dy = ds * Math.sin(theta);
		}

		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(e.getActionCommand() != null)
				special = e.getActionCommand();
			Piece p = board[p1.y][p1.x].getPiece();
			Point2D.Double a = p.getAnim();
			p.setAnim(a.x + dx, a.y + dy);
			sum += ds;
			if(sum >= d) stop();
			repaint();
		}

		protected void start()
		{
			t.start();
		}

		private void stop()
		{
			t.stop();
			Piece p = board[p1.y][p1.x].getPiece();
			p.setLoc(p2);
			p.resetAnim();
			if(special != null)
			{
				if(special.equals("queen"))
					board[p2.y][p2.x].setPiece(new Queen(p2, p.getColor()));
				else if(special.equals("rook"))
					board[p2.y][p2.x].setPiece(new Rook(p2, p.getColor()));
				else if(special.equals("bishop"))
					board[p2.y][p2.x].setPiece(new Bishop(p2, p.getColor()));
				else if(special.equals("knight"))
					board[p2.y][p2.x].setPiece(new Knight(p2, p.getColor()));
			}
			else board[p2.y][p2.x].setPiece(p);
			board[p1.y][p1.x].setPiece(null);
			special = null;
			sum = 0;
		}
	}

	//the dialog box for pawn promotion
	private class PromotionDialog
	{
		private void displayDialog(final Animator anim)
		{
			final JFrame f = new JFrame("Pawn Promotion");
			ActionListener al = new ActionListener()
			{
				@Override
				public void actionPerformed(ActionEvent arg0)
				{
					f.dispose();
					anim.start();
				}
			};
			JButton q = new JButton("Queen");
			JButton r = new JButton("Rook");
			JButton b = new JButton("Bishop");
			JButton k = new JButton("Knight");
			q.setActionCommand("queen");
			r.setActionCommand("rook");
			b.setActionCommand("bishop");
			k.setActionCommand("knight");
			q.addActionListener(anim);
			r.addActionListener(anim);
			b.addActionListener(anim);
			k.addActionListener(anim);
			q.addActionListener(al);
			r.addActionListener(al);
			b.addActionListener(al);
			k.addActionListener(al);
			JPanel buttons = new JPanel();
			buttons.setLayout(new GridLayout(2, 2, 5, 5));
			buttons.add(q);
			buttons.add(r);
			buttons.add(b);
			buttons.add(k);
			JPanel text = new JPanel();
			text.setLayout(new GridLayout(2, 1));
			text.add(new JLabel("You can promote your pawn!"));
			text.add(new JLabel("To which piece do you want to promote your pawn?"));
			JPanel jp = new JPanel();
			jp.setLayout(new GridLayout(2, 1));
			jp.add(text);
			jp.add(buttons);
			f.setLayout(new FlowLayout(FlowLayout.CENTER));
			f.add(jp);
			f.setResizable(false);
			f.pack();
			f.setLocationRelativeTo(null);
			f.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
			f.setVisible(true);
		}
	}
}