package twentyFortyEight;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.WindowConstants;

public final class TwentyFortyEight extends JPanel implements ActionListener
{
	public final int PANEL_SIZE;
	public final int GAP = 15;
	public static final int SLIDE_TIME = 48; 

	private int tileWidth, boardSize = 4;
	private int vx, vy;
	private Tile[][] board;
	private boolean moved = false;
	private Timer tileSlide;
	private ArrayList<Tile> animatedTiles = new ArrayList<>();
	private LinkedList<Tile[][]> history = new LinkedList<>();

	public TwentyFortyEight(int boardSize)
	{
		PANEL_SIZE = boardSize * 125;
		this.boardSize = boardSize;
		this.tileWidth = (PANEL_SIZE - (1 + boardSize) * GAP) / boardSize;
		board = new Tile[boardSize][boardSize];
		tileSlide = new Timer(5, this);
		setPreferredSize(new Dimension(PANEL_SIZE, PANEL_SIZE));
		setBackground(Colors.BACKGROUND);
		for(int y = 0; y < boardSize; y++)
			for(int x = 0; x < boardSize; x++)
				board[y][x] = new Tile(0, x*tileWidth + (x + 1)*GAP,
										  y*tileWidth + (y + 1)*GAP);
		spawnTile();
		spawnTile();
		saveHistory();
//		int x = 0, y = 0;
//		board[y][x] = new Tile(2, x*tileWidth + (x + 1)*GAP, y*tileWidth + (y + 1)*GAP);
//		x = 0; y = 7;
//		board[y][x] = new Tile(8, x*tileWidth + (x + 1)*GAP, y*tileWidth + (y + 1)*GAP);
//		x = 0; y = 6;
//		board[y][x] = new Tile(4, x*tileWidth + (x + 1)*GAP, y*tileWidth + (y + 1)*GAP);
	}

	//TODO more 2s
	//TODO animated spawning
	private void spawnTile()
	{
		Random r = new Random();
		int rand = r.nextInt(boardSize*boardSize);
		int y = rand / boardSize;
		int x = rand % boardSize;
		while(board[y][x].getN() != 0)
		{
			rand = r.nextInt(boardSize*boardSize);
			y = rand / boardSize;
			x = rand % boardSize;
		}
		int num = (new Random().nextInt(2) + 1)*2;
		board[y][x] = new Tile(num, x*tileWidth + (x + 1)*GAP,
									y*tileWidth + (y + 1)*GAP);
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		for(int y = 0; y < boardSize; y++)
		{
			for(int x = 0; x < boardSize; x++)
			{
				Tile tile = board[y][x];
				g2d.setColor(Colors.EMPTY);
				g2d.fillRect((int) tile.getX(),
							 (int) tile.getY(), tileWidth, tileWidth);
				if(tile.getN() != 0)
				{
					boolean newEqualsOld = tile.getN() == tile.getOldN();
					boolean timerRunning = tileSlide.isRunning();
					if(!tile.justMoved() || !newEqualsOld || !timerRunning)
						paintTile(g2d, tile);
				}
			}
		}
		
		for(Tile tile: animatedTiles)
			paintTile(g2d, tile);
	}
	
	//TODO shrink font size according to number of digits
	private void paintTile(Graphics2D g2d, Tile tile)
	{
		int num = tile.getOldN();
		int topX = (int) tile.getX();
		int topY = (int) tile.getY();
		g2d.setColor(Colors.getColor(num));
		g2d.fillRect(topX, topY, tileWidth, tileWidth);
		g2d.setColor((num < 5) ? Colors.DARK_TEXT : Colors.LIGHT_TEXT);
		
		g2d.setFont(new Font("Arial", Font.BOLD, 58));
//		g2d.draw(g2d.getFontMetrics().getStringBounds(""+num, g2d));
		int textX = (int) (topX + tileWidth/2 - g2d.getFontMetrics().
			getStringBounds(""+num, g2d).getWidth()/2);
		int textY = (int) (topY + tileWidth/2 + g2d.getFontMetrics().
			getStringBounds(""+num, g2d).getHeight()/2);
//		System.out.println(textX-topX);
//		System.out.println(textY-topY);
//		System.out.println();
		g2d.drawString(num + "", textX, textY);	
	}

	private Point swap(int x1, int y1, int x2, int y2)
	{
		int temp =    board[y1][x1].getN();
		int tempOld = board[y1][x1].getOldN();
		board[y1][x1].setN(   board[y2][x2].getN());
		board[y1][x1].setOldN(board[y2][x2].getOldN());
		board[y2][x2].setN(   temp);
		board[y2][x2].setOldN(tempOld);
		
		return new Point(x2, y2);
	}

