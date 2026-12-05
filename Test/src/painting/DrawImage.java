package painting;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.JApplet;

@SuppressWarnings("serial")
public class DrawImage extends JApplet
{
	@Override
	public void init()
	{
		setSize(500, 500);
	}
	
	@Override
	public void paint(Graphics g)
	{
		String imgPath = "C:\\Users\\Joshua\\Pictures\\game screenshots\\zombie.png";
		BufferedImage img = null;
		try
		{
			img = ImageIO.read(new File(imgPath));
		}
		catch (IOException e)
		{
			System.out.println("404 image not found");
			System.exit(1);
		}
		
		int height = 60;
		double imgWidth = img.getWidth();
		double imgHeight = img.getHeight();
		
		double width = (imgWidth / imgHeight) * height;
		
		g.drawImage(img, 0, 0, (int)width, height, 0, 0, (int)imgWidth, (int)imgHeight, null);
		
		Random r = new Random();
		while(true)
		{
			System.out.println((r.nextInt(2) - 0.5) * 2);
		}
	}
}
