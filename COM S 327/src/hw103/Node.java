package hw103;

public class Node
{
	boolean visited = false;
	int x, y;
	int dist;
	
	@Override
	public String toString()
	{
		return String.format("x: %s\ny: %s\ndist: %s\nvisited: %b\n", x, y, dist, visited);
	}
}
