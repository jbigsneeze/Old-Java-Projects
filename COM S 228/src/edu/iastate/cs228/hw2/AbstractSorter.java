package edu.iastate.cs228.hw2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.lang.IllegalArgumentException; 
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * This abstract class is extended by SelectionSort, InsertionSort, MergeSort, and QuickSort.
 * It stores the input (later on the sorted) sequence and records the employed sorting algorithm, 
 * the comparison method, and the time spent on sorting. 
 *
 * @author Joshua Bicknese
 */
public abstract class AbstractSorter
{
	protected Point[] points;    // Array of points operated on by a sorting algorithm. 
	                             // The number of points is given by points.length.
	
	protected String algorithm = null; // "selection sort", "insertion sort",  
	                                   // "mergesort", or "quicksort". Initialized by a subclass 
									   // constructor.
	protected boolean sortByAngle;     // true if last sort was done by polar angle and false 
									   // if by x-coordinate 
	
	protected String outputFileName;   // "select.txt", "insert.txt", "merge.txt", or "quick.txt"
	
	protected long sortingTime; 	   // execution time in nanoseconds. 
	 
	protected Comparator<Point> pointComparator;  // comparator which compares polar angle if 
												  // sortByAngle == true and x-coordinate if 
												  // sortByAngle == false 
	
	private Point lowestPoint; 	    // lowest point in the array, or in case of a tie, the
									// leftmost of the lowest points. This point is used 
									// as the reference point for polar angle based comparison.
	protected AbstractSorter()
	{
		// No implementation needed. Provides a default super constructor to subclasses. 
		// Removable after implementing SelectionSorter, InsertionSorter, MergeSorter, and QuickSorter.
	}
	
	/**
	 * This constructor accepts an array of points as input. Copy the points into the array points[]. 
	 * Sets the instance variable lowestPoint.
	 * 
	 * @param pts - input array of points 
	 * @throws IllegalArgumentException if pts == null or pts.length == 0.
	 */
	protected AbstractSorter(Point[] pts) throws IllegalArgumentException
	{
		if(pts == null || pts.length == 0)
			throw new IllegalArgumentException("pts must be a non-null Point[] with length > 0");
		points = new Point[pts.length];

		Point low = new Point(Integer.MAX_VALUE, Integer.MAX_VALUE);
		for(int i = 0; i < pts.length; i++)
		{
			boolean yLess = pts[i].getY() < low.getY();
			boolean yTiedxLess = pts[i].getY() == low.getY() && pts[i].getX() < low.getX();
			if(yLess || yTiedxLess)
				low = pts[i];
			points[i] = pts[i];
		}
		lowestPoint = low;
	}
	
	/**
	 * This constructor reads points from a file. Sets the instance variables lowestPoint and 
	 * outputFileName.
	 * 
	 * @param  inputFileName
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException   when the input file contains an odd number of integers
	 */
	protected AbstractSorter(String inputFileName) throws FileNotFoundException, InputMismatchException
	{
		File inputFile = new File(inputFileName);
		if(!inputFile.exists())
			throw new FileNotFoundException("can't find file: " + inputFileName);
		
		Scanner reader = new Scanner(inputFile);
		ArrayList<Integer> nums = new ArrayList<>();
		while(reader.hasNextInt())
		{
			nums.add(reader.nextInt());
		}
		reader.close();
		if(nums.size() % 2 == 1)
			throw new InputMismatchException("odd number of integers in input file");
		
		points = new Point[nums.size() / 2];
		for(int i = 0; i < nums.size(); i += 2)
		{
			points[i / 2] = new Point(nums.get(i), nums.get(i + 1));
		}

		Point low = new Point(Integer.MAX_VALUE, Integer.MAX_VALUE);
		for(int i = 0; i < points.length; i++)
		{
			boolean yLess = points[i].getY() < low.getY();
			boolean yTiedxLess = points[i].getY() == low.getY() && points[i].getX() < low.getX();
			if(yLess || yTiedxLess)
				low = points[i];
		}
		lowestPoint = low;
	}

