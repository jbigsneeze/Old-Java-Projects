package eb.gameComponent.train;

import eb.gameComponent.Cargo;
import eb.gameComponent.board.MilePost;

public abstract class Train
{
	public static final int FAST_FREIGHT = 0;
	public static final int HEAVY_FREIGHT = 1;
	public static final int SUPER_FREIGHT = 2;
	
	private Cargo[] cargo;
	private int speed;
	private MilePost location;
	
	Train(MilePost location, int speed, Cargo... cargo)
	{
		this.location = location;
		this.speed = speed;
		this.cargo = cargo;
	}
	
	Cargo getCargo(int slot)
	{
		if(slot > cargo.length)
			throw new IllegalArgumentException(slot + ": slot argument too large");
		return cargo[slot];
	}
	
	int getSpeed()
	{
		return speed;
	}
	
	MilePost getLocation()
	{
		return location;
	}

	/**
	 * @param choice - tells some subclasses how to upgrade
	 */
	public Train upgrade(int choice) throws IllegalUpgradeException
	{
		throw new IllegalUpgradeException();
	}
}
