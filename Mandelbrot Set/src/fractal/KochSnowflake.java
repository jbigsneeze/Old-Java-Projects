package fractal;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class KochSnowflake extends JPanel implements KeyListener
{
	private int order;
	private final int MAX_ORDER = 18, MIN_ORDER = 1;
	private static final int FRAME_WIDTH = 1000, FRAME_HEIGHT = 1000;
	
	private final double SQ = Math.sqrt(3.0) / 6;
	private double topX = FRAME_WIDTH / 2;
	private double topY = 0;
	private double leftX = (FRAME_WIDTH / 2) - ((FRAME_WIDTH / 2) * Math.cos(Math.toRadians(30)));
	private double leftY = FRAME_HEIGHT * 3 / 4;
	private double rightX = FRAME_WIDTH - leftX;
	private double rightY = leftY;

	public KochSnowflake()
	{
		this.order = 1;
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		g.drawString("order: " + order, FRAME_WIDTH / 2 - 20, FRAME_HEIGHT / 2 + 4);
		g.setColor(Color.BLUE);
		paintFractal(order, leftX, leftY, rightX, rightY, g);
		paintFractal(order, rightX, rightY, topX, topY, g);
		paintFractal(order, topX, topY, leftX, leftY, g);
	}

	public void paintFractal(int order, double x1, double y1, double x5, double y5, Graphics g)
	{
		if(order == 1)
		{
			g.drawLine((int) x1, (int) y1,
					(int) x5, (int) y5);
			return;
		}
		double x2, y2, x3, y3, x4, y4;
		
		x2 = x1 + (x5 - x1) / 3;
		y2 = y1 + (y5 - y1) / 3;
        
		x3 = ((x1 + x5) / 2 + SQ * (y1 - y5));
		y3 = ((y1 + y5) / 2 + SQ * (x5 - x1));
		
		x4 = x1 + 2 * (x5 - x1) / 3;
		y4 = y1 + 2 * (y5 - y1) / 3;
		
        paintFractal(order-1, x1, y1, x2, y2, g);
        paintFractal(order-1, x2, y2, x3, y3, g);
        paintFractal(order-1, x3, y3, x4, y4, g);
        paintFractal(order-1, x4, y4, x5, y5, g);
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
		KochSnowflake ksf = new KochSnowflake();

		JFrame f = new JFrame();
		f.add(ksf);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("Snowflake");
		f.setSize(FRAME_WIDTH + 6, FRAME_HEIGHT + 33);
		f.setResizable(false);
		f.setLocationRelativeTo(null);
		f.setVisible(true);
		f.addKeyListener(ksf);
		f.setFocusable(true);
		f.setFocusTraversalKeysEnabled(false);
	}
}