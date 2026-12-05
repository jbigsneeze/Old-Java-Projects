package edu.iastate.cs228.hw2;

/**
 * @author Joshua Bicknese
 */
public class Point implements Comparable<Point>
{
	private int x; 
	private int y;

	public Point()
	{
		x = 0;
		y = 0;
	}

	public Point(int x, int y)
	{
		this.x = x;  
		this.y = y;   
	}

	public int getX()   
	{
		return x;
	}

	public int getY()
	{
		return y;
	}

	@Override
	public boolean equals(Object obj)
	{
		if (obj == null || obj.getClass() != this.getClass())
		{
			return false;
		}

		Point other = (Point) obj;
		return x == other.x && y == other.y;   
	}

	/**
	 * Compare this point with a second point q in the left-to-right order. 
	 * @param q - the Point to compare with this Point
	 * @return  -1  if this.x < q.x || (this.x == q.x && this.y < q.y)
	 * 		    0   if this.x == q.x && this.y == q.y 
	 * 			1	otherwise 
	 */
	@Override
	public int compareTo(Point q)
	{
		if(this.x < q.x || (this.x == q.x && this.y < q.y))
			return -1;
		if(this.x == q.x && this.y == q.y)
			return 0;
		return 1;
	}

	/**
	 * Output a point in the standard form (x, y). 
	 */
	@Override
	public String toString() 
	{
		return "(" + x + ", " + y + ")"; 
	}

	@Override
	public int hashCode()
	{
		return super.hashCode();
	}
}