package solver.check;

import java.util.Arrays;

import solver.Cell;

public abstract class Check
{
	protected Cell[][] cells;
	
	protected Check(Cell[][] cells)
	{
		this.cells = cells;
	}
	
	public abstract void check();

	protected int findMissingNumber(int[] nums)
	{
		Arrays.sort(nums);
		for(int i = 0; i < cells.length; i++)
			if(nums[i] != i)
				return i;
		
		return cells.length;
	}
}