package _misc;

public class Time
{
	public static void main(String[] args)
	{
		String word = "";
		long startTime = System.nanoTime();
		
		for(int i = 0; i < 50000; i++)
		{
			word = word + "~";
		}
		
		long endTime = System.nanoTime();
		
		System.out.printf("time elapsed: %.3f sec", (endTime - startTime)/1000000000.0);
		System.out.printf("\ntime elapsed: %.0f ms", (endTime - startTime)/1000000.0);
	}
}