package eb.gameComponent.board;

import java.awt.Point;

import javax.swing.ImageIcon;
import javax.swing.JButton;

@SuppressWarnings("serial")
public final class MilePost extends JButton
{
	public static final ImageIcon NODE_ICON = new ImageIcon(
		"resources/images/node.png");
	public static final ImageIcon NODE_ICON_ROLLOVER = new ImageIcon(
		"resources/images/node rollover.png");
	public static final ImageIcon MOUNTAIN_ICON = new ImageIcon(
		"resources/images/mountain.png");
	public static final ImageIcon MOUNTAIN_ICON_ROLLOVER = new ImageIcon(
		"resources/images/mountain rollover.png");
	
	private Point coords = new Point();
	private boolean isMountain = false;
	private int citySize = 0;
	
	public MilePost(int x, int y)
	{
		coords = new Point(x, y);
		setIcon(NODE_ICON);
		setRolloverIcon(NODE_ICON_ROLLOVER);
		setContentAreaFilled(false);
		setBorderPainted(false);
	}
	
	Point getCoords()
	{
		return this.coords;
	}
	
	public int getRow()
	{
		return coords.x;
	}
	
	public int getColumn()
	{
		return coords.y;
	}
	
	void setMountain(boolean isMountain)
	{
		this.isMountain = isMountain;
		setIcon(MOUNTAIN_ICON);
		setRolloverIcon(MOUNTAIN_ICON_ROLLOVER);
	}
	
	boolean isMountain()
	{
		return this.isMountain;
	}

	public int getCitySize()
	{
		return citySize;
	}

	void setCitySize(int citySize)
	{
		this.citySize = citySize;
	}
}