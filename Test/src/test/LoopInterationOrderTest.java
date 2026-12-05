package test;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.WindowConstants;

@SuppressWarnings("serial")
public class LoopInterationOrderTest extends JPanel
{
	public static final int ARRAY_SIZE = 10;
	public static final int PANEL_SIZE = 300;
	public static final int CELL_SIZE = PANEL_SIZE / ARRAY_SIZE;
	
	private boolean[][] grid;
	private List<Integer> mix;
	private int count = 0;
	
	private LoopInterationOrderTest()
	{
		// Fill the 2D array with sequential numbers
		grid = new boolean[ARRAY_SIZE][ARRAY_SIZE];
		
		mix = new ArrayList<>();
		for(int i = 0; i < ARRAY_SIZE*ARRAY_SIZE; i++)
		{
			mix.add(i);
		}
		Collections.shuffle(mix);
		
		this.setPreferredSize(new Dimension(PANEL_SIZE, PANEL_SIZE));
	}
	
	private Point getRandomPoint()
	{
		Point p = new Point();
		
		p.x = mix.get(count) % ARRAY_SIZE;
		p.y = mix.get(count) / ARRAY_SIZE;
		count++;
		
		return p;
	}
	
	private void iterateScattered()
	{
		final Timer timer = new Timer(20, null);
		timer.addActionListener(new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				Point p = getRandomPoint();
				grid[p.y][p.x] = true;
				repaint();
				
				if(count >= ARRAY_SIZE*ARRAY_SIZE)
					timer.stop();
			}
		});
		timer.start();
	}
	
	@Override
	public void paint(Graphics g)
	{
		Graphics2D g2d = (Graphics2D) g;
		g2d.setColor(Color.GRAY);

		for(int r = 0; r < ARRAY_SIZE; r++)
			for(int c = 0; c < ARRAY_SIZE; c++)
				if(grid[r][c])
					g2d.fillRect(c*CELL_SIZE, r*CELL_SIZE, CELL_SIZE, CELL_SIZE);
	}
	
	public static void main(String[] args)
	{
		JFrame frame = new JFrame("Test");
		LoopInterationOrderTest test = new LoopInterationOrderTest();
		frame.setContentPane(test);
		frame.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyPressed(KeyEvent e)
			{
				int code = e.getKeyCode();
				
				if(code == KeyEvent.VK_ESCAPE)
					System.exit(0);
				if(code == KeyEvent.VK_P)
					test.iterateScattered();
			}
		});
		frame.pack();
		frame.setLocation(4200, 975);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	}
}
