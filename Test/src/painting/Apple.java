package painting;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JApplet;

@SuppressWarnings("serial")
public class Apple extends JApplet
{
	@Override
	public void init()
	{
		setSize(500, 500);
	}
	
    @Override
	public void paint(Graphics g)
    {
        int d = 300;
        int x = 0;
        int y = 0;

        g.setColor(Color.RED);
        g.fillArc(x, y, d, d, 150, 240);
        
        double centerX = (d / 4) * Math.cos(.5236);
        double centerY = (d / 4) * Math.sin(.5236);
        g.fillOval(x + d / 2 - (int)centerX - d / 4,
            y + d / 2 - (int)centerY - d / 4, d / 2, d / 2);
        g.fillOval(x + d / 2 + (int)centerX - d / 4,
            y + d / 2 - (int)centerY - d / 4, d / 2, d / 2);
        g.setColor(new Color(128, 64, 0));
        g.fillRect(x + d / 2, y + d / 7, 2, d / 10);
        g.setColor(Color.GREEN.darker());
        g.fillArc(x + d / 2, y, d / 3, d / 5, 20, 180);
    }
}
