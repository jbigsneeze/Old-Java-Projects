package _misc;

public class ThreadTest
{
	public static void join() throws InterruptedException
	{
		Thread t1 = new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				int n = 0;
				while(true)
				{
					System.out.println(n+=2);
					try {Thread.sleep(250);} catch (InterruptedException e) {}
				}
			}
		});
		t1.start();
		
		t1.join();
		System.out.println("I will never print!");
	}
	
	public static void main(String[] args) throws InterruptedException
	{
		Thread t = new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				try
				{
					Thread.sleep(1000000);
				}
				catch (InterruptedException e)
				{
					System.out.println("interrupted!");
				}
				
				System.out.println("next thing");
			}
		});
		t.start();
		
		Thread.sleep(3000);
		t.interrupt();
	}
}
