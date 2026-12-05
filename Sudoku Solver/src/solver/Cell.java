package solver;

import java.util.ArrayList;

public class Cell
{
	private ArrayList<Integer> possibilities = new ArrayList<>();
	private int value = 0;

	public Cell(int... nums)
	{
		for(int n: nums)
			possibilities.add(n);
		if(possibilities.size() == 1)
			value = possibilities.get(0);
	}

	public int getValue()
	{
		return value;
	}

	public void setValue(int value)
	{
		if(value == 0)
			return;
		for(int i = 1; i <= Solver.WIDTH; i++)
			if(i != value)
				removePossibility(i);
		this.value = value;
	}

	public void removePossibility(int num)
	{
		if(value != 0)
			throw new IllegalStateException("cannot remove last possibility");
		possibilities.remove((Object) num);
		if(possibilities.size() == 1)
			value = possibilities.get(0);
	}

	@Override
	public String toString()
	{
		return "value: " + value + "\npossibilities: " + possibilities;
	}
}