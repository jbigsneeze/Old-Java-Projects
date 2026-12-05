package _misc;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Calendar;
import java.util.Scanner;

public class FileIO
{
	public static void writeTo(String path, String text) throws FileNotFoundException
	{
		File f = new File(path);
		PrintWriter out = new PrintWriter(f);
		out.println(text);
		out.close();
	}
	
	public static void readFrom(String path) throws FileNotFoundException
	{
		Scanner s = new Scanner(new File(path));
		while(s.hasNext())
		{
			System.out.println(s.nextLine());
		}
		s.close();
	}
	
	public static void main(String[] args)
	{
//		readFrom("C:\\Users\\josh\\Documents\\Fall 2015\\COM S 228\\test file.txt");
		
		
		String path = "C:\\Users\\Joshua\\Desktop\\Snapshot\\";
		String fileName = "20000121_191745.jpg";
		File file = new File(path + fileName);
		System.out.println(file.exists());
		Calendar calendar = Calendar.getInstance();
		calendar.set(2018, 4 -1, 15, 19, 26);
		file.setLastModified(calendar.getTimeInMillis());
	}
}