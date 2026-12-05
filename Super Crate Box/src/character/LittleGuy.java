package character;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

public class LittleGuy extends AbstractCharacter
{
	public static final int HEIGHT = 30;
	public static final int HP = 20;
	public static final int SPEED = 4;
	public static final String FALLING_IMG = "images/characters/little_guy/little_guy_fall.png";
	private BufferedImage fallingImg;
	public static final String[] IMGPATHS =
	{
		"images/characters/little_guy/little_guy_01.png",
		"images/characters/little_guy/little_guy_02.png",
		"images/characters/little_guy/little_guy_03.png",
		"images/characters/little_guy/little_guy_04.png",
		"images/characters/little_guy/little_guy_05.png",
		"images/characters/little_guy/little_guy_06.png",
		"images/characters/little_guy/little_guy_07.png",
		"images/characters/little_guy/little_guy_08.png",
		"images/characters/little_guy/little_guy_09.png",
		"images/characters/little_guy/little_guy_10.png",
		"images/characters/little_guy/little_guy_11.png",
		"images/characters/little_guy/little_guy_12.png"
	};
	//so that all the members of this class won't be doing the same animation at the same time
	private final int animateOffset = new Random().nextInt(100);
	
	public LittleGuy(int left, int top)
	{
		super(left, top, HEIGHT, IMGPATHS);
		setHp(HP);
		setSpeed(SPEED * isFacingLeft());
		
		try
		{
			fallingImg = ImageIO.read(new File("src/" + FALLING_IMG));
		}
		catch(IOException e)
		{
			try
			{
				fallingImg = ImageIO.read(new File("Super Crate Box/" + FALLING_IMG));
			}
			catch (IOException e1)
			{
				System.err.println("404\nImage not found:\n" + FALLING_IMG);
				System.exit(1);
			}
		}
	}

	@Override
	public void animate(int frameCount)
	{
		if(getHitBox().getGrav().getStatus() == GravityEvent.FALLING)
		{
			setImage(fallingImg);
		}
		else
		{
			int numOfImgs = IMGPATHS.length;
			int framesToDisplayEachImg = 2;
			setImage((animateOffset + frameCount / framesToDisplayEachImg) % numOfImgs);
		}
	}
}