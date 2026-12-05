package edu.iastate.cs228.hw1;

import java.io.FileNotFoundException;
import java.util.Scanner; 

/**
 * The PredatorPrey class performs the predator-prey simulation over a grid world 
 * with squares occupied by badgers, foxes, rabbits, grass, or none.
 * @author Joshua Bicknese
 */
public class PredatorPrey 
{
	/**
	 * Update the new world from the old world in one cycle. 
	 * @param wOld - old world
	 * @param wNew - new world 
	 */
	public static void updateWorld(World wOld, World wNew)
	{
		int w = wOld.getWidth();
		for(int r = 0; r < w; r++)
		{
			for(int c = 0; c < w; c++)
			{
				wNew.grid[r][c] = wOld.grid[r][c].next(wNew);
			}
		}
	}

	/**
	 * Repeatedly generates worlds either randomly or from reading files. 
	 * Over each world, carries out an input number of cycles of evolution. 
	 * @param - args
	 * @throws FileNotFoundException
	 */
	public static void main(String[] args) throws FileNotFoundException
	{
		System.out.println("The Predator-Prey Simulator");
		System.out.println("keys: 1 (random world) 2 (file input) 3 (exit)\n");
		
		int trial = 0;
		Scanner kb = new Scanner(System.in);
		for(;;)
		{
			trial++;
			System.out.printf("Trial %d: ", trial);
			int choice = kb.nextInt();
			World evenWorld = null;
			if(choice == 1)
			{
				System.out.print("Random World\nEnter grid width: ");
				evenWorld = new World(kb.nextInt());
				evenWorld.randomInit();
			}
			else if(choice == 2)
			{
				System.out.print("World input from a file\nFile name: ");
				kb.nextLine();
				String fileName = kb.nextLine();
				evenWorld = new World(fileName);
			}
			else //(choice == 3)
			{
				kb.close();
				System.exit(0);
			}
			
			int cycles = 0;
			while(cycles < 1)
			{
				System.out.print("Enter the number of cycles: ");
				cycles = kb.nextInt();
			}
			System.out.print("\nInitial world:\n\n" + evenWorld);
			int width = evenWorld.grid.length;
			World oddWorld = new World(width);
			for(int n = 0; n < cycles; n++)
			{
				if(n % 2 == 0)
					updateWorld(evenWorld, oddWorld);
				else
					updateWorld(oddWorld, evenWorld);
			}
			if(cycles % 2 == 0)
				System.out.println("\nFinal world:\n\n" + evenWorld);
			else
				System.out.println("\nFinal world:\n\n" + oddWorld);
		}
	}
}