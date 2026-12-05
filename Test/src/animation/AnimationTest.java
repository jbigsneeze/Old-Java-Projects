package animation;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;

public class AnimationTest extends JPanel
{
	private double speed = 1.5;
	private Ellipse2D circle = new Ellipse2D.Double(400, 300, 40, 40);
	private long lastTime = System.nanoTime();

	public AnimationTest()
	{
		setPreferredSize(new Dimension(800, 600));
	}

	public void timeStep()
	{
		long startTime = System.nanoTime();
		long passedTime = startTime - lastTime;
		lastTime = startTime;

		System.out.printf("%.4f ms\n", passedTime / 1000000.0);
		
		move();
		repaint();
	}

	private void move()
	{
		Rectangle2D r = circle.getBounds2D();
		double loc = r.getX();
		if(loc > 800)
			circle.setFrame(0, r.getY(), r.getWidth(), r.getHeight());
		else
			circle.setFrame(r.getX() + speed, r.getY(), r.getWidth(), r.getHeight());
	}

	@Override
	public void paint(Graphics g)
	{
		super.paint(g);
		Graphics2D g2d = (Graphics2D) g;

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.fill(circle);
	}
}