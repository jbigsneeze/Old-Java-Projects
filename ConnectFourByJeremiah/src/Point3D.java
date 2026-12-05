
public class Point3D
{
	public int lev;
	public int row;
	public int col;
	
	public Point3D(int l, int r, int c)
	{
		this.lev = l;
		this.row = r;
		this.col = c;
	}
	
	public String toString()
	{
		return String.format("(%d,%d,%d)", lev + 1, row + 1, col + 1);
	}
}
