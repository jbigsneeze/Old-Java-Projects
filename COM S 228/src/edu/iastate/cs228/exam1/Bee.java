package edu.iastate.cs228.exam1;

public class Bee extends Insect implements Behavior
{
	private String swarm;
	public Bee(int size, String color, String swarm)
	{
		super(size, color);
		this.swarm = swarm;
	}
	public String getSwarm()
	{
		return swarm;
	}
	@Override
	public void move()
	{
		System.out.println("fly");
	}
	@Override
	public void attack()
	{
		System.out.println("sting");
	}
	public void makeHoney()
	{
		System.out.println("Orange Blossom");
	}
	
	@Override
	public boolean equals(Object o)
	{
		String otherColor = ((Bee) o).getColor();
		int otherSize = ((Bee) o).getSize();
		String otherSwarm = ((Bee) o).getSwarm();
		
		if(!color.equals(otherColor))
			return false;
		if(otherSize != size)
			return false;
		if(!otherSwarm.equals(swarm))
			return false;
		
		return true;
	}
	
	@Override
	public Object clone()
	{
		return new Bee(size, color, swarm);
	}
}