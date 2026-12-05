package solver;

import java.awt.Point;

@SuppressWarnings(value = {"serial"})
public final class TileData extends Point
{
	int mouseButton;
	int neighboringHiddenTiles = 0;
	
	TileData(int x, int y, int hidden, int which)
	{
		super(x, y);
		neighboringHiddenTiles = hidden;
		mouseButton = which;
	}
	
	public TileData()
	{
		super();
		mouseButton = 0;
		neighboringHiddenTiles = 0;
	}
	
	@Override
	public boolean equals(Object obj)
	{
	    return super.equals(obj) &&
	        ((TileData)obj).mouseButton == this.mouseButton;
	}
}
