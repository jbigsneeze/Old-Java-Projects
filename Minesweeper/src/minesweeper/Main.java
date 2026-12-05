package minesweeper;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main
{
	public static void main(String[] args)
	{
		final int r = 16;
		final int c = 30;
		final Minesweeper m = new Minesweeper(r, c, 99);
		
//		while(m.printDebugInfo() < 7)
//			m = new Minesweeper(r, c, 99);

		JPanel infoBar = new JPanel();
		infoBar.setLayout(new BorderLayout());
		infoBar.add(m.getMineCount(), BorderLayout.EAST);

		JFrame frame = new JFrame("Minesweeper!");
		frame.setLayout(new BorderLayout());
		frame.add(m, BorderLayout.NORTH);
		frame.add(infoBar, BorderLayout.SOUTH);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}