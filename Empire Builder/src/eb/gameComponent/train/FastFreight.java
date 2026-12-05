package eb.gameComponent.train;

import eb.gameComponent.Cargo;
import eb.gameComponent.board.MilePost;

public final class FastFreight extends Train
{
	public FastFreight(MilePost node, Cargo c0, Cargo c1)
	{
		super(node, 12, c0, c1);
	}

	@Override
	public Train upgrade(int choice)
	{
		return new SuperFreight(getLocation(), getCargo(0), getCargo(1), null);
	}
}