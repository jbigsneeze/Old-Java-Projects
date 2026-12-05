package painting;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public class ColorRotation
{
	private static float hue = 0;
	
	public static void main(String[] args)
	{
		final JPanel panel = new JPanel()
		{
			{
				setPreferredSize(new Dimension(400, 300));
			}
			
			@Override
			protected void paintComponent(Graphics gr)
			{
				super.paintComponent(gr);
				gr.setColor(Color.getHSBColor(hue, 1, 1));
				gr.fillRect(0, 0, 800, 600);
			}
		};
		JFrame frame = new JFrame("Color Test");
		frame.setLayout(new FlowLayout());
		frame.add(panel);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyPressed(KeyEvent e)
			{
//				hue += 1.0/300;
				hue += 1.0/6;
				panel.repaint();
			}
		});
	}
}
