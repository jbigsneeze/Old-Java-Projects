package ewtetris;

import java.io.*;

/**
 * This class handles tricks, combos, and achievements.
 * 
 * @author Joshua Bicknese
 * @version 6/1/14
 */
public class Special
{
    @SuppressWarnings("unused")
	private File achList;

    public Special()
    {
        //         achList = new File("1.asdf");
    }

    public static void main() throws FileNotFoundException
    {
        File achList = new File("1.asdf");
        PrintWriter p = new PrintWriter(achList);
        p.close();
    }
}

/*
 * Achievement ideas:
 * 
 * clear all squares on the screen                          [Back to the Beginning]
 * get 10 back-to-back Tetrises                             [TEN?!]
 * stall the game by rotating a landed shape for 10 seconds [I think you're cheating]
 * make a 'German' flag                                     [I did Nazi that coming]
 * make a yellow & orange sun                               [Sunny Day]
 * fast drop 30 shapes in a row                             [I threw it on the ground]
 * let 30 shapes fall in a row without fast dropping        [I set it on the ground]
 * get 5 of the same shape in a row                         ["Random"]
 * press the \ key                                          [What does this key do?]
 * make it to level 21                                      [IMPOSSIBRU!!!]
 */