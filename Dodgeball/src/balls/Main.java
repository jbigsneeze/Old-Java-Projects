package balls;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.WindowConstants;

public class Main
{
	private static Dodgeball bb = new Dodgeball();
	private static Timer timer;
	public static final int PERIOD = 5;

	/**
	 * sets the system thread interrupt period to 1ms (otherwise 15ms)
	 */
	public static void sleepThread()
	{
		Thread thread = new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				try
				{
					Thread.sleep(Long.MAX_VALUE);
				}
				catch (InterruptedException e)
				{
					e.printStackTrace();
				}
			}
		});
		thread.setDaemon(true);
		thread.start();
	}
	
	public static void main(String[] args)
	{
		sleepThread();
		
		timer = new Timer(PERIOD, new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				bb.timeStep();
				if(!bb.isAlive())
					timer.stop();
			}
		});
		timer.start();

		JPanel info = new JPanel();
		info.setLayout(new BorderLayout());
		info.add(bb.getNumLabel(), BorderLayout.EAST);
		info.add(bb.getMotivationLabel(), BorderLayout.WEST);

		JPanel panel = new JPanel();
		panel.setLayout(new BorderLayout());
		panel.add(info, BorderLayout.SOUTH);
		panel.add(bb, BorderLayout.NORTH);

		final JFrame frame = new JFrame("Dodgeball");
		frame.setLayout(new FlowLayout());
		frame.add(panel);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.addKeyListener(new Input(bb, timer));
	}
}