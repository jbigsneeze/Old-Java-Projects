package solver;

import java.awt.AWTException;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.imageio.ImageIO;

import solver.Bot.Tile;

public final class InputUtil
{
    /**
     * Excludes flagged tiles
     */
    public static final int TILE_TYPES = 10;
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
    
    public static final int CORNER_COLOR = 0xFF3C3C3C; // Dark gray
    public static final int RGB_MASK  = 0x00FFFFFF; // keeps only R, G, B
    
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
        try {
            r = new Robot();
        } catch (AWTException e) {
            e.printStackTrace();
            System.exit(1);
        }
        Rectangle rect = new Rectangle(x, y, width, height);
        return r.createScreenCapture(rect);
    }

    static Point readTiles(Tile[][] tileArray)
        throws ScreenNotMaximizedException, IOException, 
        FileNotFoundException, UnexpectedImageSizeException
    {
        BufferedImage[][] tileImgArray =
            new BufferedImage[SCAN_WIDTH / TILE_WIDTH][SCAN_HEIGHT / TILE_WIDTH];
        
        BufferedImage hiddenWBordersImg = ImageIO.read(new File("resources/hidden_with_borders.png"));
        BufferedImage clearedWBordersImg = ImageIO.read(new File("resources/cleared_with_borders.png"));
    
        // Indices of image array match the pictured numbers. 
        File[] numberImgFiles = new File[TILE_TYPES];
        for(int i = 0; i < TILE_TYPES; i++)
        {
            numberImgFiles[i] = new File(String.format("resources/%d.png", i));
        }
        
        BufferedImage[] numberImgs = new BufferedImage[TILE_TYPES];
        for(int i = 0; i < TILE_TYPES; i++)
        {
            numberImgs[i] = ImageIO.read(numberImgFiles[i]);
        }
    
        // TODO only get offsets once per Start button press, not every time readTiles() is called
        Point origin = InputUtil.getAlignmentOffsets(hiddenWBordersImg, clearedWBordersImg);
        System.out.println("Screen offset: " + origin);
        
        BufferedImage screenSnip = InputUtil.screenshot(origin.x, origin.y, SCAN_WIDTH, SCAN_HEIGHT);
    
        for(int y = 0; y < tileImgArray[0].length; y++)
        {
            for(int x = 0; x < tileImgArray.length; x++)
            {
                // We're only comparing the center of each tile, excluding the border on all sides
                int subImageLeft = TILE_BORDER_WIDTH + x*TILE_WIDTH;
                int subImageTop = TILE_BORDER_WIDTH + y*TILE_WIDTH;
                tileImgArray[x][y] = screenSnip.getSubimage(
                        subImageLeft, subImageTop, TILE_CENTER_WIDTH, TILE_CENTER_WIDTH);
    
                // TODO optimization: check the tiles by color. Should be
                // able to determine tile in only one or two getRGB() calls per tile
                for(int i = 0; i < TILE_TYPES; i++)
                {
                    if(InputUtil.isTileEqual(numberImgs[i], tileImgArray[x][y]))
                    {
                        tileArray[x][y] = Tile.atIndex(i);
                        break;
                    }
                    
                    //account for colored mouse cursor in screenshot
                    //TODO get this color automatically to allow for any cursor
    //                boolean cursor = tileImgArray[x][y].getRGB(1, 1) == -16755565;
    //                boolean errorCursor = tileImgArray[x][y].getRGB(1, 1) == -55808;
    //                if(errorCursor || cursor)
    //                {
    //                    tileArray[x][y] = Tile.TILE_CLEARED;
    //                    break;
    //                }
                }
            }
        }
        
        return origin;
    }
    
    /**
     * Finds the x and y offsets (in pixels) needed to align the current view of the minefield
     * with an ideal grid of mines
     * TODO use corners to find offsets
     */
    private static Point getAlignmentOffsets(BufferedImage clearedImg, BufferedImage hiddenImg)
        throws ScreenNotMaximizedException, IOException
    {
        int screenshotSize = 2 * TILE_WIDTH;
        // TODO support multiple monitors
        BufferedImage screenshotImg =  screenshot(0, 0, screenshotSize, screenshotSize);
        
        BufferedImage cornersImg = ImageIO.read(new File("resources/tile_corners.png"));
        int cornersImgSize = cornersImg.getWidth();
        
        for(int x = 0; x < screenshotSize - TILE_WIDTH; x++)
        {
            for(int y = 0; y < screenshotSize - TILE_WIDTH; y++)
            {
                BufferedImage potentialMatchImg = screenshotImg.getSubimage(
                    x, y, cornersImgSize, cornersImgSize);
                
                if(isCornerImageEqual(cornersImg, potentialMatchImg))
                {
                    return new Point(x + cornersImgSize/2, y + cornersImgSize/2);
                }
            }
        }
        
        throw new ScreenNotMaximizedException(
            "Can't find the grid at https://m3o.io/. Please zoom out " +
            "fully, select the Colorful Dark theme, and " +
            "put your browser in full screen mode. (F11)");
    }

    private static boolean isCornerImageEqual(BufferedImage templateImg, BufferedImage testImg)
    {
        // It just so happens (in Colorful Dark theme) that these two pixels never match CORNER_COLOR
        int width = testImg.getWidth();
        if((testImg.getRGB(0, 0) & RGB_MASK) == (CORNER_COLOR & RGB_MASK) ||
           (testImg.getRGB(width-1, width-1) & RGB_MASK) == (CORNER_COLOR & RGB_MASK))
        {
            return false;
        }
        
        boolean isCornerPixel;
        for(int y = 0; y < templateImg.getWidth(); y++)
        {
            for(int x = 0; x < templateImg.getWidth(); x++)
            {
                isCornerPixel =
                    x == 0 && y == 0 ||
                    x == 0 && y == templateImg.getWidth()-1 ||
                    x == templateImg.getWidth()-1 && y == 0 ||
                    x == templateImg.getWidth()-1 && y == templateImg.getWidth()-1;
                
                if(isCornerPixel) continue;
                
                int tempRGB = templateImg.getRGB(x, y);
                int testRGB = testImg.getRGB(x, y);
                if(tempRGB != testRGB)
                {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isTileEqual(BufferedImage img1, BufferedImage img2)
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
