package solver.check;

import solver.Cell;

public class OneEmptyInRow extends Check
{
	public OneEmptyInRow(Cell[][] cells)
	{
		super(cells);
	}
	
	@Override
	public void check()
	{
		rowLoop: for(int r = 0; r < cells.length; r++)
		{
			int emptyCount = 0, emptyColumn = -1;
			int[] nums = new int[cells.length];
			for(int c = 0; c < cells.length; c++)
			{
				if(cells[r][c].getValue() == 0)
				{
					emptyCount++;
					if(emptyCount > 1)
						continue rowLoop;
					emptyColumn = c;
				}
				else
					nums[c] = cells[r][c].getValue();
			}
			if(emptyCount == 1)
				cells[r][emptyColumn].setValue(findMissingNumber(nums));
		}
	}
}