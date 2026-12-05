package eb.gameComponent.train;

import eb.gameComponent.Cargo;
import eb.gameComponent.board.MilePost;

public final class Freight extends Train
{
	public Freight(MilePost node, Cargo c0, Cargo c1)
	{
		super(node, 9, c0, c1);
	}

	@Override
	public Train upgrade(int choice)
	{
		if(choice == FAST_FREIGHT)
			return new FastFreight(getLocation(), getCargo(0), getCargo(1));
		if(choice == HEAVY_FREIGHT)
			return new HeavyFreight(getLocation(), getCargo(0), getCargo(1), null);
		
		return null;
	}
}