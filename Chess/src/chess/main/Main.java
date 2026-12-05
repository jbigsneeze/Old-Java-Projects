package chess.main;

import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

public class Main
{
	public static void main(String[] args)
	{
		//set the system thread interrupt period from default (10 or 15ms)
		//to 1ms for smooth animation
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
		
		final ChessBoard cb = new ChessBoard();
		cb.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mousePressed(MouseEvent e)
			{
				int d = ChessBoard.PANEL_DIA / ChessBoard.BOARD_DIA;
				int x = e.getX() / d;
				int y = e.getY() / d;
				cb.click(new Point(x, y));
			}
		});
		JFrame frame = new JFrame("Chess");
		frame.add(cb);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		try
		{
			frame.setIconImage(ImageIO.read(new File("bin/images/pieces/black knight.png")));
		}
		catch (IOException e1)
		{
			try
			{
				frame.setIconImage(ImageIO.read(new File("Chess/images/pieces/black knight.png")));
			}
			catch (IOException e2)
			{
				e2.printStackTrace();
			}
		}
		frame.setVisible(true);
	}
}