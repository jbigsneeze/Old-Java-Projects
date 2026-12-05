package character;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

//TODO images for animation
public class Hero extends AbstractCharacter
{
	public static final int HEIGHT = 30;
	public static final int HP = 1;
	public static final int SPEED = 9;
	public static final String FALLING_IMG = "images/characters/josh.png";
	private BufferedImage fallingImg;
	public static final String[] IMGPATHS =
	{
		FALLING_IMG
	};

	public Hero(int left, int top)
	{
		super(left, top, HEIGHT, IMGPATHS);
		setHp(HP);
		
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
				System.out.println("asfdg");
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
			setImage((frameCount / framesToDisplayEachImg) % numOfImgs);
		}
	}
}
