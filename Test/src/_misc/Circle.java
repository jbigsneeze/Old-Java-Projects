package _misc;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JApplet;
import javax.swing.Timer;

public class Circle extends JApplet
{
	public final int FRAME_DIAMETER = 800;
	private Timer timer;
	private int x, y, rad;
	double ang;

	@Override
	public void init()
	{
		setSize(FRAME_DIAMETER, FRAME_DIAMETER);
		timer = new Timer(50, new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent arg0)
			{
				calc();
				repaint();
			}
		});
		rad = 80;
		ang = 0;
		calc();
		timer.start();
	}
	
	private void calc()
	{
		x = (int) Math.round(rad * Math.cos(ang)) + FRAME_DIAMETER / 2;
		y = (int) Math.round(rad * Math.sin(ang)) + FRAME_DIAMETER / 2;
		ang += 0.03;
	}

	@Override
	public void paint(Graphics g)
	{
		super.paintComponents(g);
		int loc = FRAME_DIAMETER / 2 - rad;
		g.setColor(Color.BLACK);
		g.drawOval(loc, loc, rad * 2, rad * 2);
		g.setColor(Color.BLUE);
		int size = 40;
		g.fillOval(x - size/2, y - size/2, size, size);
	}
}