package solver;

import static solver.InputUtil.SCAN_HEIGHT;
import static solver.InputUtil.SCAN_WIDTH;
import static solver.InputUtil.TILE_BORDER_WIDTH;
import static solver.InputUtil.TILE_CENTER_WIDTH;
import static solver.InputUtil.TILE_WIDTH;

import java.awt.AWTException;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayDeque;

import javax.imageio.ImageIO;

public final class Bot
{
    public enum Tile
    {
        TILE_CLEARED(0),
        TILE_1      (1),
        TILE_2      (2),
        TILE_3      (3),
        TILE_4      (4),
        TILE_5      (5),
        TILE_6      (6),
        TILE_7      (7),
        TILE_8      (8),
        TILE_HIDDEN (9),
        TILE_FLAG   (10);

        private final int value;
        
        private static final Tile[] VALUES = values();
        
        Tile(int value)
        {
            this.value = value;
        }
        
        public int getValue()
        {
            return value;
        }
        
        public static Tile atIndex(int i)
        {
            // TODO out of bounds handling
            return VALUES[i];
        }
    }

    /**
     * Excludes flagged tiles
     */
    public static final int TILE_TYPES = 10;
    /**
     * In milliseconds
     */
    private static final int CLICK_DELAY_INCREMENT_SIZE = 10;
    
    private ArrayDeque<PointBtn> todo = new ArrayDeque<>();
    private BufferedImage[][] tileImgArray;
    private Tile[][] tileArray;
    private Point origin;
    private Robot robot;
    /**
     * To avoid rate limiting (in ms)
     */
    private int clickDelay = 150;

    private Bot()
    {
        try {
            robot = new Robot();
        } catch (AWTException e) {
            e.printStackTrace();
        }
        
        tileImgArray = new BufferedImage[SCAN_WIDTH / TILE_WIDTH]
                                        [SCAN_HEIGHT / TILE_WIDTH];
        tileArray = new Tile[SCAN_WIDTH / TILE_WIDTH]
                            [SCAN_HEIGHT / TILE_WIDTH];
        
        for(int x = 0; x < tileArray.length; x++)
        {
            for(int y = 0; y < tileArray[0].length; y++)
            {
                tileArray[x][y] = Tile.TILE_FLAG;
            }
        }
        
        @SuppressWarnings("unused")
        UI ui = new UI(this);
    }

    public int getClickDelay()
    {
        return clickDelay;
    }

    public void increaseClickDelay()
    {
        clickDelay += CLICK_DELAY_INCREMENT_SIZE;
    }

    public void decreaseClickDelay()
    {
        if(clickDelay > CLICK_DELAY_INCREMENT_SIZE)
        {
            clickDelay -= CLICK_DELAY_INCREMENT_SIZE;
        }
    }

    void start(UI ui) throws
        ScreenNotMaximizedException, IOException, NullPointerException, UnexpectedImageSizeException
    {
        ui.setButtonEnabled(false);
        ui.setMessage("");
        
        readTiles();
//        debugInfo();
        
        findRipeTiles();
        
        if(todo.isEmpty())
        {
            cleanUpForRestart(ui);
            return;
        }
        
//        debugInfo();

        zing(clickDelay, ui);
    }

