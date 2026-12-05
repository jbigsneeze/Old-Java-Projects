package animation.benny;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.WindowConstants;

public class Window
{
	private static JFrame frame = new JFrame();
	private static boolean closeRequested = false;
	private static WindowAdapter wa = new WindowAdapter()
	{
		@Override
		public void windowClosing(WindowEvent e)
		{
			closeRequested = true;
		}
	};
	
	public static void createWindow(int width, int height, String title)
	{
		frame.setSize(width, height);
		frame.setTitle(title);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.addWindowListener(wa);
		frame.setVisible(true);
	}
	
	public static void render()
	{
		
	}
	
	public static void dispose()
	{
		
	}
	
	public static boolean isCloseRequested()
	{
		return closeRequested;
	}
	
	public static int getWidth()
	{
		return frame.getWidth();
	}
	
	public static int getHeight()
	{
		return frame.getHeight();
	}
	
	public static String getTitle()
	{
		return frame.getTitle();
	}
}
