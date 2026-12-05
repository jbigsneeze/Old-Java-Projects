package painting;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JApplet;

@SuppressWarnings("serial")
public class Abby extends JApplet
{
	@Override
	public void init()
	{
		setSize(301, 301);
	}
	
    @Override
	public void paint(Graphics g)
    {
    	int x = 0;
    	int y = 0;
    	int d = 300;
    	
    	Color eyes = new Color(200, 210, 140);
    	Color fur = Color.BLACK;
    	g.drawRect(0, 0, d, d);

        g.setColor(fur);
        g.fillArc(x, y, d, 4*d/5, 0, 180); //head
        g.setColor(eyes);
        int eyeDia = d/6;
        g.fillOval(x + d/4, y + d/4, eyeDia, eyeDia); //left eye
        g.fillOval(x + d - d/4 - eyeDia, y + d/4, eyeDia, eyeDia); //right eye
        g.setColor(Color.BLACK);
        g.fillOval(x + d/4 + 15, y + d/4, eyeDia/3, eyeDia); //pupils
        g.fillOval(x + d - d/4 - eyeDia + 15, y + d/4, eyeDia/3, eyeDia);
    }
}
