package painting;

import java.awt.Graphics;

import javax.swing.JApplet;

@SuppressWarnings("serial")
public class Spiral extends JApplet
{
	private final int FRAME_DIAMETER = 1000;

	@Override
	public void init()
	{
		setSize(FRAME_DIAMETER, FRAME_DIAMETER);
	}

	@Override
	public void paint(Graphics g)
	{	
		for(double ang = 0; ang < 80; ang += 0.05)
		{
			g.fillRect(FRAME_DIAMETER / 2 + calcX(ang), FRAME_DIAMETER / 2 + calcY(ang), 2, 2);
		}
	}
	
	public int calcX(double ang)
	{
		return (int) Math.round(calcRadius(ang) * Math.cos(ang));
	}
	
	public int calcY(double ang)
	{
		return (int) Math.round(calcRadius(ang) * Math.sin(ang));
	}
	
	public double calcRadius(double ang)
	{
		return 5 * ang;
	}
}
