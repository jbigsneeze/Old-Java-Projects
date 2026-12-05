package animation;

import javax.swing.JFrame;
import javax.swing.WindowConstants;

public class AnimationTestMain
{
	public static int DELAY = 5;

	public static void main(String[] args)
	{
		JFrame frame = new JFrame("Test");
		final AnimationTest test = new AnimationTest();
		frame.add(test);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);
		
		new javax.swing.Timer(DELAY, new java.awt.event.ActionListener()
		{
			@Override
			public void actionPerformed(java.awt.event.ActionEvent e)
			{
				test.timeStep();
			}
		}).start();
	}
}