package edu.iastate.cs228.hw5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.Scanner; 

/**
 * @author Joshua Bicknese
 */
public class VideoStore 
{
	protected SplayTree<Video> inventory;     // all the videos at the store

	// ------------
	// Constructors 
	// ------------

	/**
	 * Default constructor sets inventory to an empty tree. 
	 */
	VideoStore()
	{
		inventory = new SplayTree<>();
	}

	/**
	 * Constructor accepts a video file to create its inventory.  Refer to Section 3.2 of  
	 * the project description for details regarding the format of a video file. 
	 * 
	 * The construtor works in two steps: 
	 * 
	 *     1. Calls the default constructor. 
	 *     2. Has the splay tree inventory call its method addBST() to add videos to the tree.
	 * 
	 * @param videoFile no format checking on the file
	 * @throws FileNotFoundException
	 * @throws IllegalArgumentException if the number of copies of any film in videoFile is <= 0
	 */
	VideoStore(String videoFile) throws FileNotFoundException, IllegalArgumentException  
	{
		this();
		setUpInventory(videoFile);
	}

	/**
	 * Accepts a video file to initialize the splay tree inventory.  To be efficient, 
	 * add videos to the inventory by calling the addBST() method, which does not splay. 
	 * 
	 * Refer to Section 3.2 for the format of video file. 
	 * 
	 * @param  videoFile  correctly formated if exists
	 * @throws FileNotFoundException 
	 * @throws IllegalArgumentException if the number of copies of any film in videoFile is <= 0
	 */
	public void setUpInventory(String videoFile) throws FileNotFoundException, IllegalArgumentException
	{
		inventory.clear();
		bulkImport(videoFile);
	}

	// ------------------
	// Inventory Addition
	// ------------------

	/**
	 * Find a Video object by film title. 
	 * 
	 * @param film
	 * @return
	 */
	public Video findVideo(String film) 
	{
		Iterator<Video> iter = inventory.iterator();
		while(iter.hasNext())
		{
			Video v = iter.next();
			if(v.getFilm().equals(film))
				return v;
		}
		return null; 
	}

	/**
	 * Updates the splay tree inventory by adding a given number of video copies of the film.  
	 * (Splaying is justified as new videos are more likely to be rented.) 
	 * 
	 * Calls the add() method of SplayTree to add the video object.  If true is returned, the 
	 * film was not on the inventory before, and has been added.  If false is returned, the 
	 * film is already on the inventory. The root of the splay tree must store the corresponding
	 * Video object for the film. Calls findElement() of the SplayTree class to get this Video 
	 * object, which then calls getNumCopies() and addNumCopies() of the Video class to increase
	 * the number of copies of the corresponding film by n 
	 * 
	 * @param film  title of the film
	 * @param n     number of video copies 
	 * @throws IllegalArgumentException  if n <= 0
	 */
	public void addVideo(String film, int n) throws IllegalArgumentException 
	{
		if(n <= 0)
			throw new IllegalArgumentException("n must be > 0");
		Video toAdd = new Video(film, n);
		if(!inventory.add(toAdd))
		{
			Video already = inventory.findElement(toAdd);
			already.addNumCopies(n);
		}
	}

	/**
	 * Add one video copy of the film. 
	 * 
	 * @param film  title of the film
	 */
	public void addVideo(String film)
	{
		addVideo(film, 1);
	}

	/**
	 * Update the splay trees inventory.  
	 * 
	 * The videoFile format is given in Section 3.2 of the project description. 
	 * 
	 * @param videoFile correctly formated if exists 
	 * @throws FileNotFoundException
	 * @throws IllegalArgumentException if the number of copies of any film in videoFile is <= 0
	 */
	@SuppressWarnings("resource")
	public void bulkImport(String videoFile) throws FileNotFoundException, IllegalArgumentException 
	{
		Scanner reader = new Scanner(new File(videoFile));
		while(reader.hasNextLine())
		{
			String line = reader.nextLine().trim(); // no trailing spaces
			String title;
			int num;
			if(line.endsWith(")"))
			{
				title = parseFilmName(line);
				num = parseNumCopies(line);
				if(num <= 0)
				{
					reader.close();
					throw new IllegalArgumentException("must have a positive number of copies");
				}
			}
			else
			{
				title = line.trim();
				num = 1;
			}
			inventory.addBST(new Video(title, num));
		}
		reader.close();
	}

	// ----------------------------
	// Video Query, Rental & Return 
	// ----------------------------

	/**
	 * Search the splay tree inventory to determine if a video is available. 
	 * 
	 * @param  film
	 * @return true if available
	 */
	public boolean available(String film)
	{
		Video v = findVideo(film);
		if(v == null)
			return false;
		if(v.getNumAvailableCopies() > 0)
			return true;
		return false;
	}

