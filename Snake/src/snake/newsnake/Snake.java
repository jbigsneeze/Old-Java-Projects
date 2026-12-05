package snake.newsnake;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.util.LinkedList;
import java.util.Random;

import javax.swing.JPanel;

public final class Snake extends JPanel
{
	public static final int PANEL_WIDTH = 888;
	public static final int PANEL_HEIGHT = 444;
	public static final double SQUARE_SIZE = 888 / 64.0;

	private volatile int dir, growthCount = 0, delay = 200;//62;
	private volatile boolean isRunning = false;
	private volatile boolean alive = true;
	private volatile Point apple = new Point();
	private volatile LinkedList<Point> snake = new LinkedList<>();
	private LinkedList<Integer> keyStrokes = new LinkedList<>();
	
	Snake()
	{
		snake.addFirst(new Point(31, 31));
		snake.addLast( new Point(32, 31));
		snake.addLast( new Point(33, 31));
		snake.addLast( new Point(34, 31));
		snake.addLast( new Point(35, 31));
		snake.addLast( new Point(36, 31));
		snake.addLast( new Point(37, 31));
		snake.addLast( new Point(38, 31));
		
		tossApple();
		
		setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
		setBackground(new Color(238, 238, 238));
	}
	
	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		
		g2d.setColor(Color.BLACK);
		g2d.drawRect(0, 0, PANEL_WIDTH - 1, PANEL_HEIGHT - 1);

		g2d.setColor(Color.RED);
		g2d.fillRect((int) (apple.x * SQUARE_SIZE), (int) (apple.y * SQUARE_SIZE),
			(int) SQUARE_SIZE - 1, (int) SQUARE_SIZE - 1);
		
		float hue = Color.RGBtoHSB(85, 85, 136, null)[0];
		for(Point p: snake)
		{
			g2d.setColor(Color.getHSBColor(hue += 1.0/500, 1, 1));
			g2d.fillRect((int) (p.x * SQUARE_SIZE), (int) (p.y * SQUARE_SIZE),
				(int) SQUARE_SIZE - 1, (int) SQUARE_SIZE - 1);
		}
		
