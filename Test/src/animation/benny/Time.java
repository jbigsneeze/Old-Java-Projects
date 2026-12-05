package animation.benny;

public class Time
{
	public static final long SECOND = 1000000000L;
	/**
	 * Time between frames
	 */
	private static double delta;
	
	public static long getTime()
	{
		return System.nanoTime();
	}

	public static double getDelta()
	{
		return delta;
	}

	public static void setDelta(double delta)
	{
		Time.delta = delta;
	}
}
