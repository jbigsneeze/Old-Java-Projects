package math;

import java.util.Scanner;

public class Quadratic
{
	public static void main(String[] args)
	{
		double a, b, c;  // ax^2 + bx + c = 0
		Scanner in = new Scanner(System.in);

		System.out.print("Enter the coefficient of x squared: ");
		a = in.nextDouble();
		System.out.print("Enter the coefficient of x: ");
		b = in.nextDouble();
		System.out.print("Enter the constant: ");
		c = in.nextDouble();
		in.close();

		// Use the quadratic formula to compute the roots.
		// Assumes a positive discriminant.

		double discriminant = b * b - (4 * a * c);
		double root1 = ((-b) + Math.sqrt(discriminant)) / (2 * a);
		double root2 = ((-b) - Math.sqrt(discriminant)) / (2 * a);

		System.out.println("Root #1: " + root1);
		System.out.println("Root #2: " + root2);
	}
}