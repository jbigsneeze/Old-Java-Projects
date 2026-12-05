package _misc;

import java.io.File;
import java.util.Arrays;
import java.util.List;

public class Cloner 
{
	public static Object[] cloneArray(Object[] objs)
	{
		List<Object> al = Arrays.asList(objs);
		Object[] objs2 = al.toArray();
		
		return objs.clone();
	}

	public Object deepClone(Object toClone)
	{
		Object[] objs = {toClone};
		
		return super.clone();
	}
	
	public static void main(String[] args)
	{
		@SuppressWarnings("unused")
		class Dummy implements Cloneable
		{
			int primitive0;
			boolean primitive1;
			String obj0;
			File obj1;
			
			Dummy(int n, boolean b, String s, File f)
			{
				primitive0 = n;
				primitive1 = b;
				obj0 = s;
				obj1 = f;
			}
			
			int getInt()
			{
				return primitive0;
			}
			
			boolean getBoolean()
			{
				return primitive1;
			}
			
			String getString()
			{
				return obj0;
			}
			
			File getFile()
			{
				return obj1;
			}
		}
		
		Cloner cloner = new Cloner();
		Dummy d0 = new Dummy(0, false, "a", new File("C:/Users/Joshua/Documents"));
		Dummy d1 = (Dummy) cloner.deepClone(d0);
		
		System.out.println(d0 == d1);
		System.out.println(d0.primitive0 == d1.primitive0);
		
//		Point p1 = new Point(1,2);
//		System.out.println(p1 == new Point(1,2));
//		System.out.println(p1.equals(new Point(1,2)));
	}
}
