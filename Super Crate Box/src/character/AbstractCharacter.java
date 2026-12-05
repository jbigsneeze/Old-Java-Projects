package character;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javax.imageio.ImageIO;

import main.Game;
import main.HitBox;

public abstract class AbstractCharacter
{
	private HitBox hitbox;
	private int hp, speed, frameOfPrevDamage;
	private int isFacingLeft; //always +1 or -1
	private BufferedImage currentImg;
	private ArrayList<BufferedImage> images = new ArrayList<>();

	public AbstractCharacter(int left, int top, int height, String[] imgPaths)
	{
		readImages(imgPaths);

		Random r = new Random();
		double RorL = (r.nextInt(2) - 0.5) * 2;
		if(RorL == -1) setFacingLeft(1);
		else setFacingLeft(-1);

		double width = ((double) currentImg.getWidth() / (double) currentImg.getHeight()) * height;
		left -= width / 2.0;
		hitbox = new HitBox(left, top, (int) width, height, true);
	}

	public abstract void animate(int frameCount);

	public void readImages(String[] imgPaths)
	{
		for(String imgPath: imgPaths)
		{
			try
			{
				images.add(ImageIO.read(new File("src/" + imgPath)));
			}
			catch(IOException e)
			{
				try
				{
					images.add(ImageIO.read(new File("Super Crate Box/" + imgPath)));
				}
				catch (IOException e1)
				{
					System.out.println("404\nImage not found:\n" + imgPath);
					System.out.println("AbstractCharacter.readImages()");
					System.exit(1);
				}
			}
		}
		currentImg = images.get(0);
	}

	public void die()
	{
		Game.removeChar(this);
	}

	public int getHp()
	{
		return hp;
	}

	public void removeHp(int hp)
	{
		this.hp -= hp;
		if(this.hp <= 0) die();
	}

	public void setHp(int hp)
	{
		this.hp = hp;
	}

	public int getSpeed()
	{
		return speed;
	}

	public void setSpeed(int speed)
	{
		this.speed = speed;
	}

	public int isFacingLeft()
	{
		return isFacingLeft;
	}

	public void setFacingLeft(int isFacingLeft)
	{
		this.isFacingLeft = isFacingLeft;
	}

	public BufferedImage getImage()
	{
		return currentImg;
	}

	public void setImage(int index)
	{
		currentImg = images.get(index);
	}

	public void setImage(BufferedImage bi)
	{
		currentImg = bi;
	}

	public HitBox getHitBox()
	{
		return hitbox;
	}

	public int getPrevDamageFrame()
	{
		return frameOfPrevDamage;
	}

	public void setPrevDamageFrame(int arg)
	{
		frameOfPrevDamage = arg;
	}
}
