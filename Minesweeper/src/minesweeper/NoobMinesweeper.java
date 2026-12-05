package minesweeper;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NoobMinesweeper
{
	private int width ;
	private int height;
	private int numberOfMines ;
	private int minesRemaining;
	private static boolean alive = true;
	private char[][] hiddenField;
	private char[][] visibleField;
	private char unexploredChar = '+';
	private char flagChar = '*';
	private char mineChar = '*';
	private char blankChar = ' ';

	//constructs a new Minesweeper object using the given parameters
	public NoobMinesweeper(int givenWidth, int givenHeight, int givenNumberOfMines)
	{
		width = givenWidth;
		height = givenHeight;
		numberOfMines = givenNumberOfMines;
		minesRemaining = numberOfMines;
		visibleField = new char[width][height];
		hiddenField = new char[width][height];
	}

	//plants randomly distributed mines on the minefield
	public void plantMines()
	{
		Random r = new Random();
		int sum = 0;
		for(int y = 0; y < height; y++)
		{
			for(int x = 0; x < width; x++)
			{
				hiddenField[x][y] = blankChar;
			}
		}

		while(sum < numberOfMines)
		{
			sum = 0;
			hiddenField[r.nextInt(width)][r.nextInt(height)] = mineChar;
			for(int y = 0; y < height; y++)
			{
				for(int x = 0; x < width; x++)
				{
					if(hiddenField[x][y] == mineChar)
					{
						sum++;
					}
				}
			}
		}
	}

	//puts number clues into the field indicating how many mines are nearby
	public void assignClues()
	{
		int clue;
		for(int y = 0; y < height; y++)
		{
			for(int x = 0; x < width; x++)
			{
				clue = 0;
				if(hiddenField[x][y] == mineChar)
				{
				}
				else
				{
					for(int i = x - 1; i < x + 2; i++)
					{
						for(int j = y - 1; j < y + 2; j++)
						{
							try
							{
								//test 8 adjacent squares for mines
								if(hiddenField[i][j] == mineChar)
								{
									clue++;
								}
							} catch(IndexOutOfBoundsException e) {}
						}
					}
					if(clue != 0)
					{
						hiddenField[x][y] = (char)(clue + 48);
					}
				}
			}
		}
	}

	//fills the visibleField array with boxes
	public void initializeVisibleField()
	{
		for(int y = 0; y < height; y++)
		{
			for(int x = 0; x < width; x++)
			{
				visibleField[x][y] = unexploredChar;
			}
		}
	}

	//prints the minefield
	public void printMineField(char[][] mineField)
	{
		System.out.println("MINESWEEPER\n");
		System.out.println("Instructions:");
		System.out.println("Enter the x- and y-coordinates of the square you want to \"click\" on.");
		System.out.println("To left-click, enter a comma between the numbers; to flag with right-click, enter an 'm' between them.\n");
		for(int y = height - 1; y >= 0; y--)
		{
			System.out.print(String.format("%2d|", y + 1));
			for(int x = 0; x < width; x++)
			{
				System.out.print(" " + mineField[x][y]);
			}
			System.out.println();
		}
		System.out.print("    ");
		for(int x = 0; x < width*2 - 1; x++)
		{
			System.out.print("-");
		}
		System.out.print("\n   ");
		for(int x = 0; x < 9; x++)
		{
			System.out.print(String.format("%2d", x + 1));
		}
		if(width > 9)
		{
			for(int x = 9; x < width; x++)
			{
				if(x%2 == 0)
				{
					System.out.print(String.format("%2d", x + 1));
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.print("\n                     ");
			for(int x = 9; x < width; x++)
			{
				if(x%2 == 1)
				{
					System.out.print(String.format("%2d", x + 1));
				}
				else
				{
					System.out.print("  ");
				}
			}
		}
		System.out.println("\nMines remaining: " + minesRemaining);
		click();
	}

	//clears boxes that contain neither a mine nor a clue
	public void openBlankSpace()
	{
		for(int y = 0; y < height; y++)
		{
			for(int x = 0; x < width; x++)
			{
				if(visibleField[x][y] == blankChar)
				{
					for(int i = x - 1; i < x + 2; i++)
					{
						for(int j = y - 1; j < y + 2; j++)
						{
							try
							{
								visibleField[i][j] = hiddenField[i][j];
							} catch(IndexOutOfBoundsException e) {}
						}
					}
				}
			}
		}
		for(int y = 0; y < height; y++)
		{
			for(int x = 0; x < width; x++)
			{
				if(visibleField[x][y] == blankChar)
				{
					for(int i = x - 1; i < x + 2; i++)
					{
						for(int j = y - 1; j < y + 2; j++)
						{
							try
							{
								if(visibleField[i][j] == unexploredChar)
								{
									openBlankSpace();
								}
							} catch(IndexOutOfBoundsException e) {}
						}
					}
				}
			}
		}
	}

	//checks whether the user has won
	public boolean winCheck()
	{
		int count = 0;
		for(int y = 0; y < height; y++)
		{
			for(int x = 0; x < width; x++)
			{
				if (visibleField[x][y] != mineChar && visibleField[x][y] != unexploredChar && visibleField[x][y] != flagChar)
				{
					count++;
				}
			}
		}
		if(count == width*height - numberOfMines)
		{
			return true;
		}
		return false;
	}

	//simulates a click on a box
	public void click()
	{
		Scanner kb = new Scanner(System.in);
		System.out.print("Enter x and y: ");
		String input = kb.nextLine();
		Scanner parser = new Scanner(input);
		parser.useDelimiter(",");
		int x, y;
		try
		{
			x = parser.nextInt() - 1;
			y = parser.nextInt() - 1;
		}
		catch(InputMismatchException e)
		{
			parser.useDelimiter("m");
			x = parser.nextInt() - 1;
			y = parser.nextInt() - 1;
			rightClick(x,y);
			parser.close();
			kb.close();
			printMineField(visibleField);
			return;
		}
		parser.close();
		kb.close();
//		@SuppressWarnings("unused")
//		char dummyVariable = hiddenField[x][y];//causes OutOfBoundsException to happen in the right place, if it happens

		//user clicked on a mine
		if(hiddenField[x][y] == mineChar && visibleField[x][y] != flagChar)
		{
			printMineField(hiddenField);
			System.out.println("You stepped on a mine and died.");
			alive = false;
		}
		//user clicked on a blank space
		if(hiddenField[x][y] == blankChar)
		{
			visibleField[x][y] = hiddenField[x][y];
			openBlankSpace();
		}
		//user clicked on a clue
		if(visibleField[x][y] != flagChar)
		{
			visibleField[x][y] = hiddenField[x][y];
		}
		printMineField(visibleField);
	}

	//simulates a right-click on a box
	public void rightClick(int xCoord, int yCoord)
	{
		int x = xCoord, y = yCoord;
		if(visibleField[x][y] == unexploredChar)
		{
			visibleField[x][y] = flagChar;
			minesRemaining--;
		}
		else if(visibleField[x][y] == flagChar)
		{
			visibleField[x][y] = unexploredChar;
			minesRemaining++;
		}
	}

	//resets the number of mines
	public void resetMines()
	{
		minesRemaining = numberOfMines;
	}

	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		System.out.print("Difficulty: Easy, Medium, Hard, or Custom? Enter E/M/H/C: ");
		String input = kb.next();
		int w, h, n;
		if(input.equalsIgnoreCase("e"))
		{
			w = 9;
			h = 9;
			n = 10;
		}
		else if(input.equalsIgnoreCase("m"))
		{
			w = 16;
			h = 16;
			n = 40;
		}
		else if(input.equalsIgnoreCase("h"))
		{
			w = 30;
			h = 16;
			n = 99;
		}
		else if(input.equalsIgnoreCase("c"))
		{
			System.out.print("Enter the width of the minefield: ");
			w = kb.nextInt();
			if(w < 1)
			{
				w = 1;
			}
			System.out.print("Enter the height of the minefield: ");
			h = kb.nextInt();
			if(h < 1)
			{
				h = 1;
			}
			System.out.print("Enter the number of mines to sweep: ");
			n = kb.nextInt();
		}
		else
		{
			w = 9;
			h = 9;
			n = 10;
		}
		kb.close();
		NoobMinesweeper m = new NoobMinesweeper(w,h,n);
//		while(true)
		{
			m.plantMines();
			m.assignClues();
			m.initializeVisibleField();
//			while(alive && !m.winCheck())
			{
				m.printMineField(m.visibleField);
//				m.click();
			}
			if(alive == true)
			{
				m.printMineField(m.visibleField);
				System.out.println("Congratulations! You've won a FREE Apple iPad!");
				System.out.print("Please enter your social security number to accept your prize: ");
			}
			System.out.print("Do you want to play again? Enter Y/N: ");
			if(kb.next().equalsIgnoreCase("y"))
			{
				m.resetMines();
				alive = true;
			}
			else
			{
				System.exit(0);
			}
		}
	}
}