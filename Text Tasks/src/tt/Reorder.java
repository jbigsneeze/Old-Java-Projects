package tt;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Reorder
{
	private static ArrayList<String> read(String path)
	{
		File textFile = new File(path);
		Scanner reader;
		try
		{
			reader = new Scanner(textFile);
		}
		catch (FileNotFoundException e)
		{
			reader = new Scanner("");
			e.printStackTrace();
		}
		ArrayList<String> plan = new ArrayList<>();
		while(reader.hasNextLine())
		{
			plan.add(reader.nextLine());
		}
		reader.close();
		return plan;
	}
	
	private static ArrayList<String> reOrderBibleReferences(ArrayList<String> plan)
	{
		for(int i = 0; i < plan.size(); i++)
		{
			String line = plan.get(i);
			int index = line.indexOf('-') + 2;
			String day = line.substring(0, index);
			String refs = line.substring(index, line.length());
			String refNT = refs.substring(0, refs.indexOf(";"));
			String refsOT = refs.substring(refs.indexOf(";") + 2);
			line = day + refsOT + "; " + refNT;
			plan.set(i, line);
		}
		
		return plan;
	}

	private static ArrayList<String> removeGospels(ArrayList<String> plan)
	{
		int count = 0;
		for(int i = 0; i < plan.size(); i++)
		{
			String line = plan.get(i);
			String[] refs = line.split(";");
			boolean matt = refs[2].startsWith(" Matt");
			boolean mark = refs[2].startsWith(" Mark");
			boolean luke = refs[2].startsWith(" Luke");
			boolean john = refs[2].startsWith(" John");
			if(matt || mark || luke || john)
			{
				count++;
				line = refs[0] + ";" + refs[1] + ";";
				plan.set(i, line);
			}
		}
		System.out.println("Days without gospels: " + count + '\n');
		return plan;
	}
	
	public static void main(String[] args)
	{
		ArrayList<String> plan = read("C:\\users\\joshua\\documents\\Bible reading plan.txt");
		plan = removeGospels(plan);
		
		for(int i = 0; i < plan.size(); i++)
		{
			System.out.println(plan.get(i));
		}
		
	}
}