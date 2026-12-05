package bruteForceSolver;

import java.awt.Point;
import java.util.Stack;

public class BruteForceSolver
{
	static int WIDTH;
	static int BOX_WIDTH;
	private SudokuNumber[][] cells;
	private boolean diagonals;

	public BruteForceSolver(int[][] puzzle, boolean diagonals)
	{
		if(Math.sqrt(puzzle.length) % 1 != 0)
			throw new IllegalArgumentException("puzzle width must be a square number");
		WIDTH = puzzle.length;
		BOX_WIDTH = (int)Math.sqrt(WIDTH);
		cells = new SudokuNumber[WIDTH][WIDTH];
		this.diagonals = diagonals;
		
		for(int r = 0; r < WIDTH; r++)
		{
			for(int c = 0; c < WIDTH; c++)
			{
				// Init the sudoku numbers. They are ink if != 0
				if(puzzle[r][c] != 0)
					cells[r][c] = new SudokuNumber(puzzle[r][c], true);
				else
					cells[r][c] = new SudokuNumber(puzzle[r][c], false);
			}
		}
	}
	
	private Point getNextBlank()
	{
		for(int r = 0; r < WIDTH; r++)
		{
			for(int c = 0; c < WIDTH; c++)
			{
				if(cells[r][c].getNum() == 0)
					return new Point(c, r);
			}
		}
		
		// No blanks. Puzzle is filled out!
		return null;
	}
	
	private void findAllGuesses()
	{
		for(int r = 0; r < WIDTH; r++)
		{
			for(int c = 0; c < WIDTH; c++)
			{
				if(cells[r][c].getNum() == 0)
				{
					cells[r][c].eraseGuesses();
					// Try all numbers in this cell
					for(int i = 1; i <= WIDTH; i++)
					{
						// The diagonals flag turns the diagonal check on and off
						if(!isRowConflict(i, r, c) &&
						   !isColumnConflict(i, r, c) &&
						   !isBoxConflict(i, r, c) &&
						   !(diagonals && isDiagonalConflict(i, r, c)))
						{
							cells[r][c].addGuess(i);
						}
					}
				}
			}
		}
	}

	private boolean fillSingleGuessCell()
	{
		for(int r = 0; r < WIDTH; r++)
		{
			for(int c = 0; c < WIDTH; c++)
			{
				SudokuNumber cell = cells[r][c];
				
				// If this cell is blank with only one valid guess, then put that guess in the cell
				if((cell.getNum() == 0) && (cell.getNumGuesses() == 1))
				{
					cell.setNum(cell.getLowestGuess());
					cell.setInk(true);
					return true; // A cell was filled
				}
			}
		}
		
		return false; // No cells were filled
	}

	private boolean isRowConflict(int guess, int row, int col)
	{
		if(guess < 1 || guess > WIDTH)
			throw new IllegalArgumentException("Guess must be >= 1 and <= " + WIDTH);
		
		for(int c = 0; c < WIDTH; c++)
		{
			if(c != col && cells[row][c].getNum() == guess)
				return true;
		}
		
		return false;
	}
	
	private boolean isColumnConflict(int guess, int row, int col)
	{
		if(guess < 1 || guess > WIDTH)
			throw new IllegalArgumentException("Guess must be >= 1 and <= " + WIDTH);
		
		for(int r = 0; r < WIDTH; r++)
		{
			if(r != row && cells[r][col].getNum() == guess)
				return true;
		}
		
		return false;
	}
	
	private boolean isBoxConflict(int guess, int row, int col)
	{
		if(guess < 1 || guess > WIDTH)
			throw new IllegalArgumentException("Guess must be >= 1 and <= " + WIDTH);
		
		// First decide which box we're in
		int boxRow = row / BOX_WIDTH;
		int boxCol = col / BOX_WIDTH;

		// Convert to the top left corner of this box
		boxRow *= BOX_WIDTH;
		boxCol *= BOX_WIDTH;
		
		// Iterate through the box
		for(int r = boxRow; r < boxRow + BOX_WIDTH; r++)
		{
			for(int c = boxCol; c < boxCol + BOX_WIDTH; c++)
			{
				if((r != row || c != col) && cells[r][c].getNum() == guess)
					return true;
			}
		}
		
		return false;
	}
	