	private boolean inBounds(int x, int y, int dx, int dy)
	{
		return
			x + dx < boardSize &&
			x + dx >= 0 &&
			y + dy < boardSize &&
			y + dy >= 0;
	}

	private boolean canMove(int x, int y, int dx, int dy)
	{
		return inBounds(x, y, dx, dy) && board[y + dy][x + dx].getN() == 0;
	}

	private boolean canGrow(int x, int y, int dx, int dy)
	{
		return inBounds(x, y, dx, dy) &&
			board[y][x].getN() == board[y + dy][x + dx].getN() &&
			!board[y][x].isAlreadyGrown() &&
			!board[y + dy][x + dx].isAlreadyGrown();
	}

	private Point slide(int x, int y, int dx, int dy)
	{
		Point newSpot = new Point(-1, -1);
		board[y][x].setJustMoved(false);
		if(board[y][x].getN() != 0)
		{
			while(canMove(x, y, dx, dy))
			{
				moved = true;
				board[y + dy][x + dx].setJustMoved(true);
				newSpot = swap(x, y, x + dx, y + dy);
				x += dx;
				y += dy;
			}
			if(canGrow(x, y, dx, dy))
			{
				moved = true;
				board[y][x].setN(0);
				board[y][x].setOldN(0);
				board[y + dy][x + dx].grow();
				board[y + dy][x + dx].setAlreadyGrown(true);
				board[y][x].setJustMoved(true);
				board[y + dy][x + dx].setJustMoved(true);
				newSpot = new Point(x + dx, y + dy);
			}
		}
		return newSpot;
	}

	//TODO winning/losing conditions
	private void slideAll(int vx, int vy)
	{
		stopAnimating();
		this.vx = vx;
		this.vy = vy;
		Point newSpot;
		if(vx < 0 || vy < 0)
			for(int y = 0; y < boardSize; y++)
				for(int x = 0; x < boardSize; x++)
				{
					newSpot = slide(x, y, vx, vy);
					board[y][x].setNewSpot(newSpot);
				}
		else
			for(int x = boardSize - 1; x >= 0; x--)
				for(int y = boardSize - 1; y >= 0; y--)
				{
					newSpot = slide(x, y, vx, vy);
					board[y][x].setNewSpot(newSpot);
				}
		if(moved)
			animate();
		moved = false;
		resetAlreadyGrown();		
	}

	private void saveHistory() // deep-clones the board in its current state to the history
	{
		Tile[][] boardClone = new Tile[boardSize][boardSize];
		for(int x = 0; x < boardSize; x++)
			for(int y = 0; y < boardSize; y++)
			{
				Tile t = board[y][x];
				Tile tileClone = new Tile(t.getN(), t.getX(), t.getY());
				tileClone.setOldN(t.getOldN());
				tileClone.setAlreadyGrown(t.isAlreadyGrown());
				tileClone.setJustMoved(t.justMoved());
				tileClone.setNewSpot((Point) t.getNewSpot().clone());
				tileClone.setDx(t.getDx());
				tileClone.setDy(t.getDy());
				boardClone[y][x] = tileClone;
			}
		
		history.add(boardClone);
	}
	
	private void undo()
	{
		System.out.println("undoing");
		System.out.println("history size: " + history.size());
		if(history.size() > 1)
		{
			history.removeLast();
			
//			board = history.peekLast();
			Tile[][] last = history.peekLast();
			for(int x = 0; x < boardSize; x++)
				for(int y = 0; y < boardSize; y++)
				{
					board[y][x] = last[y][x];
					board[y][x].setNewSpot(last[y][x].getNewSpot()); // only non-primitive Tile field
				}
			board = last;
		}
		repaint();
	}
	
	private void stopAnimating()
	{
		if(tileSlide.isRunning())
		{
			spawnTile();
			saveHistory();
		}
		tileSlide.stop();
		animatedTiles.clear();
		for(int x = 0; x < boardSize; x++)
			for(int y = 0; y < boardSize; y++)
			{
				board[y][x].setNewSpot(new Point(-1,-1));
				board[y][x].setDx(0);
				board[y][x].setDy(0);
				board[y][x].setOldN(board[y][x].getN());
			}
	}
	
