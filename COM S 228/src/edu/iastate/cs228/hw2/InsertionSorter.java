package edu.iastate.cs228.hw2;

import java.io.FileNotFoundException;
import java.util.InputMismatchException; 

/**
 * This class implements insertion sort.   
 *
 * @author Joshua Bicknese
 */
public class InsertionSorter extends AbstractSorter
{
	/**
	 * The two constructors below invoke their corresponding superclass constructors. They
	 * also set the instance variables algorithm and outputFileName in the superclass.
	 */

	/**
	 * Constructor takes an array of points. 
	 * 
	 * @param pts  
	 */
	public InsertionSorter(Point[] pts) throws IllegalArgumentException
	{
		super(pts);
		outputFileName = "insert.txt";
		algorithm = "insertion sort";
	}

	/**
	 * Constructor reads points from a file. 
	 * 
	 * @param inputFileName  name of the input file
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException 
	 */
	public InsertionSorter(String inputFileName) throws InputMismatchException, FileNotFoundException 
	{
		super(inputFileName);
		outputFileName = "insert.txt";
		algorithm = "insertion sort";
	}

	/** 
	 * Perform insertion sort on the array points[] of the parent class AbstractSorter.
	 *
	 * @param order  1   by x-coordinate
	 * 			     2   by polar angle
	 */
	@Override
	public void sort(int order)
	{
		if(order != 1 && order != 2)
			throw new IllegalArgumentException("order must be 1 or 2");
		setComparator(order);
		long startTime = System.nanoTime();
		
		int n = points.length;
		for(int i = 1; i < n; i++)
		{
			Point temp = points[i];
			int j = i - 1;
			while(j > -1 && pointComparator.compare(points[j], temp) == 1)
			{
				points[j + 1] = points[j];
				j--;
			}
			points[j + 1] = temp;
		}
		
		sortingTime = System.nanoTime() - startTime;
	}
}