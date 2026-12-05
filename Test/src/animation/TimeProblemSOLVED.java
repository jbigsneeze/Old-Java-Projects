package animation;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

public class TimeProblemSOLVED
{	
	public static void sleepThread()
	{
		Thread thread = new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				try
				{
					Thread.sleep(Long.MAX_VALUE);
				}
				catch (InterruptedException e)
				{
					e.printStackTrace();
				}
			}
		});
		thread.setDaemon(true);
		thread.start();
	}
	
	public static void main(String[] args)
	{
		//without this, the Timer cannot fire events quicker than the system's
		//interrupt period, which defaults to 15ms
		sleepThread();
		
		final int period = 5;
		Timer timer = new Timer(period, new ActionListener()
		{
			final double nanosPerMil = 1000000;
			long lastTime = System.nanoTime();
			
			@Override
			public void actionPerformed(ActionEvent e)
			{
				long currentTime = System.nanoTime();
				long elapsedTime = currentTime - lastTime;
				lastTime = currentTime;

				System.out.printf("%.4f ms\n", elapsedTime / nanosPerMil);
			}
		});
//		timer.setCoalesce(false);
		timer.start();
		
		//keep this thread alive
		for(;;){}
	}
}