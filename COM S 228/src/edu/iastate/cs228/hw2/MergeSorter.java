package edu.iastate.cs228.hw2;

import java.io.FileNotFoundException;
import java.util.InputMismatchException; 

/**
 * This class implements the mergesort algorithm.   
 *
 * @author Joshua Bicknese
 */
public class MergeSorter extends AbstractSorter
{
	/**
	 * The two constructors below invoke their corresponding superclass constructors. They
	 * also set the instance variables algorithm and outputFileName in the superclass.
	 */

	/** 
	 * Constructor accepts an input array of points. 
	 * in the array. 
	 *  
	 * @param pts   input array of integers
	 */
	public MergeSorter(Point[] pts) throws IllegalArgumentException
	{
		super(pts);
		outputFileName = "merge.txt";
		algorithm = "mergesort";
	}
	
	/**
	 * Constructor reads points from a file. 
	 * 
	 * @param inputFileName  name of the input file
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException 
	 */
	public MergeSorter(String inputFileName) throws InputMismatchException, FileNotFoundException 
	{
		super(inputFileName);
		outputFileName = "merge.txt";
		algorithm = "mergesort";
	}

	/**
	 * Perform mergesort on the array points[] of the parent class AbstractSorter. 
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
		
		points = mergeSortRec(points);
		
		sortingTime = System.nanoTime() - startTime;
	}
	
	/**
	 * This is a recursive method that carries out mergesort on an array pts[] of points. One 
	 * way is to make copies of the two halves of pts[], recursively call mergeSort on them, 
	 * and merge the two sorted subarrays into pts[].   
	 * 
	 * @param a - point array 
	 */
	private Point[] mergeSortRec(Point[] a)
	{
		int n = a.length;
		if(n <= 1)
			return a;
		int m = n / 2;
		Point[] aLeft = new Point[m];
		Point[] aRight = new Point[n - m];
		for(int i = 0; i < m; i++)
			aLeft[i] = a[i];
		for(int i = m; i < n; i++)
			aRight[i - m] = a[i];
		aLeft = mergeSortRec(aLeft);
		aRight = mergeSortRec(aRight);
		a = merge(aLeft, aRight);
		return a;
	}

	/**
	 * Merges two arrays.
	 * 
	 * @param b
	 * @param c
	 * @return the merged result of b and c
	 */
	private Point[] merge(Point[] b, Point[] c)
	{
		int p = b.length, q = c.length;
		Point[] d = new Point[p + q];
		int i = 0, j = 0, index = 0;
		while(i < p && j < q)
		{
			int result = pointComparator.compare(b[i], c[j]);
			if(result == -1 || result == 0)
			{
				d[index] = b[i];
				index++;
				i++;
			}
			else
			{
				d[index] = c[j];
				index++;
				j++;
			}
		}
		if(i >= p)
			for(int k = j; k < q; k++)
			{
				d[index] = c[k];
				index++;
			}
		else
			for(int k = i; k < p; k++)
			{
				d[index] = b[k];
				index++;
			}
		return d;
	}
}