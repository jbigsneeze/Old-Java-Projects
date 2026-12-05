package twentyFortyEight;

import java.awt.Point;

final class Tile
{
	private int number, oldNumber;
	/**
	 * How far, in pixels, the top left corner of this Tile is from the parent Component's left edge
	 */
	private double x;
	/**
	 * How far, in pixels, the top left corner of this Tile is from the parent Component's top edge
	 */
	private double y;
	private boolean alreadyGrown = false;
	private boolean justMoved = false;
	private Point newSpot = new Point(-1,-1);
	/**
	 * The distance an animated Tile moves in a time step.
	 */
	private double dx, dy;

	Tile(int number, double x, double y)
	{
		this.number = number;
		this.oldNumber = number;
		this.x = x;
		this.y = y;
	}

	int getN()
	{
		return number;
	}

	void setN(int n)
	{
		this.number = n;
	}

	public int getOldN()
	{
		return oldNumber;
	}
	
	public void setOldN(int oldN)
	{
		this.oldNumber = oldN;
	}
	
	void grow()
	{
		number *= 2;
	}

	public boolean isAlreadyGrown()
	{
		return alreadyGrown;
	}

	public void setAlreadyGrown(boolean alreadyGrown)
	{
		this.alreadyGrown = alreadyGrown;
	}

	double getX()
	{
		return x;
	}

	void setX(double x)
	{
		this.x = x;
	}

	double getY()
	{
		return y;
	}

	void setY(double y)
	{
		this.y = y;
	}

	Point getNewSpot()
	{
		return newSpot;
	}
	
	void setNewSpot(Point newSpot)
	{
		this.newSpot = newSpot;
	}
	
	public double getDx()
	{
		return dx;
	}
	
	public void setDx(double dx)
	{
		this.dx = dx;
	}

	public double getDy()
	{
		return dy;
	}

	public void setDy(double dy)
	{
		this.dy = dy;
	}
	
	public boolean justMoved()
	{
		return justMoved;
	}
	
	public void setJustMoved(boolean justMoved)
	{
		this.justMoved = justMoved;
	}

//	@Override
//	public String toString()
//	{
//		return 
//			"\nnumber:        " + number +
//			"\nold number:    " + oldNumber + 
//			"\nx,y:           " + x + "," + y + 
//			"\nalready grown: " + alreadyGrown + 
//			"\njust moved:    " + justMoved + 
//			"\nnew spot:      " + newSpot + 
//			"\ndx,dy:         " + dx + "," + dy + 
//			"\n";
//	}
}