	/**
	 * Update inventory. 
	 * 
	 * Search if the film is in inventory by calling findElement(new Video(film, 1)). 
	 * 
	 * If the film is not in inventory, prints the message "Film <film> is not 
	 * in inventory", where <film> shall be replaced with the string that is the value 
	 * of the parameter film.  If the film is in inventory with no copy left, prints
	 * the message "Film <film> has been rented out".
	 * 
	 * If there is at least one available copy but n is greater than the number of 
	 * such copies, rent all available copies. In this case, no AllCopiesRentedOutException
	 * is thrown.  
	 * 
	 * @param film   
	 * @param n 
	 * @throws IllegalArgumentException      if n <= 0
	 * @throws FilmNotInInventoryException   if film is not in the inventory
	 * @throws AllCopiesRentedOutException   if there are zero available copies for the film.
	 */
	public void videoRent(String film, int n) throws IllegalArgumentException, FilmNotInInventoryException,  
	AllCopiesRentedOutException
	{
		if(n <= 0)
			throw new IllegalArgumentException("Film " + film + " has an invalid request");
		Video v = inventory.findElement(new Video(film, n));
		if(v == null)
			throw new FilmNotInInventoryException("Film " + film + " is not in inventory");
		if(v.getNumAvailableCopies() == 0)
			throw new AllCopiesRentedOutException("Film " + film + " has been rented out");
		v.rentCopies(n);
	}

	/**
	 * Update inventory.
	 * 
	 *    1. Calls videoRent() repeatedly for every video listed in the file.  
	 *    2. For each requested video, do the following: 
	 *       a) If it is not in inventory or is rented out, an exception will be 
	 *          thrown from rent().  Based on the exception, prints out the following 
	 *          message: "Film <film> is not in inventory" or "Film <film> 
	 *          has been rented out." In the message, <film> shall be replaced with 
	 *          the name of the video. 
	 *       b) Otherwise, update the video record in the inventory.
	 * 
	 * @param videoFile  correctly formatted if exists
	 * @throws FileNotFoundException
	 * @throws IllegalArgumentException     if the number of copies of any film is <= 0
	 * @throws FilmNotInInventoryException  if any film from the videoFile is not in the inventory 
	 * @throws AllCopiesRentedOutException  if there is zero available copy for some film in videoFile
	 */
	@SuppressWarnings("resource")
	public void bulkRent(String videoFile) throws FileNotFoundException, IllegalArgumentException, 
	FilmNotInInventoryException, AllCopiesRentedOutException 
	{
		Scanner reader = new Scanner(new File(videoFile));
		boolean[] bs = new boolean[3];
		String s = "";
		while(reader.hasNextLine())
		{
			String line = reader.nextLine().trim(); // no trailing spaces
			String title;
			int num;
			if(line.endsWith(")"))
			{
				title = parseFilmName(line);
				num = parseNumCopies(line);
			}
			else
			{
				title = line.trim();
				num = 1;
			}
			
			try
			{
				videoRent(title, num);
			}
			catch(IllegalArgumentException e)
			{
				s += e.getMessage() + "\n";
				bs[0] = true;
			}
			catch(FilmNotInInventoryException e)
			{
				s += e.getMessage() + "\n";
				bs[1] = true;
			}
			catch(AllCopiesRentedOutException e)
			{
				s += e.getMessage() + "\n";
				bs[2] = true;
			}
		}
		if(bs[0])
			throw new IllegalArgumentException(s.trim());
		if(bs[1])
			throw new FilmNotInInventoryException(s.trim());
		if(bs[2])
			throw new AllCopiesRentedOutException(s.trim());
		reader.close();
	}

	/**
	 * Update inventory.
	 * 
	 * If n exceeds the number of rented video copies, accepts up to that number of rented copies
	 * while ignoring the extra copies. 
	 * 
	 * @param film
	 * @param n
	 * @throws IllegalArgumentException     if n <= 0
	 * @throws FilmNotInInventoryException  if film is not in the inventory
	 */
	public void videoReturn(String film, int n) throws IllegalArgumentException, FilmNotInInventoryException 
	{
		if(n <= 0)
			throw new IllegalArgumentException("Film " + film + " has an invalid request");
		Video v = inventory.findElement(new Video(film, n));
		if(v == null)
			throw new FilmNotInInventoryException("Film " + film + " is not in inventory");
		v.returnCopies(n);
	}

