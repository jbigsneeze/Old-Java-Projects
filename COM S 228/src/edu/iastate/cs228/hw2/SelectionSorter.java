package edu.iastate.cs228.hw2;

import java.io.FileNotFoundException;
import java.util.InputMismatchException; 

/**
 * This class implements selection sort.   
 *
 * @author Joshua Bicknese
 */
public class SelectionSorter extends AbstractSorter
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
	public SelectionSorter(Point[] pts) throws IllegalArgumentException
	{
		super(pts);
		outputFileName = "select.txt";
		algorithm = "selection sort";
	}

	/**
	 * Constructor reads points from a file. 
	 * 
	 * @param inputFileName  name of the input file
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException 
	 */
	public SelectionSorter(String inputFileName) throws InputMismatchException, FileNotFoundException 
	{
		super(inputFileName);
		outputFileName = "select.txt";
		algorithm = "selection sort";
	}

	/** 
	 * Apply selection sort on the array points[] of the parent class AbstractSorter.  
	 *
	 * @param order  1   by x-coordinate 
	 * 			     2   by polar angle 
	 *
	 */
	@Override 
	public void sort(int order)
	{
		if(order != 1 && order != 2)
			throw new IllegalArgumentException("order must be 1 or 2");
		setComparator(order);
		long startTime = System.nanoTime();
		
		int n = points.length;
		for(int i = 0; i < n; i++)
		{
			Point min = points[i];
			int jmin = i;
			for(int j = i + 1; j < n; j++)
			{
				if(pointComparator.compare(points[j], min) == -1)
				{
					min = points[j];
					jmin = j;
				}
			}
			swap(i, jmin);
		}
		
		sortingTime = System.nanoTime() - startTime;
	}	
}