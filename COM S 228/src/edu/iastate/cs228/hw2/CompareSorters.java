package edu.iastate.cs228.hw2;

import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Random; 

/**
 * This class executes four sorting algorithms: selection sort, insertion sort, mergesort, and
 * quicksort, over randomly generated integers as well integers from a file input. It compares the 
 * execution times of these algorithms on the same input. 
 *
 * @author Joshua Bicknese
 */
public class CompareSorters 
{
	/**
	 * Repeatedly take integer sequences either randomly generated or read from files. 
	 * Perform the four sorting algorithms over each sequence of integers, comparing 
	 * points by x-coordinate or by polar angle with respect to the lowest point.  
	 * 
	 * @param args
	 */
	public static void main(String[] args)
	{
		AbstractSorter[] sorters = new AbstractSorter[4]; 
		Scanner kb = new Scanner(System.in);
		int trial = 0;
		System.out.println("Comparison of Four Sorting Algorithms\n");
		System.out.println("keys: 1 (random integers) 2 (file input) 3 (exit)");
		System.out.println("order: 1 (by x-coordinate) 2 (by polar angle)\n");
		mainLoop: for(;;)
		{
			trial++;
			System.out.print("Trial " + trial + ": ");
			int key = kb.nextInt();
			if(key == 1)
			{
				System.out.print("Enter number of random points: ");
				int n = kb.nextInt();
				Point[] randPts = generateRandomPoints(n, new Random());
				sorters[0] = new SelectionSorter(randPts);
				sorters[1] = new InsertionSorter(randPts);
				sorters[2] = new MergeSorter(randPts);
				sorters[3] = new QuickSorter(randPts);
			}
			else if(key == 2)
			{
				System.out.println("Points from a file");
				System.out.print("File name: ");
				kb.nextLine();
				String inputFileName = kb.nextLine();
				try
				{
					sorters[0] = new SelectionSorter(inputFileName);
					sorters[1] = new InsertionSorter(inputFileName);
					sorters[2] = new MergeSorter(inputFileName);
					sorters[3] = new QuickSorter(inputFileName);
				}
				catch(InputMismatchException e)
				{
					e.printStackTrace();
					System.exit(1);
				}
				catch(FileNotFoundException e)
				{
					e.printStackTrace();
					System.exit(1);
				}
			}
			else
			{
				kb.close();
				System.exit(0);
			}
			System.out.print("Order used in sorting: ");
			int order = kb.nextInt();
			for(AbstractSorter as: sorters)
			{
				as.sort(order);
				try
				{
					as.writePointsToFile();
				}
				catch(FileNotFoundException e)
				{
					e.printStackTrace();
					continue mainLoop;
				}
			}
			
			System.out.printf("\n%-16s%-8s%s\n", "algorithm", "size", "time (ns)");
			System.out.println("------------------------------------");
			for(AbstractSorter as: sorters)
				System.out.println(as.stats());
			System.out.println("------------------------------------\n\n");
		}
	}

	/**
	 * This method generates a given number of random points to initialize randomPoints[].
	 * The coordinates of these points are pseudo-random numbers within the range 
	 * [-50,50] × [-50,50]. Please refer to Section 3 on how such points can be generated.
	 * 
	 * Ought to be private. Made public for testing. 
	 * 
	 * @param numPts  	number of points
	 * @param rand      Random object to allow seeding of the random number generator
	 * @throws IllegalArgumentException if numPts < 1
	 */
	public static Point[] generateRandomPoints(int numPts, Random rand) throws IllegalArgumentException
	{
		if(numPts < 1)
			throw new IllegalArgumentException("numPts must be >= 1");
		
		Point[] pts = new Point[numPts];
		for(int i = 0; i < numPts; i++)
		{
			int x = rand.nextInt(101) - 50;
			int y = rand.nextInt(101) - 50;
			pts[i] = new Point(x, y);
		}
		return pts;
	}
}