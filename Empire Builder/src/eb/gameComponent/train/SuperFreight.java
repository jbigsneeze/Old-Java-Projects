package eb.gameComponent.train;

import eb.gameComponent.Cargo;
import eb.gameComponent.board.MilePost;

public final class SuperFreight extends Train
{
	public SuperFreight(MilePost node, Cargo c0, Cargo c1, Cargo c2)
	{
		super(node, 12, c0, c1, c2);
	}
}