	private void animate()
	{
		for(int x = 0; x < boardSize; x++)
			for(int y = 0; y < boardSize; y++)
			{
				Tile tile = board[y][x];
				Point newSpot = tile.getNewSpot();
				if(!newSpot.equals(new Point(-1,-1))) // if this Tile has moved
				{
					Tile newTile = board[newSpot.y][newSpot.x];
					int n = newTile.isAlreadyGrown() ? newTile.getN()/2 : newTile.getN();
					Tile toAdd = new Tile(n, tile.getX(), tile.getY());
					toAdd.setNewSpot(newSpot);
					animatedTiles.add(toAdd);
				}
			}

		for(Tile tile: animatedTiles)
		{
			Point newSpot = tile.getNewSpot();
			int x = newSpot.x*tileWidth + (newSpot.x + 1)*GAP;
			int y = newSpot.y*tileWidth + (newSpot.y + 1)*GAP;
			Point newSpotXY = new Point(x, y);

			double xSpeed = Math.abs((newSpotXY.x - tile.getX()) / SLIDE_TIME);
			double ySpeed = Math.abs((newSpotXY.y - tile.getY()) / SLIDE_TIME);
			tile.setDx(xSpeed * vx);
			tile.setDy(ySpeed * vy);
		}
		
		tileSlide.start();
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		for(Tile tile: animatedTiles)
		{
			tile.setX(tile.getX() + tile.getDx());
			tile.setY(tile.getY() + tile.getDy());
//			System.out.printf("x,y: %.1f, %.1f\n", tile.getX(), tile.getY());
		}
		Tile sentinel = animatedTiles.get(0);
		Point newSpot = sentinel.getNewSpot();
		int sNewX = newSpot.x*tileWidth + (newSpot.x + 1)*GAP;
		int sNewY = newSpot.y*tileWidth + (newSpot.y + 1)*GAP;
		
		double xTravel = Math.abs(sentinel.getX() - sNewX);
		double yTravel = Math.abs(sentinel.getY() - sNewY);
		int epsilon = tileWidth / 4;
		boolean enoughX = xTravel != 0 && xTravel < epsilon;
		boolean enoughY = yTravel != 0 && yTravel < epsilon;
		if(enoughX || enoughY)
			stopAnimating();
		
		repaint();
	}
	
	private void resetAlreadyGrown()
	{
		for(int y = 0; y < boardSize; y++)
			for(int x = 0; x < boardSize; x++)
				board[y][x].setAlreadyGrown(false);
	}

	private void printDebugInfo()
	{
		System.out.println("history: (" + history.size() + " saved)");
		for(Tile[][] oldBoard: history)
		{
			for(int y = 0; y < boardSize; y++)
			{
				for(int x = 0; x < boardSize; x++)
					System.out.printf("%4d", oldBoard[y][x].getN());
				System.out.println();
			}
			System.out.println();
		}
		
//		for(int y = 0; y < boardSize; y++)
//		{
//			for(int x = 0; x < boardSize; x++)
//				System.out.printf("%6s",board[y][x].justMoved());
//			System.out.println();
//		}
		
//		System.out.println(board[0][0].getN());
//		System.out.println(board[0][0].getOldN());
//		System.out.println();
//		System.out.println(board[1][0].getN());
//		System.out.println(board[1][0].getOldN());
//		System.out.println();
//		System.out.println(board[1][1].getN());
//		System.out.println(board[1][1].getOldN());
		
//		for(Tile tile: animatedTiles)
//		{
//			System.out.println("number: " + tile.getN());
//			System.out.println("x,y: " + tile.getX() + "," + tile.getY());
//			System.out.println("new spot: " + tile.getNewSpot());
//		}
		System.out.println();
	}
	
	public static void main(String[] args)
	{
		JFrame frame = new JFrame("2048");
		TwentyFortyEight tfe = new TwentyFortyEight(8);
		frame.add(tfe);
		frame.setResizable(false);
		frame.pack();
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.setAlwaysOnTop(true);
		frame.setVisible(true);
		frame.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyPressed(KeyEvent e)
			{
				int key = e.getKeyCode();
				if(key == KeyEvent.VK_ESCAPE)
					System.exit(0);
				if(key == KeyEvent.VK_UP)
					tfe.slideAll(0, -1);
				if(key == KeyEvent.VK_DOWN)
					tfe.slideAll(0, 1);
				if(key == KeyEvent.VK_LEFT)
					tfe.slideAll(-1, 0);
				if(key == KeyEvent.VK_RIGHT)
					tfe.slideAll(1, 0);
				if(key == KeyEvent.VK_Z && e.isControlDown())
					tfe.undo();
//				if(key == KeyEvent.VK_SPACE)
//				{
//					if(tfe.tileSlide.isRunning())
//						tfe.tileSlide.stop();
//					else
//						tfe.tileSlide.start();
//				}
				if(key == KeyEvent.VK_P)
					tfe.printDebugInfo();
			}
		});
		frame.requestFocusInWindow();
	}
}