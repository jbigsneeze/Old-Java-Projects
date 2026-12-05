package shoot;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.Game;
import main.HitBox;
import main.Platform;
import character.AbstractCharacter;

public abstract class AbstractShot
{
	private int velocity;
	private HitBox hitbox;
	private BufferedImage currentImg;
	private ArrayList<BufferedImage> images = new ArrayList<>();
	
	//TODO cooldown
	public AbstractShot(AbstractCharacter gc, int speed, int height, int armSpace, String[] imgPaths)
	{
		readImages(imgPaths);
		
		HitBox hb = gc.getHitBox();
		int left, top = hb.getTop() + hb.getHeight() / 2 - height / 2;
		double width = ((double) currentImg.getWidth() / (double) currentImg.getHeight()) * height;
		
		if(gc.isFacingLeft() == 1)
		{
			left = hb.getLeft() - armSpace - (int) width;
			velocity = -speed;
		}
		else
		{
			left = hb.getRight() + armSpace;
			velocity = speed;
		}
		
		hitbox = new HitBox(left, top, (int) width, height, true);
	}
	
	private void readImages(String[] imgPaths)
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
					System.err.println("404\nImage not found:\n" + imgPath);
					System.exit(1);
				}
			}
		}
		currentImg = images.get(0);
	}

	public abstract void animate(int frameCount);
	
	public abstract void checkForCharStrike(Object obj);

	public void checkForWallStrike()
	{
		int left = hitbox.getLeft();
		int top = hitbox.getTop();
		int right = hitbox.getRight();
		int bottom = hitbox.getBottom();
		ArrayList<Platform> map = Game.getMap();
		
		for(Platform p: map)
		{
			HitBox hb = p.getHitBox();
			boolean atGoodYForStrike = bottom > hb.getTop() && top < hb.getBottom();
			boolean isHitOnLeft = left + velocity < hb.getRight() && left > hb.getLeft() && atGoodYForStrike;
			boolean isHitOnRight = right + velocity > hb.getLeft() && right < hb.getRight() && atGoodYForStrike;
			
			if(isHitOnLeft || isHitOnRight)
			{
				Game.removeShot(this);
				return;
			}
		}
	}

	/**
	 * @param frameCount  
	 * @param radius 
	 */
	public static void explode(int frameCount, int radius)
	{
		
	}
	
	public HitBox getHitBox()
	{
		return hitbox;
	}
	
	public BufferedImage getImage()
	{
		return currentImg;
	}
	
	public void setImage(int index)
	{
		currentImg = images.get(index);
	}
	
	public int getVelocity()
	{
		return velocity;
	}
	
	public void setVelocity(int velocity)
	{
		this.velocity = velocity;
	}
	
	public void setLeft(int left)
	{
		hitbox.setLeft(left);
	}
	
	public void setTop(int top)
	{
		hitbox.setTop(top);
	}
}
