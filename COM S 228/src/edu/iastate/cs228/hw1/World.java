package edu.iastate.cs228.hw1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner; 

/**
 * The world is represented as a square grid of size width X width.
 * @author Joshua Bicknese
 */
public class World 
{
	private int width;
	public Living[][] grid; 

	/**
	 *  Default constructor reads from a file 
	 */
	public World(String inputFileName) throws FileNotFoundException
	{
		File inputFile = new File(inputFileName);
		Scanner counter = new Scanner(inputFile);
		width = counter.nextLine().length() / 3;
		grid = new Living[width][width];
		counter.close();

		Scanner reader = new Scanner(inputFile);
		for(int r = 0; r < width; r++)
		{
			for(int c = 0; c < width; c++)
			{
				String s = reader.next();
				int age = -1;
				if(s.length() > 1)
					age = s.charAt(1) - 48;
				if(s.startsWith("B")) grid[r][c] = new Badger(this, r, c, age);
				if(s.startsWith("E")) grid[r][c] = new Empty(this, r, c);
				if(s.startsWith("F")) grid[r][c] = new Fox(this, r, c, age);
				if(s.startsWith("G")) grid[r][c] = new Grass(this, r, c);
				if(s.startsWith("R")) grid[r][c] = new Rabbit(this, r, c, age);
			}
		}
		reader.close();
	}

	/**
	 * Constructor that builds a w X w grid without initializing it. 
	 * @param w - the grid width
	 */
	public World(int w)
	{
		width = w;
		grid = new Living[width][width];
	}

	public int getWidth()
	{
		return width; 
	}

	/**
	 * Initialize the world by randomly assigning to every square of the grid  
	 * one of BADGER, FOX, RABBIT, GRASS, or EMPTY.  
	 * 
	 * Every animal starts at age 0.
	 */
	public void randomInit()
	{
		Random generator = new Random(); 
		for(int r = 0; r < width; r++)
		{
			for(int c = 0; c < width; c++)
			{
				int i = generator.nextInt(5);
				if(i == Living.BADGER) grid[r][c] = new Badger(this, r, c, 0);
				if(i == Living.EMPTY)  grid[r][c] = new Empty(this, r, c);
				if(i == Living.FOX)    grid[r][c] = new Fox(this, r, c, 0);
				if(i == Living.GRASS)  grid[r][c] = new Grass(this, r, c);
				if(i == Living.RABBIT) grid[r][c] = new Rabbit(this, r, c, 0);
			}
		}
	}

	/**
	 * Output the world grid. For each square, output the first letter of the living form
	 * occupying the square. If the living form is an animal, then output the age of the animal 
	 * followed by a blank space; otherwise, output two blanks.  
	 */
	@Override
	public String toString()
	{
		String s = "";
		for(int r = 0; r < width; r++)
		{
			for(int c = 0; c < width; c++)
			{
				Living liv = grid[r][c];
				s += liv.getID().toString().charAt(0);
				if(liv instanceof Animal)
					s += ((Animal) liv).myAge() + " ";
				else
					s += "  ";
			}
			s += "\n";
		}
		return s;
	}

	/**
	 * Write the world grid to an output file. Also useful for saving a randomly 
	 * generated world for debugging purposes.
	 * @throws FileNotFoundException
	 */
	public void write(String outputFileName) throws FileNotFoundException
	{
		PrintWriter out = new PrintWriter(new File(outputFileName));
		out.print(this);
		out.close();
	}			
}