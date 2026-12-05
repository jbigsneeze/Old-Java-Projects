package test;

public class ThreadTest
{
	public static void sleep(long millis)
	{
		try
		{
			Thread.sleep(millis);
		}
		catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	private volatile static long lnum = 0;
	
	private static SelfStoppingThread startThread()
	{
		SelfStoppingThread t = new SelfStoppingThread()
		{
			@Override
			void doRun()
			{
				for(int i = 0; i < 10000; i++)
				{
					for(int j = 0; j < 10000; j++)
					{
						for(int k = 0; k < 10000; k++)
						{
							lnum += Math.sqrt((i % 2)*j + k);
						}
					}
				}
			}
		};
		
		t.start();
		return t;
	}
	
	private static void testSelfStoppingThread()
	{
		SelfStoppingThread t = startThread();
		
		try
		{
			Thread.sleep(3000);
		}
		catch (InterruptedException e)
		{
			e.printStackTrace();
		}
		
		System.out.println(lnum);
		t.stopSelf();
	}
	
	private static void testThreadJoin() throws InterruptedException
	{
		final int numCells = 4;
		System.out.println("Ready to start.");
		////////////////////////////////////////////////////////////////
		
		Thread[][] threadPool = new Thread[numCells][numCells];
		
		for(Int y = new Int(0); y.get() < numCells; y.inc())
		{
			for(Int x = new Int(0); x.get() < numCells; x.inc())
			{
				threadPool[y.get()][x.get()] = new Thread(new Runnable()
				{
					int xx = x.get();
					int yy = y.get();
					
					@Override
					public void run()
					{
						System.out.println("Thread " + (yy*numCells + xx) + " started.");
						sleep(2000);
						System.out.println("Thread " + (yy*numCells + xx) + " done.");
					}
				});
				threadPool[y.get()][x.get()].start();
			}
		}

		for(int i = 0; i < numCells*numCells; i++)
		{
			threadPool[i/numCells][i%numCells].join();
		}
		
		////////////////////////////////////////////////////////////////
		System.out.println("All done.");
	}
	
	private static void reuseThread()
	{
		Thread t = new Thread(new Runnable()
		{
			
			@Override
			public void run()
			{
				System.out.println("First run");
			}
		});
		
		t.start();
		sleep(1500);
		t.start();
	}
	
	public static void main(String[] args) throws InterruptedException
	{
		testThreadJoin();
	}
}
