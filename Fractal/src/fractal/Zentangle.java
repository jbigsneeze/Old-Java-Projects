package fractal;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class Zentangle extends JPanel implements KeyListener
{
	private int order;
//	private double angle;
	private final int MAX_ORDER = 18, MIN_ORDER = 1, BORDER = 20;
	private static final int FRAME_WIDTH = 1000, FRAME_HEIGHT = 1000;
	
	public Zentangle()
	{
		this.order = 1;
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

//		g.drawString("order: " + order, FRAME_WIDTH / 2 - 20, FRAME_HEIGHT / 2 + 4);
		g.setColor(Color.BLUE);
		
		Point top = new Point(BORDER, BORDER);
		Point left = new Point(BORDER, FRAME_HEIGHT - BORDER);
		Point right = new Point(FRAME_WIDTH - BORDER, FRAME_HEIGHT - BORDER);
		paintTriangle(top, left, right, g);
	}
	
	public static void paintTriangle(Point top, Point left, Point right, Graphics g)
	{
		g.drawLine(top.x, top.y, right.x, right.y);
		g.drawLine(right.x, right.y, left.x, left.y);
		g.drawLine(left.x, left.y, top.x, top.y);
	}

	@Override
	public void keyPressed(KeyEvent e)
	{
		int code = e.getKeyCode();
		
		if(code == KeyEvent.VK_ESCAPE)
		{
			System.exit(0);
		}
		if(code == KeyEvent.VK_UP && order != MAX_ORDER)
		{
			order++;
			repaint();
		}
		if(code == KeyEvent.VK_DOWN && order != MIN_ORDER)
		{
			order--;
			repaint();
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyReleased(KeyEvent e)	{}

	public static void main(String[] args)
	{
		Zentangle z = new Zentangle();

		JFrame f = new JFrame();
		f.add(z);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("Snowflake");
		f.setSize(FRAME_WIDTH + 6, FRAME_HEIGHT + 33);
		f.setResizable(false);
		f.setLocationRelativeTo(null);
		f.setVisible(true);
		f.addKeyListener(z);
		f.setFocusable(true);
		f.setFocusTraversalKeysEnabled(false);
	}
}