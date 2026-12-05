package ai;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public final class UI
{
	private JButton start;
	
	UI(SnakeAI snakeAI)
	{
		start = new JButton("Start Snake AI");
		start.addActionListener(new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				//must be done in separate thread, otherwise AWT/Swing threads must wait,
				//resulting in the JLabel not updating until later
				new Thread(new Runnable()
				{
					@Override
					public void run()
					{
						snakeAI.run();
					}
				}).start();
			}
		});
		JFrame frame = new JFrame("Snake AI");
		frame.add(new JPanel()
		{
			{
				setLayout(new FlowLayout(FlowLayout.LEFT));
				add(start);
			}
		});
		frame.setResizable(false);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.pack();
		frame.setLocation(60, 285);
		frame.setAlwaysOnTop(true);
		frame.setVisible(true);
	}
	
	void setButtonEnabled(boolean enabled)
	{
		start.setEnabled(enabled);
	}
}