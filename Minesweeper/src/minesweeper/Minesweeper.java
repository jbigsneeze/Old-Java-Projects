package minesweeper;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Minesweeper extends JPanel
{
	private int rows;
	private int cols;
	private int buttonSize;
	private int numberOfMines, remaining;
	private int seed;
	private Cell[][] field;
	private JLabel mines;
	private final BufferedImage[] images;

	//constructs a Minesweeper
	public Minesweeper(int numRows, int numCols, int numberOfMines)
	{
		if(numberOfMines > numRows * numCols)
		{
			throw new IllegalArgumentException("Not enough space for the given number of mines");
		}
		rows = numRows;
		cols = numCols;
		this.numberOfMines = numberOfMines;
		remaining = numberOfMines;
		mines = new JLabel("Mines remaining: " + remaining);

		images = readImages();
		buttonSize = 39;
		field = new Cell[rows][cols];
		for(int r = 0; r < rows; r++)
		{
			for(int c = 0; c < cols; c++)
			{
				field[r][c] = new Cell(r, c, this);
				add(field[r][c].getButton());
			}
		}

		setPreferredSize(new Dimension(cols * buttonSize, rows * buttonSize));
		setLayout(new GridLayout(rows, cols));
		addMouseListener(new ClickListener());
		
		plantMines();
		assignClues();
	}

	//helper method for the constructor
	private static BufferedImage[] readImages()
	{
		File imgFolder = new File("images");
		ArrayList<String> paths = new ArrayList<>();
		for(File f: imgFolder.listFiles())
		{
			String s = f.toString();
			int l = s.length();
			String type = s.substring(l - 3, l);
			if(type.equals("png") || type.equals("jpg"))
				paths.add(s);
		}
		int length = paths.size();
		BufferedImage[] images = new BufferedImage[length];
		for(int i = 0; i < length; i++)
		{
			try
			{
				images[i] = (ImageIO.read(new File(paths.get(i))));
			}
			catch(IOException e)
			{
				e.printStackTrace();
				System.exit(1);
			}
		}
		return images;
	}

	//paints the JPanel
	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		paintField(g);
	}

	//paints the minefield
	private void paintField(Graphics g)
	{
		int x = 0, y = 0;

		for(int r = 0; r < rows; r++)
		{
			for(int c = 0; c < cols; c++)
			{
				BufferedImage img = field[r][c].getImage();
				int width = img.getWidth();
				int height = img.getHeight();

				g.drawImage(img, x, y, x + buttonSize, y + buttonSize, 0, 0, width, height, null);
				x += buttonSize;
			}
			x = 0;
			y += buttonSize;
		}
	}

	//plants randomly distributed mines in the minefield
	private void plantMines()
	{
		seed = 1; //new Random().nextInt();
		Random rand = new Random(seed);
		int sum = 0;

		while(sum < numberOfMines)
		{
			sum = 0;
			field[rand.nextInt(rows)][rand.nextInt(cols)].setIDCode(-1);

			//counts the number of mines to replant any duplicates
			for(int r = 0; r < rows; r++)
				for(int c = 0; c < cols; c++)
					if(field[r][c].getIDCode() == -1)
						sum++;
		}
	}

	//puts number clues into the field indicating how many mines are nearby
	private void assignClues()
	{
		int clue;
		for(int r = 0; r < rows; r++)
		{
			for(int c = 0; c < cols; c++)
			{
				clue = 0;
				if(field[r][c].getIDCode() == -1)
					field[r][c].setImage(images[9]);
				else
				{
					for(int c1 = c - 1; c1 < c + 2; c1++)
					{
						for(int r1 = r - 1; r1 < r + 2; r1++)
						{
							try
							{
								//test 8 adjacent squares for mines
								if(field[r1][c1].getIDCode() == -1)
									clue++;
							} catch(IndexOutOfBoundsException e) {}
						}
					}
					field[r][c].setIDCode(clue);
					field[r][c].setImage(images[clue]);
				}
			}
		}
	}

	//happens when the player left-clicks on a Cell - called by Cell.actionPerformed()
	public void click(int r, int c)
	{
		field[r][c].show();
		
		int cellID = field[r][c].getIDCode();
		if(cellID == -1)
			end(getGraphics());
		if(cellID == 0)
			openBlankSpace(r, c);
	}

	//recursively clears blank Cells and the surrounding clues
	private void openBlankSpace(int r, int c)
	{
		ArrayList<Cell> cells = new ArrayList<>();
		for(int r1 = r - 1; r1 < r + 2; r1++)
		{
			for(int c1 = c - 1; c1 < c + 2; c1++)
			{
				try
				{
					if(isBlank(r1, c1) && !isShown(r1, c1))
						cells.add(field[r1][c1]);
					field[r1][c1].show();
				}
				catch(IndexOutOfBoundsException e) {}
			}
		}
		
		for(Cell cell: cells)
			openBlankSpace(cell.getRow(), cell.getCol());
	}

	//returns true if the minefield Cell beneath the button is shown
	private boolean isShown(int r, int c)
	{
		return !field[r][c].getButton().isVisible();
	}

	//returns true if the Cell at the given coords is blank
	private boolean isBlank(int r, int c)
	{
		return field[r][c].getIDCode() == 0;
	}

	public JLabel getMineCount()
	{
		return mines;
	}

	public void flag(int num)
	{
		remaining = remaining - num;
		mines.setText("Mines remaining: " + remaining);
	}

	//happens when the player clicks on a mine
	private void end(@SuppressWarnings("unused") Graphics g)
	{
		for(int r = 0; r < rows; r++)
		{
			for(int c = 0; c < cols; c++)
			{
				field[r][c].show();
				field[r][c].getButton().removeMouseListener(field[r][c]);
				field[r][c].getButton().removeActionListener(field[r][c]);
			}
		}
		//		g.setColor(java.awt.Color.RED);
		//		g.setFont(new java.awt.Font(null, java.awt.Font.BOLD, 36));
		//		g.drawString("GAME OVER", getWidth() / 2 - 120, getHeight() / 2);
	}

	//for debugging
	public int printDebugInfo()
	{
		int highest = 0, row = 0, col = 0;
		for(int r = 0; r < rows; r++)
		{
			for(int c = 0; c < cols; c++)
			{
				int code = field[r][c].getIDCode();
				if(code > highest)
				{
					highest = code;
					row = r;
					col = c;
				}
				if(code > 0) System.out.print(code + " ");
				else if(code == 0) System.out.print("  ");
				else System.out.print("* ");
			}
			System.out.println("|");
		}
		System.out.println("------------------------------------------------------------");
		System.out.println("seed: " + seed);
		System.out.println("highest: " + highest + " at row: " + row + " col: " + col);

		return highest;
	}

	private class ClickListener extends MouseAdapter
	{
		private boolean leftPressed, rightPressed;

		@Override
		public void mousePressed(MouseEvent e)
		{
			int code = e.getButton();
			int x = e.getX(), y = e.getY();
			
			if(code == MouseEvent.BUTTON1) leftPressed = true;
			if(code == MouseEvent.BUTTON3) rightPressed = true;
			
			if(leftPressed && rightPressed) do3x3Click(y / buttonSize, x / buttonSize);
		}

		@Override
		public void mouseReleased(MouseEvent e)
		{
			int code = e.getButton();
			if(code == MouseEvent.BUTTON1) leftPressed = false;
			if(code == MouseEvent.BUTTON3) rightPressed = false;
		}
		
		private void do3x3Click(int r, int c)
		{
			if(isValid3x3click(r, c))
			{
				for(int r1 = r - 1; r1 < r + 2; r1++)
				{
					for(int c1 = c - 1; c1 < c + 2; c1++)
					{
						try
						{
							field[r1][c1].actionPerformed(null);
						}
						catch(ArrayIndexOutOfBoundsException e) {}
					}
				}
			}
		}
		
		private boolean isValid3x3click(int r, int c)
		{
			Cell cell = field[r][c];
			if(cell.getIDCode() == 0) return false;
			if(cell.getIDCode() == -1) return false;
			if(cell.getButton().isVisible()) return false;
			
			int count = 0;
			for(int r1 = r - 1; r1 < r + 2; r1++)
			{
				for(int c1 = c - 1; c1 < c + 2; c1++)
				{
					try
					{
						if(field[r1][c1].getButton().getText().equals("*"))
							count++;
					}
					catch(ArrayIndexOutOfBoundsException e) {}
				}
			}
			if(cell.getIDCode() != count) return false;
			
			return true;
		}
	}
}