package shoot;

import java.util.ArrayList;

import main.Game;
import main.HitBox;
import main.Platform;
import character.AbstractCharacter;

public class DiscShot extends AbstractShot
{
	public static final int SPEED = 10;
	public static final int HEIGHT = 4;
	public static final int DAMAGE = 50;
	public static final int ARM_SPACE = 10;
	public static final int FRAMES_BETWEEN_DAMAGE = 15;
	private static final String[] imgPaths = {"images/weapons/disc1.png", "images/weapons/disc2.png"};
	private boolean hasBounced = false;
	
	public DiscShot(AbstractCharacter gc)
	{
		super(gc, SPEED, HEIGHT, ARM_SPACE, imgPaths);
	}

	@Override
	public void animate(int frameCount)
	{
		checkForCharStrike(frameCount);
		this.checkForWallStrike(hasBounced);
		setLeft(super.getHitBox().getLeft() + super.getVelocity());
		
		int numOfImgs = imgPaths.length;
		int framesToDisplayEachImg = 10;
		setImage((frameCount / framesToDisplayEachImg) % numOfImgs);
	}
	
	@Override
	public void checkForCharStrike(Object frameCount)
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
				if(((int) frameCount - gc.getPrevDamageFrame()) > FRAMES_BETWEEN_DAMAGE)
				{
					gc.removeHp(DAMAGE);
					gc.setPrevDamageFrame((int) frameCount);
				}
				return;
			}
		}
	}
	
	public void checkForWallStrike(boolean deleteOnImpact)
	{
		HitBox box = this.getHitBox();
		int left = box.getLeft();
		int top = box.getTop();
		int right = box.getRight();
		int bottom = box.getBottom();
		ArrayList<Platform> map = Game.getMap();
		
		for(Platform p: map)
		{
			HitBox hb = p.getHitBox();
			boolean atGoodYForStrike = bottom > hb.getTop() && top < hb.getBottom();
			boolean isHitOnLeft = left + getVelocity() < hb.getRight() && left > hb.getLeft() && atGoodYForStrike;
			boolean isHitOnRight = right + getVelocity() > hb.getLeft() && right < hb.getRight() && atGoodYForStrike;
			
			if(isHitOnLeft || isHitOnRight)
			{
				if(deleteOnImpact)
				{		
					Game.removeShot(this);
					return;
				}
				else
				{
					setVelocity(-getVelocity());
					hasBounced = true;
				}
			}
		}
	}
}
