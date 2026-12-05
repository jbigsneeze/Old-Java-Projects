package painting;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JApplet;

@SuppressWarnings("serial")
public class SnakeSegment extends JApplet
{
	@Override
	public void init()
	{
		setSize(500,500);
	}
	
	@Override
	public void paint(Graphics g)
	{
		int x = 0;
		int y = 0;
		int d = 300;
		@SuppressWarnings("unused")
		int orientation = 1; //1 is right, 2 is up, 3 is left, 4 is down
		
		g.setColor(Color.GREEN.darker().darker());
		g.fillRect(x, y, d, d);
		
		g.setColor(Color.BLACK);
		g.create(10, 10, 20, 20);
		
		int[] x1 = new int[4];
		x1[0] = x + d / 2;
		x1[1] = x + d / 4;
		x1[2] = x;
		x1[3] = x1[1];
		int[] y1 = new int[4];
		y1[0] = y + d / 2;
		y1[1] = y;
		y1[2] = y1[0];
		y1[3] = y + d;
		g.fillPolygon(x1, y1, 4);
		
		int[] x2 = new int[4];
		for(int i = 0; i < 4; i++)
			x2[i] = x1[i] + d / 2;
		g.fillPolygon(x2, y1, 4);
	}
}
