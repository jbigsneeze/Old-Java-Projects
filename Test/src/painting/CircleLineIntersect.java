package painting;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JApplet;
import javax.swing.Timer;

import math.NumberCrunch;

@SuppressWarnings("serial")
public class CircleLineIntersect extends JApplet
{
	private final int FRAME_DIAMETER = 800;
	private int x1, y1, x2, y2, radius, cx, cy;
	private int xInt1, yInt1, xInt2, yInt2;
	private Timer timer;
	
	@Override
	public void init()
	{
		setSize(FRAME_DIAMETER, FRAME_DIAMETER);
		timer = new Timer(50, new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent arg0)
			{
				y2+=3;
				calc();
				repaint();
			}
		});
		
		x1 = 0;
		y1 = 300;
		x2 = FRAME_DIAMETER;
		y2 = 300;
		
		radius = 100;
		cx = FRAME_DIAMETER / 2;
		cy = FRAME_DIAMETER / 2;
		
		calc();
		timer.start();
	}
	
	private void calc()
	{
		double[] coords = NumberCrunch.circleLineIntersect(x1, y1, x2, y2, radius, cx, cy);

		xInt1 = (int) Math.round(coords[0]);
		yInt1 = (int) Math.round(coords[1]);
		xInt2 = (int) Math.round(coords[2]);
		yInt2 = (int) Math.round(coords[3]);
	}

	@Override
	public void paint(Graphics g)
	{	
		super.paintComponents(g);
		
		g.drawLine(x1, y1, x2, y2);
		g.drawOval(cx - radius, cy - radius, radius*2, radius*2);
		
		g.setColor(Color.RED);
		g.fillRect(xInt1, yInt1, 4, 4);
		g.fillRect(xInt2, yInt2, 4, 4);
	}
}