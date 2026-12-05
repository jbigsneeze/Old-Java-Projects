package edu.iastate.cs228.hw5;

import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * The Transactions class simulates video transactions at a video store.
 * 
 * @author Joshua Bicknese
 */
public class Transactions 
{
	/**
	 * The main method generates a simulation of rental and return activities.  
	 *  
	 * @param args
	 * @throws FileNotFoundException
	 */
	public static void main(String[] args) throws FileNotFoundException
	{
		System.out.println("Transactions at a Video Store");
		System.out.println("keys: 1 (rent)     2 (bulk rent)");
		System.out.println("      3 (return)   4 (bulk return)");
		System.out.println("      5 (summary)  6 (exit)");
		VideoStore store = new VideoStore("videoList1.txt");
		Scanner kb = new Scanner(System.in);
		while(true)
		{
			System.out.print("\nTransaction: ");
			int key = kb.nextInt();
			kb.nextLine();
			if(key == 1)
			{
				System.out.print("Film to rent: ");
				String line = kb.nextLine();
				try
				{
					store.videoRent(VideoStore.parseFilmName(line), VideoStore.parseNumCopies(line));
				}
				catch(AllCopiesRentedOutException e)
				{
					System.out.println(e.getMessage());
				}
				catch(IllegalArgumentException e)
				{
					System.out.println(e.getMessage());
				}
				catch(FilmNotInInventoryException e)
				{
					System.out.println(e.getMessage());
				}
			}
			else if(key == 2)
			{
				System.out.print("Video file (rent): ");
				try
				{
					store.bulkRent(kb.nextLine());
				}
				catch(AllCopiesRentedOutException e)
				{
					System.out.println(e.getMessage());
				}
				catch(IllegalArgumentException e)
				{
					System.out.println(e.getMessage());
				}
				catch(FilmNotInInventoryException e)
				{
					System.out.println(e.getMessage());
				}
			}
			else if(key == 3)
			{
				System.out.print("Film to return: ");
				String line = kb.nextLine();
				try
				{
					store.videoReturn(VideoStore.parseFilmName(line), VideoStore.parseNumCopies(line));
				}
				catch(IllegalArgumentException e)
				{
					System.out.println(e.getMessage());
				}
				catch(FilmNotInInventoryException e)
				{
					System.out.println(e.getMessage());
				}
			}
			else if(key == 4)
			{
				System.out.print("Video file (return): ");
				try
				{
					store.bulkReturn(kb.nextLine());
				}
				catch(IllegalArgumentException e)
				{
					System.out.println(e.getMessage());
				}
				catch(FilmNotInInventoryException e)
				{
					System.out.println(e.getMessage());
				}
			}
			else if(key == 5)
				System.out.print("\n" + store.transactionsSummary());
			else break;
		}
		kb.close();
	}
}