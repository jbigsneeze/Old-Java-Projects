package bruteForceSolver;

import java.util.ArrayList;

public class SudokuNumber
{
	private int num;
	private int lastGuessed = -1;
	private boolean isInk;
	private ArrayList<Integer> validGuesses = new ArrayList<>();
	
	public SudokuNumber(int num, boolean isInk)
	{
		setNum(num);
		setInk(isInk);
	}
	
	/**
	 * @return The next valid guess after lastGuessed, if it exists. Otherwise
	 * returns lastGuessed.
	 */
	public int getNextGuess()
	{
		int i = validGuesses.indexOf(lastGuessed);
		
		if(i + 1 < validGuesses.size())
		{
			// returns first guess if lastGuessed == -1
			return validGuesses.get(i + 1);
		}
		else
		{
			return validGuesses.get(i);
		}
	}
	
	public int getLowestGuess()
	{
		return validGuesses.get(0);
	}
	
	public int getHighestGuess()
	{
		return validGuesses.get(validGuesses.size() - 1);
	}
	
	/**
	 * @return Whether this cell has at least one valid guess
	 */
	public boolean hasGuess()
	{
		return !validGuesses.isEmpty();
	}
	
	public int getNumGuesses()
	{
		return validGuesses.size();
	}
	
	public void addGuess(int n)
	{
		validGuesses.add(n);
	}
	
	public void eraseGuesses()
	{
		validGuesses.clear();
	}
	
	public void setInk(boolean isInk)
	{
		this.isInk = isInk;
	}

	public int getNum()
	{
		return num;
	}

	public void setNum(int num)
	{
		this.num = num;
	}
	
	public void setLastGuessed(int lastGuessed)
	{
		this.lastGuessed = lastGuessed;
	}

	public int getLastGuessed()
	{
		return lastGuessed;
	}
}