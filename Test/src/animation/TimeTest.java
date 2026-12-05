package animation;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.TimerTask;

public class TimeTest
{
	private static long lastTime;
	private static final int TIME_BETWEEN_FRAMES = 5;

	public static void swingTimerTime()
	{
		new javax.swing.Timer(TIME_BETWEEN_FRAMES, new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				increment(System.nanoTime());
			}
		}).start();
	}

	public static void utilTimerTime()
	{
		java.util.Timer t = new java.util.Timer();
		t.schedule(new TimerTask()
		{
			@Override
			public void run()
			{
				increment(System.nanoTime());
			}
		}, 0, TIME_BETWEEN_FRAMES);
	}

	public static void threadSleepTime()
	{
		new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				while(true)
				{
					increment(System.nanoTime());
					try
					{
						Thread.sleep(TIME_BETWEEN_FRAMES);
					}
					catch (InterruptedException e)
					{
						e.printStackTrace();
					}
				}
			}
		}).start();
	}

	/**
	 * @param sleepBetweenTimes Whether or not processor time is used in the while loop between increments.
	 * There is a problem with this approach--sleeping thus introduces irregularity in the loop.
	 * If !sleep, repeated calls to System.nanoTime() without any delay wastes CPU usage (see 
	 * Task Manager when this occurs)
	 */
	public static void bruteForceTime(boolean sleepBetweenTimes)
	{
		new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				long lastTime = System.nanoTime();

				while(true)
				{
					long startTime = System.nanoTime();
					if(startTime >= lastTime + TIME_BETWEEN_FRAMES * 1000000)
					{
						increment(startTime);
						lastTime = startTime;
						
//						try
//						{
//							Thread.sleep(1);
//						}
//						catch (InterruptedException e)
//						{
//							e.printStackTrace();
//						}
					}
				}
			}
		}).start();
	}

	public static void increment(long time)
	{
		long passedTime = time - lastTime;
		lastTime = time;
		System.out.printf("%.4f \n", passedTime / 1000000.0);
	}

	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		new javax.swing.JFrame();
		bruteForceTime(false);
	}
}
