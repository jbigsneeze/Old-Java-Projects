package _misc;

import java.awt.Rectangle;
import java.util.ArrayList;

public class BitwiseOperators
{
	public static int rectangleCode(double x, double y)
	{
		Rectangle r = new Rectangle(10, 10, 10, 10);

		return r.outcode(x, y);
	}

	public static ArrayList<Integer> parseOutcode(int code)
	{
		class JoshArrayList<E> extends ArrayList<E>
		{
			private static final long serialVersionUID = 1L;

			@Override
			public String toString()
			{
				String s1 = super.toString();
				String s2 = "";
				if(s1.contains("2")) {s2 += "top ";}
				if(s1.contains("8")) {s2 += "bottom ";}
				if(s1.contains("1")) {s2 += "left ";}
				if(s1.contains("4")) {s2 += "right ";}
				if(s1.contains("0")) {s2 = "inside ";}
				return s2;
			}
		}
		final ArrayList<Integer> nums = new JoshArrayList<>();
		class FindNums
		{
			int remainder = -1;
			void findNums(int num)
			{
				if(num < 1 && remainder == -1) {
					nums.add(num);
					return;
				}
				if(num < 1) return;
				if(isPowerOf2(num)) {
					nums.add(num);
					return;
				}
				int max = 1;
				while(max * 2 < num) {max *= 2;}
				nums.add(max);
				remainder = num - max;
				findNums(remainder);
			}
			boolean isPowerOf2(int num)
			{
				if(num == 1) return true;
				if(num == 0) return false;
				if(num % 2 == 1) return false;
				return isPowerOf2(num / 2);
			}
		}
		new FindNums().findNums(code);
		return nums;
	}

	public static void main(String[] args)
	{
		System.out.println(parseOutcode(rectangleCode(15,15)));
	}
}