package edu.iastate.cs228.hw2;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;

/**
 * This class implements the version of the quicksort algorithm presented in the lecture.   
 *
 * @author Joshua Bicknese
 */
public class QuickSorter extends AbstractSorter
{
	/**
	 * The two constructors below invoke their corresponding superclass constructors. They
	 * also set the instance variables algorithm and outputFileName in the superclass.
	 */

	/** 
	 * Constructor accepts an input array of points. 
	 *   
	 * @param pts   input array of integers
	 */
	public QuickSorter(Point[] pts) throws IllegalArgumentException
	{
		super(pts);
		outputFileName = "quick.txt";
		algorithm = "quicksort";
	}

	/**
	 * Constructor reads points from a file. 
	 * 
	 * @param inputFileName  name of the input file
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException 
	 */
	public QuickSorter(String inputFileName) throws InputMismatchException, FileNotFoundException 
	{
		super(inputFileName);
		outputFileName = "quick.txt";
		algorithm = "quicksort";
	}

	/**
	 * Carry out quicksort on the array points[] of the AbstractSorter class.  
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
		
		quickSortRec(0, points.length - 1);
		
		sortingTime = System.nanoTime() - startTime;
	}

	/**
	 * Operates on the subarray of points[] with indices between first and last. 
	 * 
	 * @param first  starting index of the subarray
	 * @param last   ending index of the subarray
	 */
	private void quickSortRec(int first, int last)
	{
		if(first >= last)
			return;
		int p = partition(first, last);
		quickSortRec(first, p - 1);
		quickSortRec(p + 1, last);
	}

	/**
	 * Operates on the subarray of points[] with indices between first and last.
	 * 
	 * @param first
	 * @param last
	 * @return
	 */
	private int partition(int first, int last)
	{
		Point pivot = points[last];
		int i = first - 1;
		for(int j = first; j < last; j++)
		{
			int result = pointComparator.compare(points[j], pivot);
			if(result == -1 || result == 0)
			{
				i++;
				swap(i, j);
			}
		}
		swap(i + 1, last);
		return i + 1; 
	}
}