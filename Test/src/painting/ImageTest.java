package painting;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JApplet;

@SuppressWarnings("serial")
public class ImageTest extends JApplet
{
	@Override
	public void init()
	{
		setSize(500, 500);
	}
	
    @Override
	public void paint(Graphics g)
    {
    	int width = 0, height = 0;
    	BufferedImage img = null;
		try
		{
		    img = ImageIO.read(new File("C:\\Users\\Joshua\\Desktop\\duke_skateboard.jpg"));
//		    img = ImageIO.read(new File("C:\\Users\\Joshua\\Pictures\\funny\\DOGE.png"));
		    width = img.getWidth();
		    height = img.getHeight();
		}
		catch (IOException e)
		{
			System.out.println("404");
		}
		
		g.drawImage(img, 0, 0, width, height, 0, 	 0, width, height, null);
		
		try{Thread.sleep(2000);}catch(InterruptedException e){}
		
		g.drawImage(img, 0, 0, width, height, width, 0, 0,     height, null);
    }
}
