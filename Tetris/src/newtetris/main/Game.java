package newtetris.main;

import static newtetris.util.Util.convert;
import static newtetris.util.Util.getPieceFromID;

import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.Timer;

import newtetris.pieces.Piece;

/**
 * The main class for Tetris. This handles the logic behind the game.
 * @author Joshua Bicknese
 */
public class Game
{
	/**
	 * Indicates that a square has nothing in it.
	 */
	public static final int EMPTY = 0;
	/**
	 * Indicates that this square is part of a falling {@code Piece}.
	 */
	public static final int FALLING = 1;
	/**
	 * Indicates that this square is part of a {@code Piece} that has landed.
	 */
	public static final int LANDED = 2;
	private boolean alive;
	private Integer[][] board = new Integer[20][10];
	private UI ui;
	private Piece currentPiece;
	private ArrayList<Piece> pieces = new ArrayList<>();
	private Timer timer;
	private int delay, next = new Random().nextInt(7);

	/**
	 * Constructs the game.
	 */
	public Game()
	{
		for(int r = 0; r < 20; r++)
			for(int c = 0; c < 10; c++)
				board[r][c] = new Integer(EMPTY);
		delay = 750;
		timer = new Timer(delay, new ActionListener()
		{
			//FIXME timing
			@Override
			public void actionPerformed(ActionEvent e)
			{
				currentPiece.fall(board);
				if(currentPiece.isLanded())
				{ 
					clearFullRows();
					try
					{
						nextPiece(false);
					} catch (PieceCollisionException e1)
					{
						end();
					}
					
				}
				refresh(true);
			}
		});
		timer.setInitialDelay(delay / 2);
		alive = true;
		ui = new UI(this);
		try {
			nextPiece(false);
		} catch (PieceCollisionException e1) {}
		refresh(true);
	}

	/**
	 * Randomly chooses the next Tetris {@code Piece}.
	 * @param cruel - whether to increase the odds of getting a {@code S} or {@code Z}
	 * and decrease the odds of getting a {@code I}
	 * @throws PieceCollisionException 
	 */
	private void nextPiece(boolean cruel) throws PieceCollisionException
	{
		//TODO cruel
		
		Piece p = null;
			Class<?> pclass = getPieceFromID(next);
			try
			{
				Constructor<?> pconst = pclass.getDeclaredConstructor(Integer[][].class);
				p = (Piece) pconst.newInstance((Object) board);
			}
			catch(InstantiationException | IllegalAccessException
			    | IllegalArgumentException | NoSuchMethodException
			    | SecurityException e) {e.printStackTrace();}
			catch(InvocationTargetException e) {throw new PieceCollisionException();}
		
		pieces.add(p);

		currentPiece = pieces.get(pieces.size() - 1);

		next = new Random().nextInt(7);
		ui.setNextPiece(next);
	}

	/**
	 * Updates the status array and repaints.
	 * @param updateShadow whether to update the shadow of the current piece
	 */
	private void refresh(boolean updateShadow)
	{
		for(int r = 0; r < 20; r++)
			for(int c = 0; c < 10; c++)
				board[r][c] = new Integer(EMPTY);
		for(Piece piece: pieces)
			for(Point p: piece.getSquares())
				if(p != null)
					if(piece.isLanded())
						board[p.y][p.x] += LANDED;
					else
						board[p.y][p.x] += FALLING;

		if(updateShadow)
		{
			Piece shadow = null;
			try {
				shadow = new Piece(convert(currentPiece.getSquares()),
					currentPiece.id, null) {};
			} catch (PieceCollisionException e) {}
			shadow.drop(board);
			ui.updateShadow(shadow);
		}
		ui.repaint();
	}

	/**
	 * Clears rows that have squares all across them.
	 */
	private void clearFullRows()
	{
		boolean deleteThisRow;
		for(int r = 0; r < 20; r++)
		{
			deleteThisRow = true;
			for(int c = 0; c < 10; c++)
				if(board[r][c] != LANDED)
					deleteThisRow = false;
			if(deleteThisRow)
			{
				for(Piece p: pieces)
					p.erase(r);
				
				refresh(false);
				//move down
				for(Piece pc: pieces)
					for(Point pt: pc.getSquares())
						if(pt != null && pt.y < r)
							pt.y++;
			}
		}
		for(int i = 0; i < pieces.size(); i++)
		{
			Piece p = pieces.get(i);
			if(p.isErased())
				pieces.remove(p);
		}
	}
	
	/**
	 * Called when the stack of {@code Piece}s reaches the top of the canvas.
	 */
	private void end()
	{
		timer.stop();
		System.out.println("He's dead, Jim!");
	}

	/**
	 * @return the Tetris pieces
	 */
	ArrayList<Piece> getPieces()
	{
		return pieces;
	}

	/**
	 * Handles keyboard input.
	 * @author Joshua Bicknese
	 */
	class InputListener extends KeyAdapter
	{	
		@Override
		public void keyPressed(KeyEvent e)
		{
			int code = e.getKeyCode();
			boolean paused = !timer.isRunning();
			if(code == KeyEvent.VK_ESCAPE)
				System.exit(0);
			if(code == KeyEvent.VK_P)
				if(alive && paused)
					timer.start();
				else
					timer.stop();
			if(code == KeyEvent.VK_UP && !paused)//TODO hold
				System.out.println("hold" );
			if(code == KeyEvent.VK_DOWN && !paused)
				currentPiece.fall(board );
			if(code == KeyEvent.VK_LEFT && !paused)
				currentPiece.move(board, -1, false);
			if(code == KeyEvent.VK_RIGHT && !paused)
				currentPiece.move(board, 1, false);
			if(code == KeyEvent.VK_SPACE && !paused)
			{
				currentPiece.drop(board);
				timer.restart();
			}
			if(code == KeyEvent.VK_Z && !paused )
				currentPiece.rotate(board, 1);
			if(code == KeyEvent.VK_X && !paused )
				currentPiece.rotate(board, -1);
			if(code == KeyEvent.VK_I)
				printDebugInfo();

			refresh(true);
		}
	}

	/**
	 * For debugging.
	 */
	public void printDebugInfo()
	{
		for(int y = 0; y < 20; y++)
		{
			for(int x = 0; x < 10; x++)
				System.out.print(board[y][x] + " ");
			System.out.println();
		}
		System.out.println(pieces.size());
		
		System.out.println();
	}

	/**
	 * The entry point into {@code Tetris}; a {@code Game} is created and started.
	 */
	public static void main(String[] args)
	{
		Game g = new Game();
		g.timer.start();
	}
}