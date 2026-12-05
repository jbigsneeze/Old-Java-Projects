package diepio.game;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class UI
{
	UI()
	{
		Frame frame = new Frame();
		frame.add(new Panel(){
			{
				setPreferredSize(new Dimension(500, 250));
			}
			@Override
			public void paint(Graphics g)
			{
				super.paint(g);
				Graphics2D g2d = (Graphics2D) g;
				g2d.setColor(Color.RED);
				g2d.drawLine(0, 0, 200, 200);
				g2d.setColor(Color.BLUE);
				g2d.drawLine(1, 1, 1, 1);
			}
		});
		frame.addWindowListener(new WindowAdapter()
		{
			@Override
			public void windowClosing(WindowEvent arg0)
			{
				System.exit(0);
			}
			
			@Override
			public void windowClosed(WindowEvent arg0)
			{
				System.exit(0);
			}
		});
		frame.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyPressed(KeyEvent e)
			{
				int key = e.getKeyCode();
				if(key == KeyEvent.VK_F)
				{
					
				}
			}
		});
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}