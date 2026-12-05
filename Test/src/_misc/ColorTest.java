package _misc;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
public class ColorTest extends JPanel
{
	private Timer t;
	private int rd, gr, bl;

	public ColorTest()
	{
		t = new Timer(10, new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent arg0)
			{
				if(rd == 255 || bl == 255)
					System.exit(0);
				rd++;
				bl++;
				repaint();
			}
		});
		
		setPreferredSize(new Dimension(100, 100));
		rd = 0;
		gr = 255;
		bl = 0;
		
		t.start();
	}
	
	@Override
	public void paintComponent(Graphics g)
	{
		g.setColor(new Color(rd, gr, bl));
		g.fillRect(0, 0, 100, 100);
	}
	
	public static void main(String[] args)
	{
		JFrame frame = new JFrame();
		frame.add(new ColorTest());
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setTitle("Color Testing");
		frame.pack();
		frame.setResizable(false);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}
