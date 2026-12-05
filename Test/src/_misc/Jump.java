package _misc;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
public class Jump extends JPanel implements ActionListener, KeyListener
{
	public static final int SIZE = 500;
	private Timer drop;
	double y, prevY = Double.MAX_VALUE;
	private int time, boxSize, initY;

	public Jump()
	{
		boxSize = 40;
		initY = SIZE - boxSize;
		y = initY;
		time = 0;
		drop = new Timer(1, this);
		setPreferredSize(new Dimension(SIZE, SIZE));
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		g.setColor(new Color(1, 71, 171));
		g.fillRect(230, (int) y, boxSize, boxSize);
	}

	@Override
	public void keyPressed(KeyEvent e)
	{
		int code = e.getKeyCode();

		if(code == KeyEvent.VK_SPACE)
		{
			drop.start();
		}
		if(code == KeyEvent.VK_ESCAPE)
		{
			System.exit(0);
		}
	}

	@Override
	public void keyReleased(KeyEvent e)
	{

	}

	@Override
	public void keyTyped(KeyEvent e)
	{
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		if(y <= SIZE - boxSize)
		{
			y = initY - 15 * time + 0.4 * time * time;
			if(y > prevY) drop.stop();
			System.out.println(Math.abs(prevY - (initY - 15 * time + 0.4 * time * time)));
			time = time + 1;
			prevY = y;
		}

		repaint();
	}

	public static void main(String[] args)
	{
		Jump j = new Jump();

		JFrame f = new JFrame();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("Jump Testing");
		f.add(j);
		f.setResizable(false);
		f.pack();
		f.setLocationRelativeTo(null);
		f.addKeyListener(j);
		f.setVisible(true);
	}
}
