package solver;

import java.awt.Point;

public final class PointBtn extends Point
{
	//corresponds to a mouse button
	final int button;
	
	PointBtn(int x, int y, int which)
	{
		super(x, y);
		button = which;
	}
	
	public PointBtn()
	{
		super();
		button = 0;
	}
}