package ai;

import java.awt.AWTException;
import java.awt.Point;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.LinkedList;

public class SnakeAI
{
	//ms for the snake to travel 1 unit -- measured and averaged
	//public static final double TIME_UNIT = 62.579;
	public static final int W = 64;
	public static final int H = 32;

	//north: 0
	//west:  1
	//south: 2
	//east:  3
	private int dir; //TODO smart direction detection instead of assuming
	private LinkedList<Point> snake = new LinkedList<>();
	private Robot robot;
	
	private SnakeAI() throws AWTException
	{
		@SuppressWarnings("unused")
		UI ui = new UI(this);
		robot = new Robot();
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

	private void calibrate()
	{
		int px = 1;
		int py = 1;
		System.out.println("Go to (1, 1) to calibrate");
		while(true)
		{
			if(IO.getColor(px, py) == IO.SNAKE_RGB)
			{
				dir = 2;
				IO.pressArrowKey(dir);
				snake.addFirst(new Point(px, py));
				System.out.println("Calibrated");
				return;
			}
		}
	}

	private void steer(Point head)
	{
		int buffer = 1;
		boolean up    = dir == 0 && head.y == 0 + buffer;
		boolean left  = dir == 1 && head.x == 0 + buffer;
		boolean down  = dir == 2 && head.y == H - (1 + buffer);
		boolean right = dir == 3 && head.x == W - (1 + buffer);
		if(up || left || down || right)
		{
			dir++;
			dir %= 4;
			IO.pressArrowKey(dir);
			System.out.println("turning");
		}
	}

	private void update(Point head, Point d)
	{
		snake.addFirst(new Point(head.x + d.x, head.y + d.y));
		snake.removeLast();

		steer(snake.peekFirst());
	}

	void run_test()
	{
		long startTime = System.nanoTime();
		robot.keyPress(KeyEvent.VK_SHIFT);
		long endTime = System.nanoTime();
		robot.keyRelease(KeyEvent.VK_SHIFT);
		
		System.out.printf("time: %.6fs\n", (endTime - startTime)/1000000000.0);
	}
	
	void run()
	{
		IO.findOrigin();
		IO.returnFocus();
		calibrate();

		Point head, d;
		boolean thereYet;
//		int count = 0;
		while(true)
		{
//			count++;
			head = snake.peekFirst();
			d = convertDir();
			
			int color = IO.getColor(head.x + d.x, head.y + d.y); // SLOW
			
			thereYet = color == IO.SNAKE_RGB;
			if(thereYet)
			{
				update(head, d);
//				System.out.println(count);
//				count = 0;
			}
		}
	}

	public static void main(String[] args) throws AWTException
	{
		@SuppressWarnings("unused")
		SnakeAI s = new SnakeAI();
	}
}