package _misc;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
public class Spiral extends JPanel implements ActionListener
{
	private int blockSize = 20, numOfBlocks = 10, count = 0;
	private static final int FRAME_DIA = 500;
	private ArrayList<Point> spiral = new ArrayList<>();
	private Timer timer;
	
	public Spiral()
	{
		setPreferredSize(new Dimension(FRAME_DIA, FRAME_DIA));
		makeSpiral();
		timer = new Timer(250, this);
		timer.start();
	}
	
	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		
		g.setColor(Color.BLACK);
		for(int i = 0; i < count; i++)
		{
			g.fillRect(FRAME_DIA / 2 + blockSize * spiral.get(i).x,	FRAME_DIA / 2 + blockSize * spiral.get(i).y, blockSize - 1, blockSize - 1);
		}
	}

	@Override
	public void actionPerformed(ActionEvent arg0)
	{
		count++;
		
		repaint();
		
		if(count == numOfBlocks) timer.stop();
	}

	public void makeSpiral()
	{
		for(int i = 0; i < numOfBlocks; i++)
		{
			spiral.add(new Point(i , 0));
			
			
		}
		
		spiral.trimToSize();
	}
	
	public static Point getNextPoint(Point prev, Direction dir)
	{
		if(dir == Direction.NORTH) return new Point(prev.x, prev.y - 1);
		if(dir == Direction.EAST) return new Point(prev.x + 1, prev.y);
		if(dir == Direction.SOUTH) return new Point(prev.x, prev.y + 1);
		if(dir == Direction.WEST) return new Point(prev.x - 1, prev.y);
		else return null;
	}
	
	public static void main(String[] args)
	{
		JFrame frame = new JFrame();
		Spiral s = new Spiral();
		frame.add(s);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setTitle("Spiral");
		frame.pack();
		frame.setResizable(false);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}

enum Direction
{
	NORTH, SOUTH, EAST, WEST;

	static Direction turnLeft(Direction old)
	{
		if     (old == NORTH) return WEST;
		else if(old == WEST) return SOUTH;
		else if(old == SOUTH) return EAST;
		else if(old == EAST) return NORTH;
		else return null;
	}
}
