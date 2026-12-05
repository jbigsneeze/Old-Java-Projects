package painting;

import java.awt.Graphics;

import javax.swing.JApplet;

@SuppressWarnings("serial")
public class Kitten extends JApplet
{
	int x = 0;
	int y = 0;
	int d = 100;
	
	@Override
	public void init()
	{
		setSize(500, 500);
	}
	
	@Override
	public void paint(Graphics g)
	{
		//left ear
		g.drawLine(x + d/5, y, x + d/5, y + d/6);
		g.drawLine(x + d/5, y, x + d/3, y + d/8);

		//right ear
		g.drawLine(x + d - d/5, y, x + d - d/5, y + d/6);
		g.drawLine(x + d - d/5, y, x + d - d/3, y + d/8);

		//eyes
		g.drawLine(x + d/2 - d/10, y + d/4, x + d/2 - d/10, y + 2*d/5);
		g.drawLine(x + d/2 + d/10, y + d/4, x + d/2 + d/10, y + 2*d/5);

		//mouth
		g.drawLine(x + d/2, y + 1*d/2, x + d/2, y + 1*d/2 + d/15);
		g.drawArc(x + d/2, y + 1*d/2 - d/12 + d/15, d/6, d/6, 180, 180);
		g.drawArc(x + d/2 - d/6, y + 1*d/2 - d/12 + d/15, d/6, d/6, 180, 180);

		//middle whiskers
		g.drawLine(x, y + d/2, x + d/5, y + d/2);
		g.drawLine(x + d - d/5, y + d/2, x + d, y + d/2);

		//top whiskers
		g.drawLine(x + d/20, y + d/2 - d/10, x + d/5 + d/80, y + d/2 - d/20);
		g.drawLine(x + d - d/20, y + d/2 - d/10, x + d - d/5 - d/80, y + d/2 - d/20);

		//bottom whiskers
		g.drawLine(x + d/20, y + d/2 + d/10, x + d/5 + d/80, y + d/2 + d/20);
		g.drawLine(x + d - d/20, y + d/2 + d/10, x + d - d/5 - d/80, y + d/2 + d/20);
		
		//legs & body
		g.drawLine(x + d/2, y + d - 7*d/32, x + d/2, y + d);
		g.drawLine(x + d/2 - d/32, y + d, x + d/2 + d/32, y + d);
		g.drawArc(x + d/2 - d/16, y + d - d/16, d/16, d/16, 90, 180);
		g.drawArc(x + d/2, y + d - d/16, d/16, d/16, 270, 180);
		g.drawArc(x + d/2 - 9*d/32, y + 11*d/16, d/3, d/3, 330, 60);
		g.drawArc(x + d/2 - d/3 + 9*d/32, y + 11*d/16, d/3, d/3, 330 + 180, 60);
		
		//tail
		g.drawArc(x - d/8, y, d, d, 225, 45);
		g.drawArc(x - 3*d/32, y + d/32, d - d/16, d - d/16, 225, 45);
		g.drawArc(x + d/60, y + d - d/5 + d/40, d/28, d/28, 45, 180);
		
		
	}
}
