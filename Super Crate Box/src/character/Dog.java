package character;

import java.util.Random;

public class Dog extends AbstractCharacter
{
	public static final int HEIGHT = 40;
	public static final int HP = 20;
	public static final int SPEED = 4;
	public static final String[] IMGPATHS =
	{
		"images/characters/dog/Quadruped_Walk_Cycle_F1.png",
		"images/characters/dog/Quadruped_Walk_Cycle_F4.png",
		"images/characters/dog/Quadruped_Walk_Cycle_F7.png",
		"images/characters/dog/Quadruped_Walk_Cycle_F10.png",
		"images/characters/dog/Quadruped_Walk_Cycle_F13.png",
		"images/characters/dog/Quadruped_Walk_Cycle_F16.png",
		"images/characters/dog/Quadruped_Walk_Cycle_F19.png",
		"images/characters/dog/Quadruped_Walk_Cycle_F22.png"
	};
	//so that all the members of this class won't be doing the same animation at the same time
	private final int animateOffset = new Random().nextInt(100);
	
	public Dog(int left, int top)
	{
		super(left, top, HEIGHT, IMGPATHS);
		setHp(HP);
		setSpeed(SPEED * isFacingLeft());
	}

	@Override
	public void animate(int frameCount)
	{
		int numOfImgs = IMGPATHS.length;
		int framesToDisplayEachImg = 2;
		setImage((animateOffset + frameCount / framesToDisplayEachImg) % numOfImgs);
	}
}