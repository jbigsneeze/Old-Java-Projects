package shoot;

import java.util.ArrayList;

import main.Game;
import main.HitBox;
import character.AbstractCharacter;

public class RevolverShot extends AbstractShot
{
	private static final int SPEED = 36;
	private static final int HEIGHT = 12;
	private static final int DAMAGE = 50;
	private static final int ARM_SPACE = 10;
	private static final String[] imgPaths = {"images/weapons/revolver.png"};
	
	public RevolverShot(AbstractCharacter gc)
	{
		super(gc, SPEED, HEIGHT, ARM_SPACE, imgPaths);
	}
	
	@Override
	public void animate(int frameCount)
	{
		checkForCharStrike(true);
		checkForWallStrike();
		setLeft(super.getHitBox().getLeft() + super.getVelocity());
	}
	
	@Override
	public void checkForCharStrike(Object obj)
	{
		HitBox box = this.getHitBox();
		int left = box.getLeft();
		int top = box.getTop();
		int right = box.getRight();
		int bottom = box.getBottom();
		ArrayList<AbstractCharacter> chars = Game.getChars();
		
		for(AbstractCharacter gc: chars)
		{
			HitBox hb = gc.getHitBox();
			boolean atGoodYForStrike = bottom > hb.getTop() && top < hb.getBottom();
			boolean isHitOnLeft = left + getVelocity() < hb.getRight() && left > hb.getLeft() && atGoodYForStrike;
			boolean isHitOnRight = right + getVelocity() > hb.getLeft() && right < hb.getRight() && atGoodYForStrike;
			
			if(isHitOnLeft || isHitOnRight)
			{
				Game.removeShot(this);
				gc.removeHp(DAMAGE);
				return;
			}
		}
	}
}
