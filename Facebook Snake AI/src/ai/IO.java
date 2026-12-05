package ai;

import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

import javax.swing.JOptionPane;

import testing.DirectRobot;

public class IO
{
	public static final int FIELD_RGB = -1118482;
	public static final int SNAKE_RGB = -11184760;
	public static final double SQUARE_SIZE = 888 / 64.0; //TODO allow for any zoom level
	
	private static Robot robot;
	private static DirectRobot drobot;
	private static Point origin = new Point(-1, -1);
	
	static
	{
		robot = null;
		try	{
			robot = new Robot();
		} catch (AWTException e) {
			JOptionPane.showMessageDialog(null, "Insufficient permissions to create robot.");
			System.exit(1);
		}
		
		GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
		try
		{
			drobot = new DirectRobot(ge.getDefaultScreenDevice());
		}
		catch (HeadlessException e)
		{
			e.printStackTrace();
		}
		catch (AWTException e)
		{
			e.printStackTrace();
		}
	}
	
	static void findOrigin()
	{
		BufferedImage snip = robot.createScreenCapture(
			new Rectangle(0, 0, 500, 700));
		
		for(int x = snip.getWidth() - 1; x >= 0; x--)
		{
			if(snip.getRGB(x, snip.getHeight() - 1) != FIELD_RGB)
			{
				origin.x = x + 1;
				break;
			}
		}
		if(origin.x == -1)
			originError();

		for(int y = snip.getHeight() - 1; y >= 0; y--)
		{
			if(snip.getRGB(origin.x, y) != FIELD_RGB)
			{
				origin.y = y + 1;
				break;
			}
		}
		if(origin.y == -1)
			originError();
	}
	
	private static void originError()
	{
		JOptionPane.showMessageDialog(null,
			"Could not find the upper left corner of the Snake play area." 
			+ "Be sure to set browser zoom to 175%.");
		System.exit(1);
	}
	
	static int getColor(int x, int y)
	{
		long start = System.currentTimeMillis();
		
		int n = drobot.getRGBPixel(getPixelX(x), getPixelY(y));
		
		System.out.printf("%d\n", (System.currentTimeMillis()-start));

		return n;
	}
	
	private static int getPixelX(int x)
	{
		int pixel = origin.x;
		pixel += (SQUARE_SIZE / 2) + (x * SQUARE_SIZE);
		return pixel;
	}
	
	private static int getPixelY(int y)
	{
		int pixel = origin.y;
		pixel += (SQUARE_SIZE / 2) + (y * SQUARE_SIZE);
		return pixel;
	}
	
	static void returnFocus()
	{
		Point p = MouseInfo.getPointerInfo().getLocation();
		robot.mouseMove(origin.x, origin.y);
		robot.mousePress(InputEvent.BUTTON1_MASK);
		robot.mouseRelease(InputEvent.BUTTON1_MASK);
		robot.mouseMove(p.x, p.y);
	}
	
	static void pressArrowKey(int dir)
	{
		int keycode = -1;
		if     (dir == 0) keycode = KeyEvent.VK_UP;
		else if(dir == 1) keycode = KeyEvent.VK_LEFT;
		else if(dir == 2) keycode = KeyEvent.VK_DOWN;
		else if(dir == 3) keycode = KeyEvent.VK_RIGHT;
		robot.keyPress(keycode);
		robot.keyRelease(keycode);
	}
}
