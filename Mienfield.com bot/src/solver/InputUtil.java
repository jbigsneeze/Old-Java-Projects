package solver;

import java.awt.AWTException;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.image.BufferedImage;

public final class InputUtil
{
    /**
     * <pre>
     * <------------ TILE_WIDTH ------------->
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ @ @ . . . b b b b
     * b b b b . . . @ @ @ @ @ @ . . . b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * </pre>
     */
	public static final int TILE_WIDTH = 20;
    /**
     * <pre>
     * TILE_BORDER_WIDTH
     * <-----> 
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ @ @ . . . b b b b
     * b b b b . . . @ @ @ @ @ @ . . . b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * </pre>
     */
	public static final int TILE_BORDER_WIDTH = 4;
    /**
     * <pre>
     *            TILE_CENTER_WIDTH
     *         <---------------------> 
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . . . @ @ . . . . . b b b b
     * b b b b . . . @ @ @ @ @ @ . . . b b b b
     * b b b b . . . @ @ @ @ @ @ . . . b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * b b b b b b b b b b b b b b b b b b b b
     * </pre>
     */
	public static final int TILE_CENTER_WIDTH = TILE_WIDTH - 2*TILE_BORDER_WIDTH;
	
	public static final int SCREEN_WIDTH;
	public static final int SCREEN_HEIGHT;
	public static final int SCAN_WIDTH;
	public static final int SCAN_HEIGHT;
	public static final int IGNORED_EAST_REGION_WIDTH = 270;
	public static final int IGNORED_SOUTH_REGION_HEIGHT = 50;
	
	static
	{
		GraphicsDevice gd =
			GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		SCREEN_WIDTH = gd.getDisplayMode().getWidth();
		SCREEN_HEIGHT = gd.getDisplayMode().getHeight();
		
		// This is because the UI of the website covers some tiles
		SCAN_WIDTH = SCREEN_WIDTH - IGNORED_EAST_REGION_WIDTH;
		SCAN_HEIGHT = SCREEN_HEIGHT - IGNORED_SOUTH_REGION_HEIGHT;
	}
	
	static BufferedImage screenshot(int x, int y, int width, int height)
	{
		Robot r = null;
		try	{
			r = new Robot();
		} catch (AWTException e) {
			e.printStackTrace();
			System.exit(1);
		}
		Rectangle rect = new Rectangle(x, y, width, height);
		return r.createScreenCapture(rect);
	}

	/**
	 * Finds the x and y offsets (in pixels) needed to align the current view of the minefield
	 * with an ideal grid of mines
	 */
	static Point getAlignmentOffsets(BufferedImage clearedImg, BufferedImage hiddenImg)
		throws ScreenNotMaximizedException
	{
		int size = 6 * TILE_WIDTH;
		BufferedImage snip =  screenshot(0, 0, size, size);
		
		for(int x = 0; x < size - TILE_WIDTH; x++)
		{
			for(int y = 0; y < size - TILE_WIDTH; y++)
			{
				BufferedImage probe = snip.getSubimage(x, y, TILE_WIDTH, TILE_WIDTH);
				
				// Taking advantage of how cleared tiles and numbered tiles have the same border
				if(isPartialTileEqual(probe, clearedImg) ||
				   isPartialTileEqual(probe, hiddenImg))
				{
					return new Point(x, y);
				}
			}
		}
		
		throw new ScreenNotMaximizedException(
			"Can't find the grid at https://m3o.io/. Please zoom out fully and put your browser in full screen mode. (F11)");
	}

	/**
	 * Checks whether the upper and left borders of img1 and img2 match. If so, it means we've found
	 * the correct pixels offsets. 
	 */
	private static boolean isPartialTileEqual(BufferedImage img1, BufferedImage img2)
	{
		Rectangle centerCutout = new Rectangle(TILE_BORDER_WIDTH, TILE_BORDER_WIDTH,
		    TILE_CENTER_WIDTH, TILE_CENTER_WIDTH);
		for(int x = 0; x < TILE_WIDTH; x++)
		{
			for(int y = 0; y < TILE_WIDTH; y++)
			{
                // Skip center pixels since we don't care about what number it is
                if(!centerCutout.contains(x, y) &&
                   img1.getRGB(x, y) != img2.getRGB(x, y))
                {
                    return false;
                }
			}
		}
		return true;
	}

	static boolean isTileEqual(BufferedImage img1, BufferedImage img2)
	    throws UnexpectedImageSizeException
	{
		if(img1.getWidth() != TILE_CENTER_WIDTH || img2.getWidth() != TILE_CENTER_WIDTH ||
		   img1.getHeight() != TILE_CENTER_WIDTH || img2.getHeight() != TILE_CENTER_WIDTH)
		{
			throw new UnexpectedImageSizeException(
			    "Unexpected tile image size! Check images in resources folder.");
		}

        for(int y = 0; y < TILE_CENTER_WIDTH; y++)
        {
    		for(int x = 0; x < TILE_CENTER_WIDTH; x++)
    		{
				if(img1.getRGB(x, y) != img2.getRGB(x, y))
					return false;
			}
		}
		return true;
	}	
}
