package _misc;


public class StringFun
{
	public static void format()
	{
		String s = String.format("%d is a nice number", 26);
		System.out.println(s);
	}
	
	public static void asdf(int a, int s, int d, int f)
	{
		System.out.println(a+","+s+","+d+","+f);
	}
	
	public static Integer convertToInt(String s)
	{
		if(s.contains("/"))
		{
			int num1 = Integer.parseInt(s.substring(0, s.indexOf("/")));
			int num2 = Integer.parseInt(s.substring(s.indexOf("/") + 1));
			return num1 / num2;
		}
		if(s.contains("*"))
		{
			int num1 = Integer.parseInt(s.substring(0, s.indexOf("*")));
			int num2 = Integer.parseInt(s.substring(s.indexOf("*") + 1));
			return num1 * num2;
		}
		return Integer.parseInt(s);
	}
	
	public static void main(String[] args)
	{
		format();
		
//		String text = "jASDFshua aarASDFn";
//		text = text.replaceAll("ASDF", "o");
//		
//		int FRAME_WIDTH = 800;
//		int FRAME_HEIGHT = 600;
//		text = "w/4,h-11*36,w/2,36";
//
//		text = text.replaceAll("w", Integer.toString(FRAME_WIDTH));
//		text = text.replaceAll("h", Integer.toString(FRAME_HEIGHT));
//		
//		Scanner s = new Scanner(text);
//		s.useDelimiter(",");
//		String numString = s.next();
//		System.out.println(numString);
//		Integer num = Integer.getInteger(numString);
//		
//		System.out.println("text: " + text);
//		System.out.println("number: " + num);
//		
//		s.close();
		
//		String s = "800/4";
//
//		System.out.println(convertToInt(s));
//		int w = 800, h = 600;
//		asdf(0,h-36,w/2-36,36);
//		asdf(w/2+36,h-36,w/2-36,36);
//		asdf(0,0,36,h);
//		asdf(w-36,0,36,h);
//		asdf(0,0,w/2-36,36);
//		asdf(w/2+36,0,w/2-36,36);
//		asdf(0,h-36,w/2-36,36);
//		asdf(0,h-2*36,w/4,36);
//		asdf(w-w/4,h-2*36,w/4,36);
//		asdf(w/4,h-5*36,w/2,36);
//		asdf(0,h-8*36,w/4,36);
//		asdf(w-w/4,h-8*36,w/4,36);
//		asdf(w/4,h-11*36,w/2,36);
	}	
}