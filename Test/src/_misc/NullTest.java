package _misc;

@SuppressWarnings("null")
public class NullTest
{
	public static void equals()
	{
		String s = null;

		if(s == null) System.out.println("yep");
		if(s.equals(null)) System.out.println("mhm");
	}
	
	public static void forEach()
	{
		String[] ss = {null, null, null};
		for(String s: ss)
			System.out.println(s);
	}
	
	public static void main(String[] args)
	{
//		equals();
//		forEach();
	}
}
