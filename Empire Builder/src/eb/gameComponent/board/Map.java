package eb.gameComponent.board;

import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import eb.Player;

public final class Map
{
	public static final int NODE_COLS = 62;
	public static final int NODE_ROWS = 35;
	
	private static Thread mainThread = Thread.currentThread();
	private static MilePost[][] map = new MilePost[NODE_ROWS][NODE_COLS];
	private static MilePost selectedNode;
	private static ArrayList<Point> smallCities;
	private static ArrayList<Point> mediumCities;
	private static ArrayList<Point> majorCities;
	private static ActionListener listener = new ActionListener()
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			selectedNode = (MilePost) e.getSource();
			Point p = selectedNode.getCoords();
			System.out.println(p);
			
			mainThread.interrupt();
		}
	};
	
	private static ArrayList<Point> readDataFile(String path) throws FileNotFoundException
	{
		ArrayList<Point> pts = new ArrayList<>();
		Scanner scanner = new Scanner(new File(path));
		while(scanner.hasNextLine())
		{
			String line = scanner.nextLine();
			String[] data = line.split(",");
			Point pt = new Point(Integer.parseInt(data[0]), Integer.parseInt(data[1]));
			pts.add(pt);
			if(data.length == 4)
			{
				MilePost mp = map[pt.y][pt.x];
				mp.setName(data[2]);
				mp.setCitySize(Integer.parseInt(data[3]));
			}
		}
		scanner.close();
		return pts;
	}
	
	public static void setupMap() throws FileNotFoundException
	{
		for(int x = 0; x < NODE_COLS; x++)
			for(int y = 0; y < NODE_ROWS; y++)
				map[y][x] = new MilePost(x, y);
		
		ArrayList<Point> toTrim = readDataFile("resources/data/trimmed nodes.txt");
		for(Point p: toTrim)
			map[p.y][p.x].setVisible(false);
		
		ArrayList<Point> mountains = readDataFile("resources/data/mountains.txt");
		for(Point p: mountains)
			map[p.y][p.x].setMountain(true);

		smallCities = readDataFile("resources/data/small cities.txt");
		mediumCities = readDataFile("resources/data/medium cities.txt");
		majorCities = readDataFile("resources/data/major cities.txt");
	}
	
	static ArrayList<Point> getCities(int size)
	{
		if(size == 1) return smallCities;
		if(size == 2) return mediumCities;
		if(size == 3) return majorCities;
		return null;
	}
	
	public /*TODO visibility*/ static MilePost[][] getMap()
	{
		return map;
	}

	private static void setMapEnabled(boolean enable)
	{
		for(int x = 0; x < NODE_COLS; x++)
			for(int y = 0; y < NODE_ROWS; y++)
			{
				if(enable)
					map[y][x].addActionListener(listener);
				else
					map[y][x].removeActionListener(listener);
			}
	}
	
	public static void buildTrack(Player player)
	{
		setMapEnabled(true);
		
		try
		{
			Thread.sleep(1000000000000000000L);
		} catch (InterruptedException e) {}
		
		System.out.println("all done");
		
		setMapEnabled(false);
	}
}