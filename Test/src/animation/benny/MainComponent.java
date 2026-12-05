package animation.benny;

public class MainComponent
{
	public static final int WIDTH = 800;
	public static final int HEIGHT = 600;
	public static final String TITLE = "3D Engine";
	public static final double FRAME_CAP = 5000.0;
	private boolean isRunning;
	private Game game;

	public MainComponent()
	{
		isRunning = false;
		game = new Game();
	}

	public void start()
	{
		if(isRunning)
			return;
		run();
	}

	public void stop()
	{
		if(!isRunning)
			return;
		isRunning = false;
	}

	private void run()
	{
		isRunning = true;
		
		int frames = 0;
		long timeCounter = 0;
		
		final double frameTime = 1.0 / FRAME_CAP;
		
		long lastTime = Time.getTime();
		double unProcessedTime = 0;
		
		while(isRunning)
		{
			boolean render = false;

			long startTime = Time.getTime();
			long passedTime = startTime - lastTime;
			lastTime = startTime;

			unProcessedTime += passedTime / (double)Time.SECOND;
			timeCounter += passedTime;

			while(unProcessedTime > frameTime)
			{
				render = true;
				unProcessedTime -= frameTime;
				
				if(Window.isCloseRequested())
					stop();
				
				Time.setDelta(frameTime);
				
				game.input();
				game.update();
				
				if(timeCounter >= Time.SECOND)
				{
					System.out.println(frames);
					frames = 0;
					timeCounter = 0;
				}
			}
			if(render)
			{
				render();
				frames++;
			}
			else
			{
				try
				{
					Thread.sleep(1);
				}
				catch (InterruptedException e)
				{
					e.printStackTrace();
				}
			}
		}
		cleanUp();
	}

	private void render()
	{
		game.render();
		Window.render();
	}

	private void cleanUp()
	{
		Window.dispose();
	}

	public static void main(String[] args)
	{
		Window.createWindow(WIDTH, HEIGHT, TITLE);
		MainComponent mc = new MainComponent();
		mc.start();
	}
}
