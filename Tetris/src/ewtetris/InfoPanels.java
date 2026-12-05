package ewtetris;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

/**
 * This class handles the things off the Tetris screen, including the previews of the next 4
 * Tetris shapes, the current level, the current number of lines, points, high score,
 * achievements, tricks, and the hold function.
 * 
 * @author Joshua Bicknese
 * @version 6/9/14
 */
public class InfoPanels
{
    private boolean holdCellIsOccupied = false;
    private int timeInterval, highScore, points, level, lines;
    private String tempID, trickMessage, comboMessage, achievementUnlocked, achievementMessage,
                   firstInQueueID, secondInQueueID, thirdInQueueID, fourthInQueueID, heldID;

    private Square[][] held, temp, firstInQueue, secondInQueue, thirdInQueue, fourthInQueue;

    private JLabel holdLabel, highScoreLabel, pointsLabel, levelLabel, linesLabel, trickLabel,
                   comboLabel, achievementUnlockedLabel, achievementLabel;
    private JPanel leftArea, rightArea, holdArea, firstInQueueArea, secondInQueueArea,
                   thirdInQueueArea, fourthInQueueArea;

    public final Color lineColor = new Color(0, 240, 239);
    public final Color boxColor = new Color(241, 240, 0);
    public final Color jayColor = new Color(0, 0, 240);
    public final Color ellColor = new Color(242, 159, 1);
    public final Color essColor = new Color(1, 240, 0);
    public final Color zeeColor = new Color(240, 0, 1);
    public final Color teeColor = new Color(159, 0, 240);
    
    /**
     * Constructor for objects of class InfoPanel.
     */
    public InfoPanels()
    {
        timeInterval = 1000;
        firstInQueueID = "";
        secondInQueueID = "";
        thirdInQueueID = "";
        fourthInQueueID = "";
        heldID = "";
        
        holdLabel = new JLabel("Hold");
        holdLabel.setBounds(75, 20, 40, 20);
        
        holdArea = new JPanel();
        holdArea.setBackground(Color.BLACK);
        holdArea.setBounds(30, 40, 120, 120);
        holdArea.setLayout(new GridLayout(4, 4));
        
        firstInQueueArea = new JPanel();
        firstInQueueArea.setBackground(Color.BLACK);
        firstInQueueArea.setBounds(30, 30, 120, 60);
        firstInQueueArea.setLayout(new GridLayout(2, 4));
        
        secondInQueueArea = new JPanel();
        secondInQueueArea.setBackground(Color.BLACK);
        secondInQueueArea.setBounds(30, 120, 120, 60);
        secondInQueueArea.setLayout(new GridLayout(2, 4));
        
        thirdInQueueArea = new JPanel();
        thirdInQueueArea.setBackground(Color.BLACK);
        thirdInQueueArea.setBounds(30, 210, 120, 60);
        thirdInQueueArea.setLayout(new GridLayout(2, 4));
        
        fourthInQueueArea = new JPanel();
        fourthInQueueArea.setBackground(Color.BLACK);
        fourthInQueueArea.setBounds(30, 300, 120, 60);
        fourthInQueueArea.setLayout(new GridLayout(2, 4));
        
        held = new Square[4][4];
        temp = new Square[4][4];
        firstInQueue = new Square[2][4];
        secondInQueue = new Square[2][4];
        thirdInQueue = new Square[2][4];
        fourthInQueue = new Square[2][4];
        for(int r = 0; r < 4; r++)
        {
            for(int c = 0; c < 4; c++)
            {
                try
                {
                    held[r][c] = new Square(Color.WHITE);
                    temp[r][c] = new Square(Color.WHITE);
                    holdArea.add(held[r][c].getJPanel());
                    firstInQueue[r][c] = new Square(Color.WHITE);
                    secondInQueue[r][c] = new Square(Color.WHITE);
                    thirdInQueue[r][c] = new Square(Color.WHITE);
                    fourthInQueue[r][c] = new Square(Color.WHITE);
                    firstInQueueArea.add(firstInQueue[r][c].getJPanel());
                    secondInQueueArea.add(secondInQueue[r][c].getJPanel());
                    thirdInQueueArea.add(thirdInQueue[r][c].getJPanel());
                    fourthInQueueArea.add(fourthInQueue[r][c].getJPanel());
                } catch(ArrayIndexOutOfBoundsException e) {}
            }
        }
        
        highScore = 0;
        highScoreLabel = new JLabel("High Score: " + highScore);
        highScoreLabel.setBounds(15, 180, 150, 20);
        
        points = 0;
        pointsLabel = new JLabel("Points: " + points);
        pointsLabel.setBounds(15, 200, 150, 20);

        level = 1;
        levelLabel = new JLabel("Level " + level);
        levelLabel.setBounds(15, 260, 150, 20);

        lines = 0;
        linesLabel = new JLabel("Lines cleared: " + lines);
        linesLabel.setBounds(15, 320, 150, 20);

        trickMessage = "Insert trick name here!";
        trickLabel = new JLabel(trickMessage);
        trickLabel.setBounds(15, 380, 150, 20);
        trickLabel.setVisible(false);

        comboMessage = "# combo!";
        comboLabel = new JLabel(comboMessage);
        comboLabel.setBounds(15, 440, 150, 20);
        comboLabel.setVisible(false);
        
        achievementUnlocked = "ACHIEVEMENT UNLOCKED:";
        achievementUnlockedLabel = new JLabel(achievementUnlocked);
        achievementUnlockedLabel.setBounds(15, 500, 150, 20);
        achievementUnlockedLabel.setVisible(false);
        
        achievementMessage = "Asdf Achievement";
        achievementLabel = new JLabel(achievementMessage);
        achievementLabel.setBounds(15, 520, 150, 20);
        achievementLabel.setVisible(false);
        
        leftArea = new JPanel();
        leftArea.setBackground(Color.GRAY.brighter());
        leftArea.setBounds(0,0,180,600);
        leftArea.setLayout(null);
        leftArea.add(holdLabel);
        leftArea.add(holdArea);
        leftArea.add(highScoreLabel);
        leftArea.add(pointsLabel);
        leftArea.add(levelLabel);
        leftArea.add(linesLabel);
        leftArea.add(trickLabel);
        leftArea.add(comboLabel);
        leftArea.add(achievementUnlockedLabel); 
        leftArea.add(achievementLabel);

        rightArea = new JPanel();
        rightArea.setBackground(Color.GRAY.brighter());
        rightArea.setBounds(480,0,180,600);
        rightArea.setLayout(null);
        rightArea.add(firstInQueueArea);
        rightArea.add(secondInQueueArea);
        rightArea.add(thirdInQueueArea);
        rightArea.add(fourthInQueueArea);
    }
    
