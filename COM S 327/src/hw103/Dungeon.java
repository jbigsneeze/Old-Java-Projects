package hw103;

import java.awt.Point;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class Dungeon
{
	public static final int W = 80;
	public static final int H = 21;
	
	private static char[][] dungeon = new char[W][H];
	private static int[][] hardness = new int[W][H];
	private static Room[] rooms;
	private static int numOfRooms = 0;
	private static Point pc = new Point();
	private static Node[][] nodes = new Node[W][H];

	private static void init(int seed)
	{
		Random r = new Random(seed);
		numOfRooms = r.nextInt(5) + 6;
		rooms = new Room[numOfRooms];
		for(int i = 0; i < rooms.length; i++)
			rooms[i] = new Room();

		for(int x = 0; x < W; x++)
		{
			for(int y = 0; y < H; y++)
			{
				dungeon[x][y] = ' ';
				if(x == 0 || y == 0 || x == W - 1 || y == H - 1)
					hardness[x][y] = 255;
				else
				{
					//rock hardness ranges from 1 to 254
					hardness[x][y] = r.nextInt(253) + 1;
				}
			}
		}
	}

	private static void putRoom(Room r)
	{
		int i, j;
		for(i = r.x; i < r.x + r.width; i++)
		{
			for(j = r.y; j < r.y + r.height; j++)
			{
				dungeon[i][j] = '.';
				hardness[i][j] = 0;
			}
		}
	}

	private static int collides(Room r)
	{
		int x, y;
		for(x = r.x; x < r.x + r.width; x++)
		{
			for(y = r.y; y < r.y + r.height; y++)
			{
				if(dungeon[x][y] == '.')
					return 1;
				if(x > 0 && dungeon[x - 1][y] == '.')
					return 1;
				if(x < 79 && dungeon[x + 1][y] == '.')
					return 1;
				if(y > 0 && dungeon[x][y - 1] == '.')
					return 1;
				if(y < 20 && dungeon[x][y + 1] == '.')
					return 1;
			}
		}
		return 0;
	}

	private static void buildRooms(int seed)
	{
		Random r = new Random(seed);
		// 4 to 13
		rooms[0].width = r.nextInt(9) + 4;
		// 3 to 8
		rooms[0].height = r.nextInt(5) + 3;
		rooms[0].x = r.nextInt(W - 1 - rooms[0].width) + 1;
		rooms[0].y = r.nextInt(H - 1 - rooms[0].height) + 1;
		putRoom(rooms[0]);

		int i;
		for(i = 1; i < numOfRooms; i++)
		{
			int overlap = 1, count = 0;
			while(overlap == 1 && count < 10000)
			{
				count++;

				// 4 to 13
				rooms[i].width = r.nextInt(9) + 4;
				// 3 to 8
				rooms[i].height = r.nextInt(5) + 3;
				rooms[i].x = r.nextInt(79 - rooms[i].width) + 1;
				rooms[i].y = r.nextInt(20 - rooms[i].height) + 1;

				if(collides(rooms[i]) == 0)
					overlap = 0;
			}
			putRoom(rooms[i]);
		}
	}

	private static Point getCenter(int i)
	{
		Point center = new Point();
		center.x = rooms[i].x + rooms[i].width / 2;
		center.y = rooms[i].y + rooms[i].height / 2;
		return center;
	}

	private static void xWalk(int x1, int x2, int y)
	{
		if(x1 > x2)
		{
			int ii;
			for(ii = x1; ii > x2; ii--)
			{
				if(dungeon[ii][y] != '.')
				{
					dungeon[ii][y] = '#';
					hardness[ii][y] = 0;
				}
			}
		}
		else if(x1 < x2)
		{
			int ii;
			for(ii = x1; ii < x2; ii++)
			{
				if(dungeon[ii][y] != '.')
				{
					dungeon[ii][y] = '#';
					hardness[ii][y] = 0;
				}
			}
		}
	}

	private static void yWalk(int y1, int y2, int x)
	{
		if(y1 > y2)
		{
			int ii;
			for(ii = y1; ii > y2; ii--)
			{
				if(dungeon[x][ii] != '.')
				{
					dungeon[x][ii] = '#';
					hardness[x][ii] = 0;
				}
			}
		}
		else if(y1 < y2)
		{
			int ii;
			for(ii = y1; ii < y2; ii++)
			{
				if(dungeon[x][ii] != '.')
				{
					dungeon[x][ii] = '#';
					hardness[x][ii] = 0;
				}
			}
		}
	}

	private static void buildCorridors()
	{
	    int i = 0;
	    for(i = 0; i < numOfRooms - 1; i++)
	    {
		Point c1 = getCenter(i);
		Point c2 = getCenter(i + 1);

		xWalk(c1.x, c2.x, c1.y);
		yWalk(c1.y, c2.y, c2.x);
	    }
	}
	
	private static void placePC(int seed)
	{
		int count = 0;
		//Random r = new Random(seed);
		while(true)
		{
			count++;
			pc.x = 4;//r.nextInt(W - 2) + 1;
			pc.y = 3;//r.nextInt(H - 2) + 1;
			if(dungeon[pc.x][pc.y] != ' ')
				return;
			if(count > 50000)
			{
				System.out.printf("Tried %d times to place PC but could not!\n", count);
				return;
			}
		}
	}

	private static int getWeight(int hardness)
	{
		if(hardness >= 0 && hardness <= 84)
			return 1;
		else if(hardness >= 85 && hardness <= 170)
			return 2;
		else if(hardness >= 171 && hardness <= 254)
			return 3;

		return 255;
	}
	
	private static void tunnelingDijkstra()
	{
		//initialization stuff
		for(int x = 1; x < W - 1; x ++)
			for(int y = 1; y < H - 1; y++)
			{
				nodes[x][y] = new Node();
				nodes[x][y].visited = false;
				nodes[x][y].dist = Integer.MAX_VALUE;
				nodes[x][y].x = x;
				nodes[x][y].y = y;
			}
		Node source = nodes[pc.x][pc.y];
		source.visited = true;
		source.dist = 0;
		
		Node current = source;
		boolean done = false;
		while(!done)
		{
			//for all of current's unvisited neighbors, update distances from edge weights
			for(int x = current.x - 1; x <= current.x + 1; x++)
				for(int y = current.y - 1; y <= current.y + 1; y++)
					if(x >= 1 && x < W - 1 && y >= 1 && y < H - 1)	//only points inside of the map
						if(!(current.x == x && current.y == y))		//only current's neighbors
							if(!nodes[x][y].visited)				//only unvisited
								if(nodes[x][y].dist > current.dist + getWeight(hardness[x][y]))
									nodes[x][y].dist = current.dist + getWeight(hardness[x][y]);
			
			//current = unvisited node with least distance
			Node least = new Node();
			least.dist = Integer.MAX_VALUE;
			done = true;
			for(int x = 1; x < W - 1; x++)
				for(int y = 1; y < H - 1; y++)
				{
					if(!nodes[x][y].visited && nodes[x][y].dist < least.dist)
						least = nodes[x][y];
					if(nodes[x][y].dist > 10000)
						done = false;
				}
			current = least;
			
			current.visited = true;
		}
	}
	
	private static void noTunnelingQueue()
	{
		for(int x = 1; x < W - 1; x ++)
			for(int y = 1; y < H - 1; y++)
			{
				nodes[x][y] = new Node();
				nodes[x][y].visited = false;
				nodes[x][y].dist = Integer.MAX_VALUE;
				nodes[x][y].x = x;
				nodes[x][y].y = y;
			}
		
		Node root = nodes[pc.x][pc.y];
		root.visited = true;
		root.dist = 0;

		Queue<Node> queue = new LinkedList<>();
		queue.add(root);
		
		Node cur;
		while(!queue.isEmpty())
		{
			cur = queue.poll();
			for(int x = cur.x - 1; x <= cur.x + 1; x++)
				for(int y = cur.y - 1; y <= cur.y + 1; y++)
					if(x > 0 && x < 79 && y > 0 && y < 20)	//only spaces inside the map
						if(hardness[x][y] == 0)				//only floor spaces
							if(!(x == cur.x && y == cur.y))	//only neighbors
								if(nodes[x][y].dist == Integer.MAX_VALUE)
								{
									nodes[x][y].dist = nodes[cur.x][cur.y].dist + 1;
									queue.add(nodes[x][y]);
								}
		}
	}
	
	private static void render()
	{
		//print dungeon
//		System.out.println(" --------------------------------------------------------------------------------");
//		for(int y = 0; y < H; y++)
//		{
//			System.out.print('|');
//			for(int x = 0; x < W; x++)
//			{
//				if(x == pc.x && y == pc.y)
//					System.out.printf("%c", '@');
//
//				else
//					System.out.printf("%c", dungeon[x][y]);
//			}
//			System.out.printf("|\n");
//		}
//		System.out.println(" --------------------------------------------------------------------------------");

		//print distances
		for(int y = 1; y < H - 1; y++)
		{
			for(int x = 1; x < W - 1; x++)
			{
				if(x == pc.x && y == pc.y)
					System.out.printf("%3s", "  @");
				else if(nodes[x][y].dist == Integer.MAX_VALUE)
					System.out.print("---");
				else
					System.out.printf("%3d", nodes[x][y].dist);
			}
			System.out.printf("\n");
		}
		System.out.println();
		
		//print hardnesses
//		for(int y = 0; y < H; y++)
//		{
//			for(int x = 0; x < W; x++)
//			{
//				if(x == pc.x && y == pc.y)
//					System.out.printf("%4s", "  @");
//				else
//					System.out.printf("%4d", hardness[x][y]);
//			}
//			System.out.printf("\n");
//		}
	}

	public static void main(String[] args)
	{
		int seed = 37;

		init(seed);
		buildRooms(seed);
		buildCorridors();
		placePC(seed);
		
		long start = System.nanoTime();
		noTunnelingQueue();
//		tunnelingDijkstra();
		System.out.printf("Time: %.3fs\n", (System.nanoTime() - start) / 1000000000.0);
		
		render();
	}
}