		if(!alive)
		{
			Font font = new Font("", Font.BOLD, 24);
			g2d.setFont(font);
			g2d.setColor(Color.RED);
			g2d.drawString("Game Over!", PANEL_WIDTH / 2 - 75, PANEL_HEIGHT / 2);
		}
	}

	void run()
	{
		isRunning = true;
		
		while(alive)
		{
			runStep();
			
			try {
				Thread.sleep(delay);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			if(!isRunning)
				return;
		}
	}
	
	private void runStep()
	{
		Point h = snake.peekFirst();

		if(!keyStrokes.isEmpty())
			dir = keyStrokes.removeFirst();
		Point d = convertDir();
		snake.addFirst(new Point(h.x + d.x, h.y + d.y));
		if(growthCount == 0)
			snake.removeLast();
		else
			growthCount--;
		
		if(h.equals(apple))
		{
			tossApple();
			growthCount += 8;
		}
		repaint();
		
		if(isDeathBump())
		{
			alive = false;
			repaint();
		}
	}
	
	void stop()
	{
		isRunning = false;
	}
	
	void steer(int dir)
	{
		//north: 0
		//west:  1
		//south: 2
		//east:  3
		boolean backUp = Math.abs(dir - getPriorDir()) == 2;
		boolean sameDir = dir == getPriorDir();
		if(!backUp && !sameDir)
			keyStrokes.addLast(dir);
	}
	
	private void tossApple()
	{
		Random r = new Random();
		apple = new Point(r.nextInt(64), r.nextInt(32));
		
		if(snake.size() == 64*32)
		{
			//TODO win
		}
		
		if(isSpotOccupied(apple))
			tossApple();
		System.out.println("apple: " + apple);
	}
	
	private boolean isSpotOccupied(Point p)
	{
		for(Point s: snake)
			if(p.equals(s))
				return true;
		return false;
	}
	
	private boolean isDeathBump()
	{
		Point head = snake.peekFirst();
		
		//edge collision
		if(head.x < 0 || head.x > 63 || head.y < 0 || head.y > 31)
			return true;

		//tail collision
		for(int i = 1; i < snake.size(); i++)
			if(head.x == snake.get(i).x && head.y == snake.get(i).y)
				return false;//TODO true;
		
		return false;
	}
	
	private int getPriorDir()
	{
		if(keyStrokes.isEmpty())
			return dir;
		return keyStrokes.peekLast();
	}
	
	private Point convertDir()
	{
		int dx = 0, dy = 0;
		if(dir % 2 == 0)
			dy = dir - 1;
		else
			dx = dir - 2;

		return new Point(dx, dy);
	}
	
	void boost(boolean b)
	{
		if(b)
			delay = 31;
		else
			delay = 62;
	}
	
	boolean isRunning()
	{
		return isRunning;
	}
	
	boolean isAlive()
	{
		return alive;
	}

	class Bot
	{
		private class Node
		{
			private int x, y, dist;
		}
		private Node[][] nodes = new Node[32][64];
		private boolean started = false;
		
		void start()
		{
			started = true;
			fillDistMap();
			try {
				run();
			} catch (InterruptedException e) {}
		}
		
		private void run() throws InterruptedException
		{
			
			while(true)
			{
				while(!snake.get(0).equals(apple))
				{
//					System.out.println("steering");
					steer();
					Thread.sleep(delay/2);
				}
				Thread.sleep(delay/2);
				fillDistMap();
			}
		}
		
		private void steer()
		{
			Point head = snake.get(0);
			int closest = Integer.MAX_VALUE;
			Point closestPt = null;
			for(Point opt: getSteeringOptions())
				if(opt.x >= 0 && opt.x < 64 && opt.y >= 0 && opt.y < 32)
				{
					int dist = nodes[opt.y][opt.x].dist;
					if (dist < closest)
					{
						closest = dist;
						closestPt = opt;
					} 
				}
			
			if(closestPt.y < head.y)
				Snake.this.steer(0);
			if(closestPt.x < head.x)
				Snake.this.steer(1);
			if(closestPt.y > head.y)
				Snake.this.steer(2);
			if(closestPt.x > head.x)
				Snake.this.steer(3);
		}
		
		private Point[] getSteeringOptions()
		{
			Point head = snake.get(0);
			Point neck = snake.get(1);
			Point left = new Point(), forward = new Point(), right = new Point();
			
			if(head.x == neck.x) {
				if(head.y < neck.y) {
					left.x = head.x - 1;
					left.y = head.y;
					forward.x = head.x;
					forward.y = head.y - 1;
					right.x = head.x + 1;
					right.y = head.y;
				}
				else {
					left.x = head.x + 1;
					left.y = head.y;
					forward.x = head.x;
					forward.y = head.y + 1;
					right.x = head.x - 1;
					right.y = head.y;
				}
			}
			else {
				if(head.x < neck.x) {
					left.x = head.x;
					left.y = head.y + 1;
					forward.x = head.x - 1;
					forward.y = head.y;
					right.x = head.x;
					right.y = head.y - 1;
				}
				else {
					left.x = head.x;
					left.y = head.y - 1;
					forward.x = head.x + 1;
					forward.y = head.y;
					right.x = head.x;
					right.y = head.y + 1;
				}
			}
			
			return new Point[] {left, forward, right};
		}
		
		private void fillDistMap()
		{
			for(int x = 0; x < 64; x++)
			for(int y = 0; y < 32; y++)
			{
				nodes[y][x] = new Node();
				nodes[y][x].dist = Integer.MAX_VALUE;
				nodes[y][x].x = x;
				nodes[y][x].y = y;
			}
//			System.out.println("(fillDistMap) bot apple: " + apple);
			Node root = nodes[apple.y][apple.x];
			root.dist = 0;
			LinkedList<Node> queue = new LinkedList<>();
			queue.add(root);
			Node cur;
			while(!queue.isEmpty())
			{
				cur = queue.poll();
				for(int x = cur.x - 1; x <= cur.x + 1; x++)
					for(int y = cur.y - 1; y <= cur.y + 1; y++)
						if(x >= 0 && x < 64 && y >= 0 && y < 32)
							if(!isSpotOccupied(new Point(x,y)))
								if(!(x == cur.x && y == cur.y))
									if(nodes[y][x].dist == Integer.MAX_VALUE)
									{
										nodes[y][x].dist = nodes[cur.y][cur.x].dist + 1;
										queue.add(nodes[y][x]);
									}
			}

//			for(int y = 0; y < 32; y++)
//			{
//				for(int x = 0; x < 64; x++)
//				{
//					if(nodes[y][x].dist == Integer.MAX_VALUE)
//						System.out.print("-- ");
//					else
//						System.out.printf("%2d ", nodes[y][x].dist);
//				}
//				System.out.println();
//			}
//			System.out.println();
		}
		
		boolean isStarted()
		{
			return started;
		}
	}
}