    public JPanel getArea(int area)
    {
        if(area == 0) return leftArea;
        if(area == 1) return rightArea;
        System.out.println("wrong area");
        return null;
    }
    public Square[][] getArray(int whichOne)
    {
        switch(whichOne)
        {
            case -1: return temp;
            case 0: return held;
            case 1: return firstInQueue;
            case 2: return secondInQueue;
            case 3: return thirdInQueue;
            case 4: return fourthInQueue;
            default: System.out.println("Wrong one"); return null;
        }
    }
    public String getQueuedID(int whichOne)
    {
        switch(whichOne)
        {
            case 0: return heldID;
            case 1: return firstInQueueID;
            case 2: return secondInQueueID;
            case 3: return thirdInQueueID;
            case 4: return fourthInQueueID;
            default: System.out.println("Wrong one"); return null;
        }
    }
    public static boolean isBoxOrLine()
    {
        boolean isBox = Tetris.getCurrentShape().equals("O");
        boolean isLine = Tetris.getCurrentShape().equals("|");
        if(isBox || isLine) return true;
		return false;
    }
    public int getLines()
    {
        return lines;
    }
    public int getLevel()
    {
        return level;
    }
    public int getPoints()
    {
        return points;
    }
    public int getTimeInterval()
    {
        return timeInterval;
    }
    
    public void addPoints(int givenPoints)
    {
        points += givenPoints;
        pointsLabel.setText("Points: " + points);
    }
    public void addLines(int givenLines)
    {
        lines += givenLines;
        checkForLevelUp();
        linesLabel.setText("Lines cleared: " + lines);
        levelLabel.setText("Level " + level);
    }
    public void checkForLevelUp()
    {
        if(lines / 10 + 1 > level)
        {
            level++;
            timeInterval -= 50;
        }
    }
    
    /**
     * Helper method for drawNewShape().
     */
    public void draw(int[][] squares, Color givenColor)
    {
        for(int i = 0; i < 4; i++)
        {
            fourthInQueue[squares[i][0]][squares[i][1] - 3].setColor(givenColor);
            fourthInQueue[squares[i][0]][squares[i][1] - 3].setStatus(Square.FALLING);
        }
    }

