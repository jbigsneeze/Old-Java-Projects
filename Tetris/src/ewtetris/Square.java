package ewtetris;

import java.awt.*;
import javax.swing.*;

/**
 * This class represents a square on a Tetris screen. Each instance has a status of BLANK, FALLING, LANDED, or
 * PREVIEW and a JPanel with a background color.
 * 
 * @author Joshua Bicknese
 * @version 5/26/14
 */
public class Square
{
    private JPanel p = new JPanel();
    private Color currentColor;

    private int status;
    public static final int BLANK = 0;
    public static final int FALLING = 1;
    public static final int LANDED = 2;
    public static final int PREVIEW = 3;

    /**
     * Constructs a new Square object which has a JPanel of the Color givenColor and a BLANK status.
     * 
     * @param givenColor the Color this Square is to be constructed with
     */
    public Square(Color givenColor)
    {
        p.setBackground(givenColor);
        currentColor = givenColor;
        status = BLANK;
    }

    /**
     * Accesses the Color of this Square
     * 
     * @return this Square's Color
     */
    public Color getColor()
    {
        return currentColor;
    }

    /**
     * Sets the background Color of this Square's JPanel to givenColor.
     * 
     * @param givenColor the new Color of the background of this Square's Jpanel.
     */
    public void setColor(Color givenColor)
    {
        p.setBackground(givenColor);
        currentColor = givenColor;
    }

    /**
     * Accesses the status of this Square
     * 
     * @return this Square's status- BLANK, FALLING, LANDED, or PREVIEW.
     */
    public int getStatus()
    {
        return status;
    }

    /**
     * Sets the status of this Square to the givenStatus.
     * 
     * @param givenStatus the new status of this Square
     */
    public void setStatus(int givenStatus)
    {
        status = givenStatus;
    }

    /**
     * Accesses this Square's JPanel.
     * 
     * @return this Square's JPanel
     */
    public JPanel getJPanel()
    {
        return p;
    }
    
    /**
     * Converts the Color of this Square to a String
     * 
     * @return the String name of this Square's Color
     */
    @Override
	public String toString()
    {
        String s = getColor() + "";
        return s;
    }
}