	private boolean isDiagonalConflict(int guess, int row, int col)
	{
		if(guess < 1 || guess > WIDTH)
			throw new IllegalArgumentException("Guess must be >= 1 and <= " + WIDTH);
		
		boolean onDiagonalNWSE = (row == col);
		boolean onDiagonalSWNE = ((row + col) == (WIDTH - 1));
		
		if(onDiagonalNWSE)
		{
			for(int i = 0; i < WIDTH; i++)
			{
				if((i != row || i != col) && cells[i][i].getNum() == guess)
					return true;
			}
		}
		
		if(onDiagonalSWNE)
		{
			for(int i = 0; i < WIDTH; i++)
			{
				if((i != row || i != col) && cells[i][WIDTH - 1 - i].getNum() == guess)
					return true;
			}
		}
		
		return false;
	}
	
	private class Guess
	{
		int row, col;
		int num;
		
		Guess(int row, int col, int num)
		{
			this.row = row;
			this.col = col;
			this.num = num;
		}
	}
	
	private void solve()
	{
		// TODO
//		int iterations = 0, startingFilledCells = filledCells;
//		for(boolean keepSolving = true; keepSolving; iterations++)
//		{
//			printPuzzle();
//			findAllValidGuesses();
//			keepSolving = fillSingleGuessCell();
//		}
//		System.out.println("Filled " + (filledCells - startingFilledCells) + " cells after running " +
//				iterations + " solving iterations.\nStarting guesswork...");
		
		Stack<Guess> stack = new Stack<>();
		
		for(Point p = getNextBlank(); p != null; p = getNextBlank())
		{
			SudokuNumber cell = cells[p.y][p.x];

			findAllGuesses();
			if(cell.hasGuess())
			{
				// Assign the next guess after lastGuessed
				cell.setNum(cell.getNextGuess());
				cell.setLastGuessed(cell.getNum());
//				printPuzzle();
				stack.push(new Guess(p.y, p.x, cell.getNum()));
			}
			else
			{
				SudokuNumber cellP;
				Guess lastGuess;
				do
				{
					lastGuess = stack.pop();
					cellP = cells[lastGuess.row][lastGuess.col];
					cellP.setNum(0);
					cellP.setLastGuessed(-1);
					findAllGuesses();
				} while(lastGuess.num == cellP.getHighestGuess());
				cellP.setLastGuessed(lastGuess.num);
			}
		}
	}

	private void printPuzzle()
	{
		for(int i = 0; i < WIDTH; i++)
			System.out.print("==");
		System.out.println();
		for(int r = 0; r < WIDTH; r++)
		{
			for(int c = 0; c < WIDTH; c++)
			{
				if(cells[r][c].getNum() != 0)
					System.out.print(cells[r][c].getNum() + " ");
				else
					System.out.print("  ");
			}
			System.out.println("|");
		}
		for(int i = 0; i < WIDTH; i++)
			System.out.print("==");
		System.out.println("\n");
	}
	
	public static void main(String[] args)
	{
		BruteForceSolver bfs = new BruteForceSolver(new int[][]{
			{0,0,0,0,0,0,0,0,0},
			{2,0,0,3,7,0,8,0,0},
			{3,0,8,0,0,0,7,0,0},
			{0,8,0,0,0,0,4,0,6},
			{0,0,0,1,4,8,0,0,0},
			{5,0,9,0,0,0,0,8,0},
			{0,0,2,0,0,0,6,0,1},
			{0,0,5,0,6,1,0,0,8},
			{0,0,0,0,0,0,0,0,0}}, true);

//			{0,5,0,0,0,0,0,2,7},
//			{0,0,0,6,5,0,0,9,0},
//			{0,2,0,1,7,0,5,0,3},
//			{2,1,0,4,0,7,0,3,0},
//			{7,3,4,8,0,0,0,0,1},
//			{0,0,5,0,3,1,0,0,0},
//			{0,0,8,7,0,4,0,1,9},
//			{3,0,2,0,0,0,7,8,0},
//			{1,9,0,0,8,6,0,5,0}}, false); 
		bfs.printPuzzle();
		bfs.solve();
		bfs.printPuzzle();
//		new UI(new Solver(9));
	}
}