    /**
     * Chooses a tetris shape to be drawn.
     * 
     * @param shapeID the given shape to choose; if negative then a random shape will be chosen
     */
    public void drawNewShape(int shapeID)
    {
        if(shapeID < 0)
        {
            Random r = new Random();
            shapeID = r.nextInt(7);
        }
        if(shapeID == 0)
        {
            fourthInQueueID = "O";
            int[][] squares = {{0,4},{0,5},{1,4},{1,5}};
            draw(squares, boxColor);
        }
        else if(shapeID == 1)
        {
            fourthInQueueID = "|";
            int[][] squares = {{0,3},{0,4},{0,5},{0,6}};
            draw(squares, lineColor);
        }
        else if(shapeID == 2)
        {
            fourthInQueueID = "T";
            int[][] squares = {{0,4},{1,3},{1,4},{1,5}};
            draw(squares, teeColor);
        }
        else if(shapeID == 3)
        {
            fourthInQueueID = "L";
            int[][] squares = {{0,5},{1,3},{1,4},{1,5}};
            draw(squares, ellColor);
        }
        else if(shapeID == 4)
        {
            fourthInQueueID = "J";
            int[][] squares = {{0,3},{1,3},{1,4},{1,5}};
            draw(squares, jayColor);
        }
        else if(shapeID == 5)
        {
            fourthInQueueID = "Z";
            int[][] squares = {{0,3},{0,4},{1,4},{1,5}};
            draw(squares, zeeColor);
        }
        else if(shapeID == 6)
        {
            fourthInQueueID = "S";
            int[][] squares = {{0,4},{0,5},{1,3},{1,4}};
            draw(squares, essColor);
        }
        else
        {
            System.out.println("Bad input in drawNewShape()");
        }
    }
    
    /**
     * Helper method for nextShape(). Moves the shape from the first given array to the second.
     *
     * @param fromArray the array to cut the shape from
     * @param toArray the array to paste the shape into
     * @param offset the distance to move the shape when copied to toArray
     */
    public static void moveShape(Square[][] fromArray, Square[][] toArray, int offset, int rw, int col)
    {
        for(int r = 0; r < 4; r++)
        {
            for(int c = 0; c < 4; c++)
            {
                try
                {
                    if(fromArray[r][c].getStatus() != Square.LANDED)
                    {
                        toArray[r][c + offset].setStatus(fromArray[r + rw][c + col].getStatus());
                        toArray[r][c + offset].setColor(fromArray[r + rw][c + col].getColor());
                        fromArray[r][c].setColor(Color.WHITE);
                        fromArray[r][c].setStatus(Square.BLANK);
                    }
                } catch(ArrayIndexOutOfBoundsException e) {}
            }
        }
    }

    /**
     * Puts the next shape on the screen and moves the queue of shapes.
     */
    public void nextShape(int shapeID)
    {
        moveShape(firstInQueue, Mover.getScreen(), 3, 0, 0);
        Tetris.setCurrentShape(firstInQueueID);
        
        moveShape(secondInQueue, firstInQueue, 0, 0, 0);
        firstInQueueID = secondInQueueID;
        
        moveShape(thirdInQueue, secondInQueue, 0, 0, 0);
        secondInQueueID = thirdInQueueID;
        
        moveShape(fourthInQueue, thirdInQueue, 0, 0, 0);
        thirdInQueueID = fourthInQueueID;
        
        drawNewShape(shapeID);
        
        if(isBoxOrLine())
        {
            Mover.setCoords(0.5, 4.5);
        }
        else
        {
            Mover.setCoords(1, 4);
        }
    }
    
    /**
     * Holds the current shape. If there was already a held shape, then that shape is swapped
     * with the current shape; otherwise the next shape is drawn.
     */
    public void hold()
    {
        int row = (int)Mover.getCoords()[0] - 1;
        int col = (int)Mover.getCoords()[1] - 1;
        if(holdCellIsOccupied) // swap the current shape with the held one
        {
            moveShape(Mover.getScreen(), temp, 0, row, col);
            tempID = Tetris.getCurrentShape();
            Mover.clearShape(Mover.getScreen());
            
            moveShape(held, Mover.getScreen(), 3, 0, 0);
            Tetris.setCurrentShape(heldID);
            if(isBoxOrLine())
            {
                Mover.setCoords(0.5, 4.5);
            }
            else
            {
                Mover.setCoords(1, 4);
            }
            
            moveShape(temp, held, 0, 0, 0);
            heldID = tempID;
            Mover.clearShape(temp);
        }
        else // put the current shape in the hold cell
        {
            moveShape(Mover.getScreen(), held, 0, row, col);
            heldID = Tetris.getCurrentShape();
            Mover.clearShape(Mover.getScreen());
            nextShape(-1);
        }
        holdCellIsOccupied = true;
    }
}