	/**
	 * Update inventory. 
	 * 
	 * Handles excessive returned copies of a film in the same way as videoReturn() does.  
	 * 
	 * @param videoFile
	 * @throws FileNotFoundException
	 * @throws IllegalArgumentException    if the number of return copies of any film is <= 0
	 * @throws FilmNotInInventoryException if a film from videoFile is not in inventory
	 */
	@SuppressWarnings("resource")
	public void bulkReturn(String videoFile) throws FileNotFoundException, IllegalArgumentException,
	FilmNotInInventoryException												
	{
		Scanner reader = new Scanner(new File(videoFile));
		boolean[] bs = new boolean[2];
		String s = "";
		while(reader.hasNextLine())
		{
			String line = reader.nextLine().trim(); // no trailing spaces
			String title;
			int num;
			if(line.endsWith(")"))
			{
				title = parseFilmName(line);
				num = parseNumCopies(line);
			}
			else
			{
				title = line.trim();
				num = 1;
			}
			
			try
			{
				videoReturn(title, num);
			}
			catch(IllegalArgumentException e)
			{
				s += e.getMessage() + "\n";
				bs[0] = true;
			}
			catch(FilmNotInInventoryException e)
			{
				s += e.getMessage() + "\n";
				bs[1] = true;
			}
		}
		if(bs[0])
			throw new IllegalArgumentException(s.trim());
		if(bs[1])
			throw new FilmNotInInventoryException(s.trim());
		reader.close();
	}

	// ------------------------
	// Methods with No Splaying
	// ------------------------

	/**
	 * Performs inorder traveral on the splay tree inventory to list all the videos by film 
	 * title, whether rented or not.  Below is a sample string if printed out: 
	 * 
	 * Films in inventory: 
	 * 
	 * A Streetcar Named Desire (1) 
	 * Brokeback Mountain (1) 
	 * Forrest Gump (1)
	 * Psycho (1) 
	 * Singin' in the Rain (2)
	 * Slumdog Millionaire (5) 
	 * Taxi Driver (1) 
	 * The Godfather (1) 
	 * 
	 * @return
	 */
	public String inventoryList()
	{
		String s = "Films in inventory:\n\n";
		Iterator<Video> iter = inventory.iterator();
		while(iter.hasNext())
		{
			Video v = iter.next();
			s += String.format("%s (%d)\n", v.getFilm(), v.getNumCopies());
		}
		return s; 
	}

	/**
	 * Calls rentedVideosList() and unrentedVideosList() sequentially.  For the string format, 
	 * see Transaction 5 in the sample simulation in Section 4 of the project description. 
	 *   
	 * @return 
	 */
	public String transactionsSummary()
	{
		return rentedVideosList() + "\n" + unrentedVideosList(); 
	}	

	/**
	 * Performs inorder traversal on the splay tree inventory.  Use a splay tree iterator.
	 * 
	 * Below is a sample return string when printed out:
	 * 
	 * 
	 * Rented films: 
	 * 
	 * Brokeback Mountain (1) 
	 * Singin' in the Rain (2)
	 * Slumdog Millionaire (1) 
	 * The Godfather (1) 
	 * 
	 * 
	 * @return
	 */
	private String rentedVideosList()
	{
		String s = "Rented films:\n\n";
		Iterator<Video> iter = inventory.iterator();
		while(iter.hasNext())
		{
			Video v = iter.next();
			int rented = v.getNumRentedCopies();
			if(rented > 0)
				s += String.format("%s (%d)\n", v.getFilm(), rented);
		}
		return s;
	}

	/**
	 * Performs inorder traversal on the splay tree inventory.  Use a splay tree iterator.
	 * Prints only the films that have unrented copies. 
	 * 
	 * Below is a sample return string when printed out:
	 * 
	 * 
	 * Films remaining in inventory:
	 * 
	 * A Streetcar Named Desire (1) 
	 * Forrest Gump (1)
	 * Psycho (1) 
	 * Slumdog Millionaire (4) 
	 * Taxi Driver (1) 
	 * 
	 * 
	 * @return
	 */
	private String unrentedVideosList()
	{
		String s = "Films remaining in inventory:\n\n";
		Iterator<Video> iter = inventory.iterator();
		while(iter.hasNext())
		{
			Video v = iter.next();
			int available = v.getNumAvailableCopies();
			if(available > 0)
				s += String.format("%s (%d)\n", v.getFilm(), available);
		}
		return s;
	}

	/**
	 * Parse the film name from an input line. 
	 * 
	 * @param line
	 * @return
	 */
	public static String parseFilmName(String line) 
	{
		if(line.endsWith(")") && Character.isDigit(line.charAt(line.length() - 2)))
		{
			int index = line.lastIndexOf('(');
			return line.substring(0, index).trim();
		}
		return line;
	}

	/**
	 * Parse the number of copies from an input line. 
	 * 
	 * @param line
	 * @return
	 */
	public static int parseNumCopies(String line) 
	{
		if(line.endsWith(")") && Character.isDigit(line.charAt(line.length() - 2)))
			return Integer.parseInt(line.substring(line.lastIndexOf('(') + 1, line.lastIndexOf(')')));
		return 1;
	}
}