package solver;

public class Solver
{
	static int WIDTH;
	private UI ui;
	private Cell[][] cells;

	public Solver(int puzzleWidth)
	{
		if(Math.sqrt(puzzleWidth) % 1 != 0)
			throw new IllegalArgumentException("puzzleWidth must be a square number");
		WIDTH = puzzleWidth;
		cells = new Cell[WIDTH][WIDTH];
//		ui = new UI(this);
	}
	
	private void initializeCells()
	{
		int[] nums = new int[WIDTH];
		for(int i = 1; i <= WIDTH; i++)
			nums[i - 1] = i;
		for(int r = 0; r < WIDTH; r++)
			for(int c = 0; c < WIDTH; c++)
				cells[r][c] = new Cell(nums);

		for(int r = 0; r < WIDTH; r++)
			for(int c = 0; c < WIDTH; c++)
			{
				String s = ui.getText(r, c);
				try
				{
					int n = Integer.parseInt(s);
					if(n / (WIDTH + 1) > 0)
						throw new NumberFormatException();
					cells[r][c].setValue(n);
				}
				catch(NumberFormatException e)
				{
					if(!s.equals(""))
					{
						ui.updateLabelMsg("Number format problem; please try again");
					}
				}
			}
	}

	void solve()
	{
		//		initializeCells();
		//		ui.updateLabelMsg("");
		printDebugInfo(cells, 6,6);

		//		ArrayList<Check> checks = new ArrayList<>();
		//		checks.add(new OneEmptyInRow(cells));
		//		for(Check check: checks)
		//			check.check();

		findInitialPossibilities();

		printDebugInfo(cells, 6,6);
	}

	private void findInitialPossibilities()
	{
		for(int r = 0; r < WIDTH; r++)
		{
			for(int c = 0; c < WIDTH; c++)
			{
				Cell cell = cells[r][c];
				
				// We're only interested in blank cells
				if(cell.getValue() == 0)
				{
					
				}
			}
		}
	}

	private void scan()
	{
		for(int r = 0; r < WIDTH; r++)
			for(int c = 0; c < WIDTH; c++)
			{
				Cell[][] box = getBoxNeighbors(r, c);
				int boxSide = (int) Math.sqrt(WIDTH);
				int n = cells[r][c].getValue();
				if(n != 0)
				{
					for(int i = 0; i < WIDTH; i++)
					{
						if(cells[i][c].getValue() == 0)
							cells[i][c].removePossibility(n);
						if(cells[r][i].getValue() == 0)
							cells[r][i].removePossibility(n);
						if(box[i / boxSide][i % boxSide].getValue() == 0)
							box[i / boxSide][i % boxSide].removePossibility(n);
					}
				}

				for(int r1 = 0; r1 < box.length; r1++)
				{
					for(int c1 = 0; c1 < box.length; c1++)
						System.out.print(box[r1][c1].getValue() + " ");
					System.out.println();
				}
				System.out.println();
			}
	}

	private Cell[][] getBoxNeighbors(int row, int col)
	{
		int boxSide = (int) Math.sqrt(WIDTH);
		int boxRow = row / boxSide;
		int boxCol = col / boxSide;
		Cell[][] box = new Cell[boxSide][boxSide];
		for(int r = boxRow * boxSide; r < boxRow * boxSide + boxSide; r++)
			for(int c = boxCol * boxSide; c < boxCol * boxSide + boxSide; c++)
				box[r % boxSide][c % boxSide] = cells[r][c];
		return box;
	}

	private void printDebugInfo(Cell[][] cells, int row, int col)
	{
		for(int r = 0; r < cells.length; r++)
		{
			for(int c = 0; c < cells.length; c++)
			{
				if(cells[r][c] == null)
				{
					System.out.print("n ");
					continue;
				}
				int n = cells[r][c].getValue();
				if(n != 0)
					System.out.print(n + " ");
				else
					System.out.print("  ");
			}
			System.out.println("|");
		}
		for(int i = 0; i < cells.length; i++)
			System.out.print("--");
		System.out.println();
		System.out.println(cells[row][col]);
	}

	//for debugging
	public static Cell[][] intsToCells(int[][] ints)
	{
		int l = ints.length;
		Cell[][] cells = new Cell[l][l];
		int[] nums = new int[l];
		for(int i = 1; i <= l; i++)
			nums[i - 1] = i;
		for(int r = 0; r < l; r++)
		{
			for(int c = 0; c < l; c++)
			{
				cells[r][c] = new Cell(nums);
				cells[r][c].setValue(ints[r][c]);
			}
		}
		return cells;
	}
	
	public static void main(String[] args)
	{
		Solver s = new Solver(9);
		s.cells = intsToCells(new int[][]{
			{0,0,8,2,4,0,0,9,1},
			{7,0,4,9,8,0,6,0,2},
			{1,0,0,5,0,3,0,0,0},
			{0,9,1,0,7,0,5,8,4},
			{2,8,0,4,0,0,1,0,3},
			{0,0,0,3,0,0,2,0,0},
			{8,1,6,0,0,0,0,0,0},
			{0,4,3,0,2,5,0,1,0},
			{0,7,2,0,0,0,0,0,8}
			
//			{0,0,0,0,0,0,0,0,0},
//			{0,0,7,0,0,0,0,0,0},
//			{0,0,0,0,0,0,0,0,0},
//			{0,0,0,0,0,0,0,0,0},
//			{0,0,0,0,0,0,0,0,0},
//			{0,0,0,0,0,0,0,0,0},
//			{0,0,0,0,0,0,0,0,0},
//			{0,0,0,0,0,0,0,0,0},
//			{0,0,0,0,0,0,0,0,0}
			});
		s.findInitialPossibilities();
		s.printDebugInfo(s.cells, 2, 2);
		
//		s.solve();
	}
}