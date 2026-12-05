package ewtetris;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

/**
 * The game of Tetris! This class uses a 2-dimensional array of Square objects to make up the
 * screen, which displays the tetris shapes in a 20x10 grid.
 * 
 * @author Joshua Bicknese
 * @version 6/9/14
 */
public class Tetris extends JFrame implements KeyListener
{
    private Container pane;

    private JPanel screenArea = new JPanel();

    private static String currentShape = "";
    //private boolean paused = false;

    private InfoPanels infoPanels;
    private Mover mover;

    //controls
    private int close, moveLeft, moveRight, hold, rotateCCW, rotateCW, moveDown, drop;

    /**
     * Gets everything in the window ready and initializes each Square of the Screen.
     */
    public Tetris()
    {
        setTitle("Tetris");
        setSize(666, 633);
        setResizable(false);
        setLocationRelativeTo(null);
        //setLocation(1100, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        infoPanels = new InfoPanels();
        mover = new Mover();

        screenArea.setLayout(new GridLayout(20, 10));
        screenArea.setBounds(180,0,300,600);

        pane = getContentPane();
        pane.setLayout(null);
        pane.add(infoPanels.getArea(0));
        pane.add(screenArea);
        pane.add(infoPanels.getArea(1));

        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        for(int r = 0; r < 21; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                Mover.getScreen()[r][c] = new Square(Color.WHITE);
            }
        }
        for(int r = 0; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                screenArea.add(Mover.getScreen()[r][c].getJPanel());
            }
        }
    }

    @Override
	public void keyTyped(KeyEvent e) {}

    @Override
	public void keyReleased(KeyEvent e) {}

    @Override
	public void keyPressed(KeyEvent e)
    {
        int c = e.getKeyCode();
        close = KeyEvent.VK_ESCAPE;
        //         pause = KeyEvent.VK_P;
        //         unPause = KeyEvent.VK_O;
        moveLeft = KeyEvent.VK_LEFT;
        moveRight = KeyEvent.VK_RIGHT;
        hold = KeyEvent.VK_C;
        rotateCCW = KeyEvent.VK_Z;
        rotateCW = KeyEvent.VK_X;
        moveDown = KeyEvent.VK_DOWN;
        drop = KeyEvent.VK_SPACE;
        if(c == close)
        {
            System.exit(0);
        }
        //         if(c == pause)
        //         {
        //             pause();
        //         }
        //         if(c == unPause)
        //         {
        //             unPause();
        //         }
        if(c == moveLeft)
        {
            Mover.moveLeft();
        }
        if(c == moveRight)
        {
            Mover.moveRight();
        }
        if(c == hold)
        {
            infoPanels.hold();
        }
        if(c == rotateCCW)
        {
            mover.rotate();
            mover.rotate();
            mover.rotate();
        }
        if(c == rotateCW)
        {
            mover.rotate();
        }
        if(c == moveDown)
        {
            Mover.fall();
        }
        if(c == drop)
        {
            while(!readyForNextShape())
            {
                Mover.fall();
            }
        }
        if(c == KeyEvent.VK_I)//for debugging
        {
            printStatuses();
        }
    }

    //     public void pause()
    //     {
    //         paused = true;
    //     }
    // 
    //     public void unPause()
    //     {
    //         paused = false;
    //     }

    /**
     * Determines whether all FALLING Squares have LANDED.
     * 
     * @return false if any Squares are FALLING, true otherwise
     */
    public static boolean readyForNextShape()
    {
        for(int r = 0; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                if(Mover.getScreen()[r][c].getStatus() == Square.FALLING)
                {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks for rows of screen whose Squares are all LANDED. If so, the filled rows will be
     * deleted, the above Squares will be shifted down, and 1 will be added to lines.
     */
    public void deleteFilledLines()
    {
        boolean shouldDeleteThisRow;
        for(int r = 0; r < 20; r++)
        {
            shouldDeleteThisRow = true;
            for(int c = 0; c < 10; c++)
            {
                if(Mover.getScreen()[r][c].getStatus() != Square.LANDED)
                {
                    shouldDeleteThisRow = false;
                }
            }
            if(shouldDeleteThisRow)
            {
                for(int c = 0; c < 10; c++)//delete line r
                {
                    Mover.getScreen()[r][c].setColor(Color.WHITE);
                    Mover.getScreen()[r][c].setStatus(Square.BLANK);
                }
                for(int row = 0; row < r; row++)
                {
                    for(int col = 0; col < 10; col++)
                    {
                        if(Mover.getScreen()[row][col].getStatus() == Square.LANDED)
                        {
                            Mover.getScreen()[row][col].setStatus(Square.FALLING);
                        }
                    }
                }
                infoPanels.addLines(1);
                Mover.fall();
                Mover.fall();
                Mover.fall();
                Mover.fall();
            }
        }
    }

    /**
     * Determines whether the player has lost the game by checking for LANDED Squares at the top
     * of the screen.
     * 
     * @return true if the game has been lost, false otherwise
     */
    @SuppressWarnings("unused")
    public static boolean lost()
    {
        boolean a = Mover.getScreen()[0][3].getStatus() == Square.LANDED;
        boolean b = Mover.getScreen()[0][4].getStatus() == Square.LANDED;
        boolean c = Mover.getScreen()[0][5].getStatus() == Square.LANDED;
        boolean d = Mover.getScreen()[0][6].getStatus() == Square.LANDED;
        boolean e = Mover.getScreen()[1][3].getStatus() == Square.LANDED;
        boolean f = Mover.getScreen()[1][4].getStatus() == Square.LANDED;
        boolean g = Mover.getScreen()[1][5].getStatus() == Square.LANDED;
        if(f)//(a && b && c && d && e && f && g)
            return true;
		return false;
    }

    public static String getCurrentShape()
    {
        return currentShape;
    }

    public static void setCurrentShape(String givenShape)
    {
        currentShape = givenShape;
    }

    //for debugging
    public void printStatuses()
    {
        //System.out.print('\u000C');
        for(int r = 0; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                if(Mover.getScreen()[r][c].getStatus() == 0) System.out.print("  ");
                else System.out.print(Mover.getScreen()[r][c].getStatus() + " ");
            }
            System.out.println("| " + r);
        }
        System.out.println("--------------------+\n0 1 2 3 4 5 6 7 8 9\n");

        System.out.println("center of rotation: " + (int)Mover.getCoords()[0] + "r, " +
            (int)Mover.getCoords()[1] + "c\n");

        mover.canRotate();
        for(int r = 0; r < 3; r++)
        {
            if(r == 0) System.out.print("grid1: ");
            else System.out.print("       ");
            for(int c = 0; c < 3; c++)
            {
                if(mover.getGrid(1)[r][c].getStatus() == 0) System.out.print("  ");
                else System.out.print(mover.getGrid(1)[r][c].getStatus() + " ");
            }
            if(r == 0) System.out.print("grid2: ");
            else System.out.print("       ");
            for(int c = 0; c < 3; c++)
            {
                if(mover.getGrid(2)[r][c].getStatus() == 0) System.out.print("  ");
                else System.out.print(mover.getGrid(2)[r][c].getStatus() + " ");
            }
            System.out.println();
        }

        for(int r = 0; r < 4; r++)
        {
            for(int c = 0; c < 4; c++)
            {
                if(infoPanels.getArray(0)[r][c].getStatus() == 0) System.out.print("  ");
                else System.out.print(infoPanels.getArray(0)[r][c].getStatus() + " ");
            }
            System.out.println("|");
        }
        System.out.println("--------+\nheld shape: " + infoPanels.getQueuedID(0));
        System.out.println("current shape: " + currentShape);
        System.out.println("1st in queue: " + infoPanels.getQueuedID(1));
        System.out.println("2nd in queue: " + infoPanels.getQueuedID(2));
        System.out.println("3rd in queue: " + infoPanels.getQueuedID(3));
        System.out.println("4th in queue: " + infoPanels.getQueuedID(4));
    }

    //for debugging
    public static void drawTestScenario()
    {
        Square[][] screen = Mover.getScreen();

        for(int r = 17; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                if(!(c == 4 || (c < 4 && r < 19) || (c == 5 && r == 18)))
                {
                    Mover.getScreen()[r][c].setStatus(Square.LANDED);
                    Mover.getScreen()[r][c].setColor(Color.GRAY);
                }
            }
        }
        Mover.getScreen()[10][5].setStatus(Square.LANDED);
        Mover.getScreen()[10][5].setColor(Color.GRAY);

        //copies the changed screen onto the actual screen
        for(int r = 0; r < 20; r++)
        {
            for(int c = 0; c < 10; c++)
            {
                Mover.getScreen()[r][c].setStatus(screen[r][c].getStatus());
                Mover.getScreen()[r][c].setColor(screen[r][c].getColor());
            }
        }
    }

    /**
     * Handles the flow of the game.
     */
    public static void main(String[] args) throws InterruptedException
    {
        Tetris game = new Tetris();
        game.setVisible(true);

        while(!Tetris.lost())
        {
            game.infoPanels.nextShape(-1);
            while(!Tetris.readyForNextShape())
            {
                Thread.sleep(game.infoPanels.getTimeInterval());
                Mover.fall();
                //while(game.paused) {}
                //game.printStatuses();
            }
            game.deleteFilledLines();
        }
    }
}
/*
To do [code]:

 * fix the bug that causes repeated holding of boxes or lines to migrate the held shape downward
 * consolidate the changing of a Square's status and color into one method
 * change the calling of accessor methods inside loops to the calling of mutator methods, for example:
from this: mover.getScreen()[r][c].setStatus(Square.LANDED);
to this: mover.setScreen(r, c, Square.LANDED);
 * add accessor methods for mover and infoPanels in Tetris to eliminate static methods everywhere
 * remove unused instance variables and methods

To do [features]:
 * add a scoring system
 * adjust the timing so that shapes can be shuffled around after reaching the bottom
 * add wall & ceiling kick
 * add a start menu
 * add a pause menu
 * add achievements
 * add previews for where shapes will land AND/OR add gridlines AND/OR modify the JPanels to have textures
 * add sounds
 * add other gametypes, including local multiplayer
 * write a bot that plays Tetris
 * and eventually maaaayyybe online multiplayer
 */