	/**
	 * Sorts the elements in points[].
	 *
	 *     a) in the non-decreasing order of x-coordinate if order == 1
	 *     b) in the non-decreasing order of polar angle w.r.t. lowestPoint if order == 2
	 *        (lowestPoint will be at index 0 after sorting)
	 *
	 * Sets the instance variable sortByAngle based on the value of order. Calls the method
	 * setComparator() to set the variable pointComparator and use it in sorting.
	 * Records the sorting time (in nanoseconds) using the System.nanoTime() method.
	 * (Assign the time to the variable sortingTime.)
	 *
	 * @param order  1   by x-coordinate 
	 * 			     2   by polar angle w.r.t lowestPoint 
	 *
	 * @throws IllegalArgumentException if order is less than 1 or greater than 2
	 */
	public abstract void sort(int order) throws IllegalArgumentException; 
	
	/**
	 * Outputs performance statistics in the format:
	 *
	 * <sorting algorithm> <size>  <time>
	 *
	 * For instance,
	 *
	 * selection sort   1000    9200867
	 *
	 * Use the spacing in the sample run in Section 2 of the project description.
	 */
	public String stats()
	{
		return String.format("%-16s%-8d%d", algorithm, points.length, sortingTime);
	}
	
	/**
	 * Write points[] to a string. When printed, the points will appear in order of increasing
	 * index with every point occupying a separate line. The x and y coordinates of the point are
	 * displayed on the same line with exactly one blank space in between.
	 */
	@Override
	public String toString()
	{
		String s = "";
		for(Point p: points)
			s += p.getX() + " " + p.getY() + '\n';
		return s;
	}
	
	/**
	 *  
	 * This method, called after sorting, writes point data into a file by outputFileName. It will
	 * be used for Mathematica plotting to verify the sorting result. The data format depends on
	 * sortByAngle. It is detailed in Section 4.1 of the projection description proj2.pdf.
	 *
	 * @throws FileNotFoundException
	 */
	public void writePointsToFile() throws FileNotFoundException
	{
		File outputFile = new File(outputFileName);
		PrintWriter out = new PrintWriter(outputFile);
		
		if(sortByAngle == false)
		{
			for(Point p: points)
				out.println(p.getX() + " " + p.getY());
		}
		else // sortByAngle == true
		{
			for(int i = 0; i < points.length; i++)
			{
				if(i == 0)
					out.println(points[i].getX() + " " + points[i].getY());
				else
					out.println(points[i - 1].getX() + " " + points[i - 1].getY()
						+ " " + points[0].getX() + " " + points[0].getY()
						+ " " + points[i - 1].getX() + " " + points[i - 1].getY());
			}
		}
		out.close();
	}
	
	/**
	 * Generates a comparator on the fly that compares by polar angle if sortByAngle == true
	 * and by x-coordinate if sortByAngle == false. Set the protected variable pointComparator
	 * to it. Need to create an object of the PolarAngleComparator class or call the compareTo()
	 * method in the Point class, respectively for the two possible values of sortByAngle.
	 *
	 * @param order
	 */
	protected void setComparator(int order) 
	{
		sortByAngle = order == 2;
		if(sortByAngle)
			pointComparator = new PolarAngleComparator(lowestPoint);
		else // sort by x coordinate
			pointComparator = new Comparator<Point>()
			{
				@Override
				public int compare(Point p1, Point p2)
				{
					return p1.compareTo(p2);
				}
			};
	}
	
	/**
	 * Swap the two elements indexed at i and j respectively in the array points[].
	 *
	 * @param i
	 * @param j
	 */
	protected void swap(int i, int j)
	{
		if(i < 0 || j < 0 || i >= points.length || j >= points.length)
			throw new IllegalArgumentException("arguments i and j must be > 0 and < points.length");
		
		Point temp = points[i];
		points[i] = points[j];
		points[j] = temp;
	}	
}