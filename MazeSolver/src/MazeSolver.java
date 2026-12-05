import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.Scanner;

public class MazeSolver
{
	public static final int HEIGHT = 33;
	public static final int WIDTH = 27;
	
	public static final char WALL_CHAR = "⬛".charAt(0);
	public static final char PATH_CHAR = "⬜".charAt(0);
	public static final char START_CHAR = "🐀".charAt(0);
	public static final int PATH = 0;
	public static final int WALL = 1;
	public static final int START = 8;
	
	private int[] maze = new int[HEIGHT * WIDTH];
	private int currentSpot;
	private StringBuilder directions = new StringBuilder(32);
	
	private SolverGUI gui;
		
	void solve()
	{
		Scanner scanner = new Scanner(gui.getText());
		scanner.useDelimiter("\r\n\r\n");
		parseInput(scanner.next());
				
		try
		{
			removeDeadEnds(24);
			printMaze();
			generateDirections();
		} catch (Exception e)
		{
			gui.setText("Text input was misformatted. Please try again.");
		}
		
		gui.setText(gui.getText() + "Done! Here are your directions. " + 
			"They've also been copied to the system clipboard.\n" +
			"____________\n\n" +
			directions.toString());
		copyToClipboard();
		
		cleanUp(scanner);
	}
	
	private void cleanUp(Scanner scanner)
	{
		scanner.close();
		directions.replace(0, directions.length(), "");
	}
	
	private void copyToClipboard()
	{
		StringSelection stringSelection = new StringSelection(directions.toString());
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		clipboard.setContents(stringSelection, null);
	}
	
	public MazeSolver()
	{
		gui = new SolverGUI(this);
	}
	
	private void parseInput(String string)
	{
		int index = 0;
		for(int stringIndex = 0; stringIndex < string.length(); stringIndex++)
		{
			if(string.charAt(stringIndex) == PATH_CHAR)
			{
				maze[index++] = PATH;
			}
			else if(string.charAt(stringIndex) == WALL_CHAR)
			{
				maze[index++] = WALL;
			}
			else if(string.charAt(stringIndex) == START_CHAR)
			{
				currentSpot = index;
				maze[index++] = START;
			}
		}
	}
	
	private void printMaze()
	{
		StringBuilder sb = new StringBuilder(HEIGHT * WIDTH * 2);
		
		for(int row = 0; row < HEIGHT; row++)
		{
			for(int col = 0; col < WIDTH; col++)
			{
				sb.append(maze[row*WIDTH + col] == 1 ? WALL_CHAR : PATH_CHAR);
			}
			sb.append('\n');
		}
		sb.append('\n');
		
		gui.setText(sb.toString());
	}
	
	private void removeDeadEnds(int iterations)
	{
		int wallCount;
		
		for(int i = 0; i < iterations; i++)
		{
			// If there are 3 walls bordering a spot, it's a dead end
			// Only check odd-numbered spots on the grid, due to wall thickness
			for(int row = 1; row < HEIGHT - 1; row += 2)
			{
				for(int col = 1; col < WIDTH - 1; col += 2)
				{
					wallCount = maze[(row - 1)*WIDTH + col] +
							    maze[(row + 1)*WIDTH + col] +
							    maze[row*WIDTH + col - 1] +
							    maze[row*WIDTH + col + 1];
					
					// Only remove a dead end if we didn't start in it
					if(wallCount == 3 && maze[row*WIDTH + col] != START)
					{
						maze[row*WIDTH + col] = WALL;
						maze[(row - 1)*WIDTH + col] = WALL;
						maze[(row + 1)*WIDTH + col] = WALL;
						maze[row*WIDTH + col - 1] = WALL;
						maze[row*WIDTH + col + 1] = WALL;
					}
				}
			}
		}
	}
	
	private void generateDirections()
	{
		while(currentSpot >= 0 && currentSpot <= WIDTH*HEIGHT)
		{
			if(maze[currentSpot + 1] == PATH) // Go right
			{
				maze[currentSpot] = WALL;
				maze[currentSpot + 1] = WALL;
				currentSpot += 2;
				directions.append('d');
			}
			if(maze[currentSpot - 1] == PATH) // Go left
			{
				maze[currentSpot] = WALL;
				maze[currentSpot - 1] = WALL;
				currentSpot -= 2;
				directions.append('a');
			}
			if(maze[currentSpot - WIDTH] == PATH) // Go up
			{
				maze[currentSpot] = WALL;
				maze[currentSpot - WIDTH] = WALL;
				currentSpot -= 2*WIDTH;
				directions.append('w');
			}
			if(maze[currentSpot + WIDTH] == PATH) // Go down
			{
				maze[currentSpot] = WALL;
				maze[currentSpot + WIDTH] = WALL;
				currentSpot += 2*WIDTH;
				directions.append('s');
			}
		}
	}
	
	public static void main(String[] args)
	{
		new MazeSolver();
	}
}