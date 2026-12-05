package ewtetris;

import java.awt.*;

/**
 * This class handles the moving of shapes on the screen
 * 
 * @author Joshua Bicknese
 * @version 6/9/14
 */
public class Mover
{
    //Stores the coordinates of the center of the grid surrounding the current shape.
    private static double[] coords;

    //Store temporary Squares for rotating.
    private Square[][] grid2, grid1;

    private static Square[][] screen;

    public Mover()
    {
        coords = new double[2]; // {r, c}
        screen = new Square[21][10];
    }

    //for debugging
    public Square[][] getGrid(int whichOne)
    {
        switch(whichOne)
        {
            case 1: return grid1;
            case 2: return grid2;
            default: return null;
        }
    }

    public static Square[][] getScreen()
    {
        return screen;
    }

    public static void clearShape(Square[][] givenArea)
    {
        for(int r = 0; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                try
                {
                    if(givenArea[r][c].getStatus() == Square.FALLING)
                    {
                        givenArea[r][c].setStatus(Square.BLANK);
                        givenArea[r][c].setColor(Color.WHITE);
                    }
                } catch(ArrayIndexOutOfBoundsException e) {}
            }
        }
    }

    public static double[] getCoords()
    {
        return coords;
    }

    public static void setCoords(double row, double col)
    {
        coords[0] = row;
        coords[1] = col;
    }

    /**
     * Helper method for moveRight(); determines whether the current shape can move to the right
     * on the screen.
     * 
     * @return true if nothing blocks the current shape from moving to the right
     */
    public static boolean canMoveRight()
    {
        boolean shapeToTheRight, atRightEdge, isFalling;

        for(int r = 0; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                isFalling = (screen[r][c].getStatus() == Square.FALLING);
                atRightEdge = (c == 9);
                try
                {
                    shapeToTheRight = (screen[r][c + 1].getStatus() == Square.LANDED);
                }
                catch(ArrayIndexOutOfBoundsException e)
                {
                    shapeToTheRight = false;
                }
                if(isFalling)
                {
                    if(shapeToTheRight || atRightEdge)
                    {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Moves the current shape to the right on the screen.
     */
    public static void moveRight()
    {
        if(canMoveRight())
        {
            coords[1]++;
            for(int r = 0; r < 20; r++)
            {
                for(int c = 9; c >= 0; c--)
                {
                    if(screen[r][c].getStatus() == Square.FALLING)
                    {
                        screen[r][c + 1].setColor(screen[r][c].getColor());
                        screen[r][c + 1].setStatus(screen[r][c].getStatus());
                        screen[r][c].setColor(Color.WHITE);
                        screen[r][c].setStatus(Square.BLANK);
                    }
                }
            }
        }
    }

    /**
     * Helper method for moveLeft(); determines whether the current shape can move to the left on
     * the screen.
     * 
     * @return true if nothing blocks the current shape from moving to the left
     */
    public static boolean canMoveLeft()
    {
        boolean isFalling, shapeToTheLeft, atLeftEdge;

        for(int r = 0; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                isFalling = (screen[r][c].getStatus() == Square.FALLING);
                atLeftEdge = (c == 0);
                try
                {
                    shapeToTheLeft = (screen[r][c - 1].getStatus() == Square.LANDED);
                }
                catch(ArrayIndexOutOfBoundsException e)
                {
                    shapeToTheLeft = false;
                }
                if(isFalling)
                {
                    if(shapeToTheLeft || atLeftEdge)
                    {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Moves the current shape to the left on the screen.
     */
    public static void moveLeft()
    {
        if(canMoveLeft())
        {
            coords[1]--;
            for(int r = 0; r < 20; r++)
            {
                for(int c = 0; c < 10; c++)
                {
                    if(screen[r][c].getStatus() == Square.FALLING)
                    {
                        screen[r][c - 1].setColor(screen[r][c].getColor());
                        screen[r][c - 1].setStatus(screen[r][c].getStatus());
                        screen[r][c].setColor(Color.WHITE);
                        screen[r][c].setStatus(Square.BLANK);
                    }
                }
            }
        }
    }

    /**
     * Helper method for rotate(); determines whether the current shape can rotate in the given
     * direction.
     * 
     * @return true if nothing blocks the current shape from rotating in the given direction
     */
    public boolean canRotate()
    {
        int size;
        if(Tetris.getCurrentShape().equals("|"))//4x4 grid
        {
            size = 4;
        }
        else//3x3 grid
        {
            size = 3;
        }
        grid1 = new Square[size][size];

        int row = (int)coords[0] - 1;
        int column = (int)coords[1] - 1;
        try
        {   
            //copies the Squares containing the shape to grid1
            for(int r = 0; r < size; r++)
            {
                for(int c = 0; c < size; c++)
                {
                    grid1[r][c] = new Square(screen[row + r][column + c].getColor());
                    grid1[r][c].setStatus(screen[row + r][column + c].getStatus());
                }
            }
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            return false;
        }

        grid2 = new Square[size][size];
        for(int r = 0; r < size; r++)
        {
            for(int c = 0; c < size; c++)
            {
                grid2[r][c] = new Square(Color.WHITE);
            }
        }

        //rotates grid2 CW
        for(int r = 0; r < size; r++)
        {
            for(int c = 0; c < size; c++)
            {
                grid2[c][size - 1 - r].setStatus(grid1[r][c].getStatus());
                grid2[c][size - 1 - r].setColor(grid1[r][c].getColor());
            }
        }

        boolean grid1Landed, grid2Falling, grid2Landed, grid1Falling, rotateConflicts;
        //compares grid1 and its rotated version grid2 to test for bumping
        for(int r = 0; r < size; r++)
        {
            for(int c = 0; c < size; c++)
            {
                grid1Landed = (grid1[r][c].getStatus() == Square.LANDED);
                grid2Landed = (grid2[r][c].getStatus() == Square.LANDED);
                grid1Falling = (grid1[r][c].getStatus() == Square.FALLING);
                grid2Falling = (grid2[r][c].getStatus() == Square.FALLING);
                rotateConflicts = (grid1Landed && grid2Falling) || (grid1Falling && grid2Landed);
                if(rotateConflicts)
                {
                    return false;
                }
            }
        }

        //restores LANDED Squares in grid2 that were rotated
        for(int r = 0; r < size; r++)
        {
            for(int c = 0; c < size; c++)
            {
                //deletes rotated LANDED Squares
                if(grid2[r][c].getStatus() == Square.LANDED)
                {
                    grid2[r][c].setStatus(Square.BLANK);
                    grid2[r][c].setColor(grid1[r][c].getColor());
                }
                //overwrites incorrect BLANK Squares with LANDED ones
                if(grid1[r][c].getStatus() == Square.LANDED)
                {
                    grid2[r][c].setStatus(Square.LANDED);
                    grid2[r][c].setColor(grid1[r][c].getColor());
                }
            }
        }
        return true;
    }

    /**
     * Rotates the current shape on the screen in the given direction.
     */
    public void rotate()
    {
        if(Tetris.getCurrentShape().equals("O"))
        {
            return;
        }

        int size;
        if(Tetris.getCurrentShape().equals("|"))//4v4 grid
        {
            size = 4;
        }
        else//3x3 grid
        {
            size = 3;
        }

        if(canRotate())
        {
            int row = (int)coords[0] - 1;
            int column = (int)coords[1] - 1;
            //copies Squares from the rotated grid2 to screen, overwriting it
            for(int r = 0; r < size; r++)
            {
                for(int c = 0; c < size; c++)
                {
                    if(grid2[r][c].getStatus() != Square.LANDED)
                    {
                        screen[row + r][column + c].setColor(grid2[r][c].getColor());
                        screen[row + r][column + c].setStatus(grid2[r][c].getStatus());
                    }
                }
            }
        }
    }

    /**
     * Helper method for fall(); determines whether the current shape can fall on the screen.
     * 
     * @return true if nothing blocks the current shape from moving downward
     */
    public static boolean canFall()
    {
        boolean isFalling, onAnotherShape, atBottom;
        for(int r = 0; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                isFalling = (screen[r][c].getStatus() == Square.FALLING);
                onAnotherShape = (screen[r + 1][c].getStatus() == Square.LANDED);
                atBottom = (r == 19);
                if(isFalling)
                {
                    if(onAnotherShape || atBottom)
                    {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Moves the current shape downward on the screen.
     */
    public static void fall()
    {
        if(canFall())
        {
            coords[0]++;
            for(int r = 18; r >= 0; r--)
            {
                for(int c = 0; c < 10; c++)
                {
                    if(screen[r][c].getStatus() == Square.FALLING)
                    {
                        screen[r + 1][c].setColor(screen[r][c].getColor());
                        screen[r + 1][c].setStatus(screen[r][c].getStatus());
                        screen[r][c].setColor(Color.WHITE);
                        screen[r][c].setStatus(Square.BLANK);
                    }
                }
            }
        }
        else
        {
            Tetris.setCurrentShape("");
            for(int r = 0; r < 20; r++)
            {
                for(int c = 0; c < 10; c++)
                {
                    if(screen[r][c].getStatus() == Square.FALLING)
                    {
                        screen[r][c].setStatus(Square.LANDED);
                    }
                }
            }
        }
    }
}