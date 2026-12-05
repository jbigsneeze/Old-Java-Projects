package solver;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

public class UI
{
	public static final int PANEL_WIDTH = 399;
	public static final int CONTROL_PANEL_HEIGHT = 27;
	public static final int GAP = 10;
	
	private JTextField[][] fields = new JTextField[Solver.WIDTH][Solver.WIDTH];
	private JLabel msgLabel = new JLabel();

	public UI(final Solver solver)
	{
		JPanel puzzlePanel = new JPanel()
		{
			@Override
			protected void paintComponent(Graphics g)
			{
				super.paintComponent(g);
				g.setColor(Color.GRAY);
				g.drawLine(0, PANEL_WIDTH / 3, PANEL_WIDTH, PANEL_WIDTH / 3);
				g.drawLine(0, PANEL_WIDTH * 2 / 3, PANEL_WIDTH, PANEL_WIDTH * 2 / 3);
				g.drawLine(PANEL_WIDTH / 3, 0, PANEL_WIDTH / 3, PANEL_WIDTH);
				g.drawLine(PANEL_WIDTH * 2 / 3, 0, PANEL_WIDTH * 2 / 3, PANEL_WIDTH);
			}
		};
		puzzlePanel.setLayout(new GridLayout(Solver.WIDTH, Solver.WIDTH, GAP, GAP));
		for(int r = 0; r < Solver.WIDTH; r++)
			for(int c = 0; c < Solver.WIDTH; c++)
			{
				fields[r][c] = new JTextField();
				fields[r][c].setHorizontalAlignment(SwingConstants.CENTER);
				puzzlePanel.add(fields[r][c]);
			}
//		puzzlePanel.setBackground(Color.MAGENTA);
		puzzlePanel.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_WIDTH));
		
		final JButton solveButton = new JButton("Solve");
//		solveButton.setPreferredSize(new Dimension(65, 37));
		solveButton.addActionListener(new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				solver.solve();
//				System.out.println("button dimensions: " + solveButton.getWidth() + "," + solveButton.getHeight());
			}
		});
		updateLabelMsg("Enter the known Sudoku numbers");
		
		JPanel controlPanel = new JPanel();
		controlPanel.setLayout(new BorderLayout());
		controlPanel.add(msgLabel, BorderLayout.WEST);
		controlPanel.add(solveButton, BorderLayout.EAST);
//		controlPanel.setBackground(Color.CYAN);
		controlPanel.setPreferredSize(new Dimension(PANEL_WIDTH, CONTROL_PANEL_HEIGHT));
		
		JFrame frame = new JFrame("Sudoku Solver");
		frame.add(puzzlePanel, BorderLayout.NORTH);
		frame.add(controlPanel);
		frame.pack();
//		frame.setResizable(false);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	}
	
	void updateLabelMsg(String msg)
	{
		msgLabel.setText(msg);
	}
	
	public String getText(int r, int c)
	{
		return fields[r][c].getText();
	}
}