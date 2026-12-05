package solver;

import static solver.InputUtil.SCAN_HEIGHT;
import static solver.InputUtil.SCAN_WIDTH;
import static solver.InputUtil.TILE_WIDTH;

import java.awt.AWTException;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.io.IOException;
import java.util.ArrayDeque;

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
     * In milliseconds
     */
    private static final int CLICK_DELAY_INCREMENT_SIZE = 10;
    
    private ArrayDeque<TileData> tilesToClick = new ArrayDeque<>();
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
        
        origin = InputUtil.readTiles(tileArray);
        
        findTilesToClick();
        
//        debugInfo();
        
        if(tilesToClick.isEmpty())
        {
            cleanUpForRestart(ui);
            return;
        }

        zing(clickDelay, ui);
    }

    // TODO bound pair detection, probability density comparison
    // TODO measure the time taken by this method. Does it need to be optimized? There are four levels of nested loops
    // TODO don't flag-click multiple numbers by the same mine
        // For each cluster of tiles to click, cull all but the one neighboring the most hidden tiles.
        // Define cluster (for now) as tiles which are orthogonal
    private void findTilesToClick()
    {
        for(int y = 1; y < tileArray[0].length - 1; y++)
        {
            for(int x = 1; x < tileArray.length - 1; x++)
            {
                if(tileArray[x][y].getValue() >= 1 &&
                   tileArray[x][y].getValue() <= 8)
                {
                    int adjacentHiddenTiles = 0;
                    int adjacentFlagTiles = 0;
                    
                    // TODO will these array indices always be positive? Test at 0
                    for(int yi = y - 1; yi <= y + 1; yi++)
                    {
                        for(int xi = x - 1; xi <= x + 1; xi++)
                        {
                            if(tileArray[xi][yi] == Tile.TILE_HIDDEN)
                            {
                                adjacentHiddenTiles++;
                            }
                            else if(tileArray[xi][yi] == Tile.TILE_FLAG)
                            {
                                adjacentFlagTiles++;
                            }
                        }
                    }
                    
                    boolean equalFlagsWithHidden = adjacentHiddenTiles > 0 &&
                        adjacentFlagTiles == tileArray[x][y].getValue();
                    boolean equalSumFlagsHidden = adjacentHiddenTiles > 0 &&
                        adjacentFlagTiles + adjacentHiddenTiles == tileArray[x][y].getValue();
                    
                    if(equalFlagsWithHidden)
                    {
                        tilesToClick.add(new TileData(x, y, adjacentHiddenTiles,
                            InputEvent.BUTTON1_DOWN_MASK)); //safe
                    }
                    else if(equalSumFlagsHidden)
                    {
                        tilesToClick.add(new TileData(x, y, adjacentHiddenTiles,
                            InputEvent.BUTTON3_DOWN_MASK)); //mines
                    }
                    
                    
                }
            }
        }
        
//        debugInfo();
    }
    
    private void zing(int delay, UI ui)
        throws NullPointerException, ScreenNotMaximizedException,
        IOException, UnexpectedImageSizeException
    {
        Point screenTarget = new Point();
        
        while(!tilesToClick.isEmpty())
        {
            TileData target = tilesToClick.pop();
            if(didMouseMove(screenTarget))
            {
                cleanUpForRestart(ui);
                return;
            }
            
            screenTarget.x = origin.x + target.x*TILE_WIDTH + TILE_WIDTH/2;
            screenTarget.y = origin.y + target.y*TILE_WIDTH + TILE_WIDTH/2;
            
            click(screenTarget, target.mouseButton);
            sleep(delay);
        }
        
        cleanUpForRestart(ui);
        start(ui);
    }
    
    private void click(Point p, int mouseButton)
    {
        robot.mouseMove(p.x, p.y);
        robot.mousePress(mouseButton);
        robot.mouseRelease(mouseButton);
    }

    private boolean didMouseMove(Point previous)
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
        tilesToClick.clear();
        
        for(int x = 0; x < tileArray.length; x++)
        {
            for(int y = 0; y < tileArray[0].length; y++)
            {
                tileArray[x][y] = Tile.TILE_FLAG;
            }
        }
        origin = null;
        ui.setButtonEnabled(true);
    }
    
    private void debugInfo()
    {
        for(int y = 0; y < tileArray[0].length; y++)
        {
            for(int x = 0; x < tileArray.length; x++)
            {
                String s = "";
                if(tilesToClick.contains(new TileData(x,y,0,InputEvent.BUTTON1_DOWN_MASK)))
                {
                    s += "S"; // safe
                }
                else if(tilesToClick.contains(new TileData(x,y,0,InputEvent.BUTTON3_DOWN_MASK)))
                {
                    s += "M"; // mine
                }
                s += debugInfoHelper(tileArray[x][y].getValue());
                System.out.printf("%3s", s);
            }
            System.out.println();
        }
        
        System.out.printf("%d ripe tiles:\n", tilesToClick.size());
        for(TileData pb: tilesToClick)
            System.out.printf("(%d,%d) - %s\n", pb.x, pb.y,
                (pb.mouseButton == InputEvent.BUTTON1_DOWN_MASK ? "safe" : "mine"));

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