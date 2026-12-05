package puzzle;

import java.awt.Point;
import java.awt.image.BufferedImage;

public class Tile
{
	private BufferedImage img;
	private int x, y;
	
	public BufferedImage getImg()
	{
		return img;
	}
	
	public void setImg(BufferedImage img)
	{
		this.img = img;
	}
	
	public void setLoc(Point p)
	{
		x = p.x;
		y = p.y;
	}
	
	public Point getLoc()
	{
		return new Point(x, y);
	}
}
