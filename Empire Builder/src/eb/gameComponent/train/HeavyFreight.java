package eb.gameComponent.train;

import eb.gameComponent.Cargo;
import eb.gameComponent.board.MilePost;

public final class HeavyFreight extends Train
{
	public HeavyFreight(MilePost node, Cargo c0, Cargo c1, Cargo c2)
	{
		super(node, 9, c0, c1, c2);
	}

	@Override
	public Train upgrade(int choice)
	{
		return new SuperFreight(getLocation(), getCargo(0), getCargo(1), getCargo(2));
	}
}