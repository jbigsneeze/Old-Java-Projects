package solver;

import java.awt.*;
import java.awt.image.BufferedImage;

public final class InputUtil
{
	public static final int TILE_SIZE = 30;
	public static final int LINE_SIZE = 2;
	public static final int GRAY = -2368549;
	public static final int WHITE = -1;
	public static final int SCREEN_WIDTH;
	public static final int SCREEN_HEIGHT;
	public static final int SCAN_WIDTH;
	public static final int SCAN_HEIGHT;
	
	static
	{
		GraphicsDevice gd =
			GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		SCREEN_WIDTH = gd.getDisplayMode().getWidth();
		SCREEN_HEIGHT = gd.getDisplayMode().getHeight();
		SCAN_WIDTH = SCREEN_WIDTH - 270;
		SCAN_HEIGHT = SCREEN_HEIGHT - 80;
	}
	
	static BufferedImage screenshot(int x, int y)
	{
		Robot r = null;
		try	{
			r = new Robot();
		} catch (AWTException e) {
			e.printStackTrace();
			System.exit(1);
		}
		Rectangle rect = new Rectangle(x, y, SCAN_WIDTH, SCAN_HEIGHT);
		return r.createScreenCapture(rect);
	}

	static Point getAlignment(BufferedImage white, BufferedImage gray)
		throws ScreenNotMaximizedException
	{
		Robot r = null;
		try	{
			r = new Robot();
		} catch (AWTException e) {
			e.printStackTrace();
			System.exit(1);
		}
		int size = (TILE_SIZE + LINE_SIZE)*6;
		Rectangle rect = new Rectangle(0, 0, size, size);
		BufferedImage snip =  r.createScreenCapture(rect);
		for(int x = 0; x < size - TILE_SIZE; x++)
			for(int y = 0; y < size - TILE_SIZE; y++)
			{
				BufferedImage probe = snip.getSubimage(x, y, TILE_SIZE, TILE_SIZE);
				if(isPartialTileEqual(probe, white) || isPartialTileEqual(probe, gray))
					return new Point(x, y);
			}

		throw new ScreenNotMaximizedException(
			"Can't find the grid at mienfield.com. Please put your browser in full screen mode. (F11)");
	}

	private static boolean isPartialTileEqual(BufferedImage img1, BufferedImage img2)
	{
		Rectangle cutout = new Rectangle(9, 7, 12, 15);
		for(int x = 0; x < TILE_SIZE; x++)
			for(int y = 0; y < TILE_SIZE; y++)
			{
				if(!cutout.contains(x, y))
					if(img1.getRGB(x, y) != img2.getRGB(x, y))
						return false;
			}
		return true;
	}

	static boolean isTileEqual(BufferedImage img1, BufferedImage img2)
	{
		if(img1.getWidth() != TILE_SIZE || img2.getWidth() != TILE_SIZE ||
			img1.getHeight() != TILE_SIZE || img2.getHeight() != TILE_SIZE)
		{
			System.err.println("Unexpected tile image size!");
			return false;
		}
		for(int x = 0; x < TILE_SIZE; x++)
		{
			for(int y = 0; y < TILE_SIZE; y++)
			{
				if(img1.getRGB(x, y) != img2.getRGB(x, y))
					return false;
			}
		}
		return true;
	}	
}