    // TODO move this method to InputUtil maybe
    private void readTiles() throws
        ScreenNotMaximizedException, IOException, FileNotFoundException, UnexpectedImageSizeException
    {
        File hiddenWBordersImgFile = new File("resources/hidden_with_borders.png");
        File clearedWBordersImgFile = new File("resources/cleared_with_borders.png");
        BufferedImage hiddenWBordersImg = ImageIO.read(hiddenWBordersImgFile);
        BufferedImage clearedWBordersImg = ImageIO.read(clearedWBordersImgFile);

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

        origin = InputUtil.getAlignmentOffsets(hiddenWBordersImg, clearedWBordersImg);
        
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
//                    boolean cursor = tileImgArray[x][y].getRGB(1, 1) == -16755565;
//                    boolean errorCursor = tileImgArray[x][y].getRGB(1, 1) == -55808;
//                    if(errorCursor || cursor)
//                    {
//                        tileArray[x][y] = Tile.TILE_CLEARED;
//                        break;
//                    }
                }
            }
        }
    }
    
    // TODO bound pair detection, probability density comparison
    // TODO don't flag-click multiple numbers by the same mine
    private void findRipeTiles()
    {
        for(int y = 1; y < tileArray[0].length - 1; y++)
        {
            for(int x = 1; x < tileArray.length - 1; x++)
            {
                if(tileArray[x][y].getValue() >= 1 &&
                   tileArray[x][y].getValue() <= 8)
                {
                    int adjacentHidden = 0;
                    int adjacentFlags = 0;
                    for(int xi = x - 1; xi <= x + 1; xi++)
                    {
                        for(int yi = y - 1; yi <= y + 1; yi++)
                        {
                            if(tileArray[xi][yi] == Tile.TILE_HIDDEN)
                            {
                                adjacentHidden++;
                            }
                            else if(tileArray[xi][yi] == Tile.TILE_FLAG)
                            {
                                adjacentFlags++;
                            }
                        }
                    }
                    
                    boolean equalFlagsWithHidden = adjacentHidden > 0 &&
                        adjacentFlags == tileArray[x][y].getValue();
                    boolean equalSumFlagsHidden = adjacentHidden > 0 &&
                        adjacentFlags + adjacentHidden == tileArray[x][y].getValue();
                    
                    if(equalFlagsWithHidden)
                    {
                        todo.push(new PointBtn(x, y, InputEvent.BUTTON1_DOWN_MASK)); //safe
                    }
                    else if(equalSumFlagsHidden)
                    {
                        todo.push(new PointBtn(x, y, InputEvent.BUTTON3_DOWN_MASK)); //mines
                    }
                }
            }
        }
    }
    
    private void zing(int delay, UI ui)
        throws NullPointerException, ScreenNotMaximizedException, IOException, UnexpectedImageSizeException
    {
        PointBtn screenTarget = new PointBtn();
        while(!todo.isEmpty())
        {
            PointBtn target = todo.removeLast();
            if(testMouseMoved(screenTarget))
            {
                cleanUpForRestart(ui);
                return;
            }
            
            screenTarget = new PointBtn(origin.x + target.x*TILE_WIDTH + TILE_WIDTH/2,
                                         origin.y + target.y*TILE_WIDTH + TILE_WIDTH/2,
                                         target.button);
            click(screenTarget);
            sleep(delay);
        }
        cleanUpForRestart(ui);
        start(ui);
    }
    
    private void click(PointBtn pt)
    {
        robot.mouseMove(pt.x, pt.y);
        robot.mousePress(pt.button);
        robot.mouseRelease(pt.button);
    }

    private boolean testMouseMoved(Point previous)
    {
        if(previous.equals(new Point()))
            return false;
        return !MouseInfo.getPointerInfo().getLocation().equals(previous);
    }
    
    private void sleep(int millis)
    {
        try
        {
            Thread.sleep(millis);
        } catch(InterruptedException e) {}
    }

    void cleanUpForRestart(UI ui)
    {
        while(!todo.isEmpty())
            todo.pop();
        for(int x = 0; x < tileArray.length; x++)
            for(int y = 0; y < tileArray[0].length; y++)
            {
                tileArray[x][y] = Tile.TILE_FLAG;
                tileImgArray[x][y] = null;
            }
        origin = null;
        ui.setButtonEnabled(true);
    }
    
    @SuppressWarnings("unused")
    private void debugInfo()
    {
        for(int y = 0; y < tileArray[0].length; y++)
        {
            for(int x = 0; x < tileArray.length; x++)
            {
                String s = "";
                if(todo.contains(new Point(x,y)))
                    s += "R";
                s += debugInfoHelper(tileArray[x][y].getValue());
                System.out.printf("%3s", s);
            }
            System.out.println();
        }
        
//        System.out.printf("%d ripe tiles", todo.size());
//        for(Point p: todo)
//            System.out.printf("(%d,%d)", p.x, p.y);

        System.out.println();
        System.out.println();
    }
    
    private char debugInfoHelper(int value)
    {
        switch(value)
        {
        case  0: return ' ';
        case  1:
        case  2:
        case  3:
        case  4:
        case  5:
        case  6:
        case  7:
        case  8: return (char)(value + '0');
        case  9: return '@';
        case 10: return 'F';
            
        default: return '?';
        }
    }

    public static void main(String[] args)
    {
        @SuppressWarnings("unused")
        Bot bot = new Bot();
        
//        System.out.println(InputUtil.screenshot(0, 0).getRGB(50, 100));
        

//        File file0 = new File("resources/0.png");
//        File file2 = new File("resources/2.png");
//        try
//        {
//            BufferedImage img0 = ImageIO.read(file0);
//            BufferedImage img2 = ImageIO.read(file2);
//            
//            System.out.println(InputUtil.isTileEqual(img0, img2));
//        }
//        catch(Exception e)
//        {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        }
    }
}