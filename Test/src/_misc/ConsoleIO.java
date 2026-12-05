package _misc;

import java.util.Scanner;

public class ConsoleIO
{
	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int n = kb.nextInt();
		kb.nextLine(); // NECESSARY! THIS LINE CURES HEADACHES GUARANTEED.
		System.out.print("Enter some text: ");
		String s = kb.nextLine();

		kb.close();
	}
}