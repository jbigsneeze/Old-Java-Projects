import java.util.ArrayList;
import java.util.Random;

public class Main
{
	static final int SIZE = 4;
	static final int UP = -1;
	static final int DOWN = 1;
	static final int AFT = -1;
	static final int FORE = 1;
	static final int LEFT = -1;
	static final int RIGHT = 1;
	static final int SAME = 0;
	
	static int[][][] grid = new int[SIZE][SIZE][SIZE];
	static ArrayList<Point3D> coords = new ArrayList<>();
	static Random rand = new Random();

	static void init(int numberToToss)
	{
		for(int lev = 0; lev < SIZE; lev++)
		{
			for(int row = 0; row < SIZE; row++)
			{
				for(int col = 0; col < SIZE; col++)
				{
					grid[lev][row][col] = 0;
				}
			}
		}
		
		// Randomly scatter stones on the board
		for(int i = 0; i < numberToToss; i++)
		{
			tossStone();
		}
	}
	
	static void printBoard()
	{
		System.out.println("=========");
		for(int l = 0; l < SIZE; l++)
		{
			for(int r = 0; r < SIZE; r++)
			{
				for(int c = 0; c < SIZE; c++)
				{
					System.out.print(grid[l][r][c] == 1 ? " X" : " ·");
				}
				System.out.println();
			}
			System.out.println("=========");
		}
		System.out.println();
	}
	
	static void tossStone()
	{
		int l = rand.nextInt(SIZE);
		int r = rand.nextInt(SIZE);
		int c = rand.nextInt(SIZE);
		
		if(grid[l][r][c] == 1)
		{
			System.out.println("We landed on another stone! trying again...");
			tossStone();
		}
		else
		{
			grid[l][r][c] = 1;
			coords.add(new Point3D(l, r, c));
		}
	}
	
	// returns whether the move was successful
	static int move1(Point3D stone)
	{
		int l = rand.nextInt(SIZE);
		int r = rand.nextInt(SIZE);
		int c = rand.nextInt(SIZE);
		
		if(grid[l][r][c] == 1)
		{
			System.out.println("We moved to another stone's location! trying again...");
			move1();
		}
		if(grid[indexChecker(stone.lev + dir.levDir)]
			   [indexChecker(stone.row + dir.rowDir)]
			   [indexChecker(stone.col + dir.colDir)] == 1)
		{
			// Don't move a stone to where one already is
			return 0;
		}
		
		grid[stone.lev][stone.row][stone.col] = 0;
		
		grid[indexChecker(stone.lev + dir.levDir)]
			[indexChecker(stone.row + dir.rowDir)]
			[indexChecker(stone.col + dir.colDir)] = 1;
		
		return 1;
	}
	
	static int indexChecker(int index)
	{
		if(index < 0)
		{
			return 3;
		}
		else if(index > 3)
		{
			return 0;
		}
		else
		{
			return index;
		}
	}
	
	static boolean didWin()
	{
		return
		   WinChecker.orthogonalWin(coords) ||
		   WinChecker.sameLevelDiagonalWin(grid, coords) ||
		   WinChecker.sameRowDiagonalWin(grid, coords) ||
		   WinChecker.sameColumnDiagonalWin(grid, coords) ||
		   WinChecker.innerDiagonalWin(grid);
	}
	
	static void moveStones()
	{
	}
	
	public static void main(String[] args)
	{
		init(4);
		printBoard();


		System.out.println("WON: " + didWin());
	}
}
