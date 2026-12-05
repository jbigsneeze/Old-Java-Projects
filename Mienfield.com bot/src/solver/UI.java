package solver;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public final class UI
{
	private JLabel label = new JLabel("");
	private JButton start;
	
	void setMessage(String msg)
	{
		label.setText("<html>" + msg + "</html>");
	}
	
	void setButtonEnabled(boolean enabled)
	{
		start.setEnabled(enabled);
	}

	public UI(Bot bot)
	{
		start = new JButton("Start Solving");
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
						try
						{
							bot.start(UI.this);
						}
						catch(ScreenNotMaximizedException iftmse)
						{
							setMessage(iftmse.getMessage());
							bot.cleanUpForRestart(UI.this);
							return;
						}
						catch(FileNotFoundException npe)
						{
							setMessage("Can't find resources folder!");
							bot.cleanUpForRestart(UI.this);
							return;
						}
						catch(IOException i)
						{
							setMessage("Can't find resources folder!");
							bot.cleanUpForRestart(UI.this);
							return;
						}
					}
				}).start();
			}
		});
		JFrame frame = new JFrame("Bot");
		frame.setLayout(new BorderLayout());
		frame.add(new JPanel()
		{
			{
				setPreferredSize(new Dimension(200, 31));
				setLayout(new FlowLayout(FlowLayout.LEFT));
				add(start);
				add(new JLabel("  Move mouse to stop"));
			}
		}, BorderLayout.NORTH);
		frame.add(new JPanel()
		{
			{
				add(new JPanel()
				{
					{
						setPreferredSize(new Dimension(241, 45));
						setLayout(new BorderLayout());
						add(label, BorderLayout.SOUTH);
					}
				});
			}
		}, BorderLayout.CENTER);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.pack();
		frame.setLocation(1658, 652);
		frame.setAlwaysOnTop(true);
		frame.setVisible(true);
	}
}