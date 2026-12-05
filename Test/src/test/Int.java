package test;

public class Int
{
	private int val;
	
	public Int(int val)
	{
		this.val = val;
	}
	
	/**
	 *  Increment by 1
	 */
	public void inc()
	{
		val++;
	}
	
	public int get()
	{
		return val;
	}
}
