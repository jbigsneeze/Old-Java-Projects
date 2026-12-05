package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
//import java.awt.image.BufferedImage;

public class Platform
{
	private HitBox hitbox;
	//	private BufferedImage img;

	public Platform(int left, int top, int width, int height)
	{
		hitbox = new HitBox(left, top, width, height, false);
	}

	public HitBox getHitBox()
	{
		return hitbox;
	}

	public static ArrayList<Platform> readMap(String path) throws FileNotFoundException
	{
		ArrayList<Platform> map = new ArrayList<>();
		File mapFile = new File(path);
		Scanner mapReader = null;
		mapReader = new Scanner(mapFile);

		String line = null;
		while(mapReader.hasNextLine())
		{
			line = mapReader.nextLine();
			Scanner lineReader = new Scanner(line);
			lineReader.useDelimiter(",");

			int left, top, width, height;
			try
			{
				left = lineReader.nextInt();
				top = lineReader.nextInt();
				width = lineReader.nextInt();
				height = lineReader.nextInt();
				map.add(new Platform(left, top, width, height));
			}
			catch(InputMismatchException e)
			{
				continue;
			}
			lineReader.close();
		}
		mapReader.close();
		return map;
	}
}