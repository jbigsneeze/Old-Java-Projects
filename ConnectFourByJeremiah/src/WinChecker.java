import java.util.ArrayList;

public class WinChecker
{
	public static boolean orthogonalWin(ArrayList<Point3D> coords)
	{
		boolean allOnSameLevel =
				coords.get(0).lev == coords.get(1).lev &&
				coords.get(1).lev == coords.get(2).lev &&
				coords.get(2).lev == coords.get(3).lev;
		boolean allOnSameRow =
				coords.get(0).row == coords.get(1).row &&
				coords.get(1).row == coords.get(2).row &&
				coords.get(2).row == coords.get(3).row;
		boolean allOnSameColumn =
				coords.get(0).col == coords.get(1).col &&
				coords.get(1).col == coords.get(2).col &&
				coords.get(2).col == coords.get(3).col;
		
		if((allOnSameLevel && allOnSameRow) ||
		   (allOnSameLevel && allOnSameColumn) ||
		   (allOnSameRow && allOnSameColumn))
		{
			return true;
		}
		else return false;
	}
	
	public static boolean sameLevelDiagonalWin(int[][][] grid, ArrayList<Point3D> coords)
	{
		boolean allOnSameLevel =
				coords.get(0).lev == coords.get(1).lev &&
				coords.get(1).lev == coords.get(2).lev &&
				coords.get(2).lev == coords.get(3).lev;
		
		if(!allOnSameLevel)
		{
			return false;
		}
		
		for(int lev = 0; lev < Main.SIZE; lev++)
		{
			if(grid[lev][0][0] == 1 &&
			   grid[lev][1][1] == 1 &&
			   grid[lev][2][2] == 1 &&
			   grid[lev][3][3] == 1)
			{
				return true;
			}
			if(grid[lev][0][3] == 1 &&
			   grid[lev][1][2] == 1 &&
			   grid[lev][2][1] == 1 &&
			   grid[lev][3][0] == 1)
			{
				return true;
			}
		}
		
		return false;
	}
	
	public static boolean sameRowDiagonalWin(int[][][] grid, ArrayList<Point3D> coords)
	{
		boolean allOnSameRow =
				coords.get(0).row == coords.get(1).row &&
				coords.get(1).row == coords.get(2).row &&
				coords.get(2).row == coords.get(3).row;
		
		if(!allOnSameRow)
		{
			return false;
		}
		
		for(int row = 0; row < Main.SIZE; row++)
		{
			if(grid[0][row][0] == 1 &&
			   grid[1][row][1] == 1 &&
			   grid[2][row][2] == 1 &&
			   grid[3][row][3] == 1)
			{
				return true;
			}
			if(grid[0][row][3] == 1 &&
			   grid[1][row][2] == 1 &&
			   grid[2][row][1] == 1 &&
			   grid[3][row][0] == 1)
			{
				return true;
			}
		}
		
		return false;
	}
	
	public static boolean sameColumnDiagonalWin(int[][][] grid, ArrayList<Point3D> coords)
	{
		boolean allOnSameColumn =
				coords.get(0).col == coords.get(1).col &&
				coords.get(1).col == coords.get(2).col &&
				coords.get(2).col == coords.get(3).col;
		
		if(!allOnSameColumn)
		{
			return false;
		}
		
		for(int col = 0; col < Main.SIZE; col++)
		{
			if(grid[0][0][col] == 1 &&
			   grid[1][1][col] == 1 &&
			   grid[2][2][col] == 1 &&
			   grid[3][3][col] == 1)
			{
				return true;
			}
			if(grid[0][3][col] == 1 &&
			   grid[1][2][col] == 1 &&
			   grid[2][1][col] == 1 &&
			   grid[3][0][col] == 1)
			{
				return true;
			}
		}
		
		return false;
	}

	public static boolean innerDiagonalWin(int[][][] grid)
	{
		if(grid[0][0][0] == 1 &&
		   grid[1][1][1] == 1 &&
		   grid[2][2][2] == 1 &&
		   grid[3][3][3] == 1)
		{
			return true;
		}
		if(grid[3][0][0] == 1 &&
		   grid[2][1][1] == 1 &&
		   grid[1][2][2] == 1 &&
		   grid[0][3][3] == 1)
		{
			return true;
		}
		if(grid[0][3][0] == 1 &&
		   grid[1][2][1] == 1 &&
		   grid[2][1][2] == 1 &&
		   grid[3][0][3] == 1)
		{
			return true;
		}
		if(grid[0][0][3] == 1 &&
		   grid[1][1][2] == 1 &&
		   grid[2][2][1] == 1 &&
		   grid[3][3][0] == 1)
		{
			return true;
		}
		
		return false;
	}
}
