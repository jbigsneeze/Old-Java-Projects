package math;

public class NumberCrunch
{
	public static void repeatNum() throws InterruptedException
	{
		int i = 0;
		while(true)
		{
			int numToRepeat = 4;
			System.out.println((i / 2) % numToRepeat);
			i++;
			
			Thread.sleep(100);
		}
	}

	public static void round()
	{
//		double d = 2.9;
//		int i = (int) Math.round(d);
//		
//		System.out.println(i);
		System.out.println(25 / 2);
	}

	public static void trig()
	{
		//params: (y,x) not (x,y)
		System.out.println(Math.toDegrees(Math.atan2(5,-5)));
	}

	public static void polarToCartesian(int mag, double angleDeg)
	{
		double x = mag * Math.cos(Math.toRadians(angleDeg));
		double y = mag * Math.sin(Math.toRadians(angleDeg));
		System.out.println("x: " + x + "\ny: " + y);
	}
	
	public static void charIntTest()
	{
		//int to char
//		int n = 5;
//		char c = (char) (n + 48);
//		System.out.println(c);
		
		//char to int
		char c = '4';
		int n = c - 48;
		System.out.println(n);
	}
	
	public static void arrayScan(int r, int c)
	{
		for(int r1 = r - 1; r1 < r + 2; r1++)
		{
			for(int c1 = c - 1; c1 < c + 2; c1++)
			{
				boolean notCenterCell = !((c1 == c) && (r1 == r));
				if(notCenterCell) System.out.print(" " + r1 + c1);
				else System.out.print("   ");
			}
			System.out.println();
		}
	}
	
	public static double[] circleLineIntersect(double x1, double y1, double x2, double y2,
		double rad, double cx, double cy)
	{
		//Adjusting for any x or y shift due to the fact that the below formulae are
		//only valid for a circle at (0, 0). Once the intersections are calculated,
		//they are re-adjusted for any said shift.
		x1 -= cx;
		x2 -= cx;
		y1 -= cy;
		y2 -= cy;
		
		double dx = x2 - x1;
		double dy = y2 - y1;
		double dr = Math.hypot(dx, dy);
		double det = x1*y2 - x2*y1;
		double dis = rad*rad*dr*dr - det*det;

		double xIntersect1 = (det*dy + signum(dy)*dx*Math.sqrt(dis))/(dr*dr) + cx;
		double xIntersect2 = (det*dy - signum(dy)*dx*Math.sqrt(dis))/(dr*dr) + cx;
		double yIntersect1 = (-det*dx + Math.abs(dy)*Math.sqrt(dis))/(dr*dr) + cy;
		double yIntersect2 = (-det*dx - Math.abs(dy)*Math.sqrt(dis))/(dr*dr) + cy;

		System.out.println("the x-intersects are " + xIntersect1 + " and " + xIntersect2);
		System.out.println("the y-intersects are " + yIntersect1 + " and " + yIntersect2);
		System.out.println();
		
		double[] coords = {xIntersect1, yIntersect1, xIntersect2, yIntersect2};
		return coords;
	}
	
	private static int signum(double arg)
	{
		if(arg < 0) return -1;
		else return 1;
	}
	
	public static void main(String[] args)
	{
//		circleLineIntersect(2, 9, 17, 14, 5, 10, 10);
//		charIntTest();
		trig();
	}
}