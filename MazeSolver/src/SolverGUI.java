import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.WindowConstants;

public class SolverGUI
{
	private JEditorPane editorPane = new JEditorPane();
	private MazeSolver solver;

	public SolverGUI(MazeSolver solver)
	{
		this.solver = solver;
		
		JFrame frame = new JFrame("Maze Solver");
		frame.add(buildUI());
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.pack();
//		frame.setLocationRelativeTo(null);
		frame.setLocation(10, 10);
		frame.setVisible(true);
		
		//Make textField get the focus whenever frame is activated.
		frame.addWindowFocusListener(new WindowAdapter()
		{
		    public void windowGainedFocus(WindowEvent e)
		    {
		    	editorPane.requestFocusInWindow();
		    	editorPane.selectAll();
		    }
		});
	}
	
	private JPanel buildUI()
	{
		JPanel panel = new JPanel(new BorderLayout());
		panel.setPreferredSize(new Dimension(500, 800));

		editorPane.setText("Paste maze here, then press Enter.");
		editorPane.addKeyListener(this.new InputListener());

		JScrollPane scrollPane = new JScrollPane(editorPane);
		panel.add(scrollPane, BorderLayout.CENTER);
	
		return panel;
	}
	
	void setText(String text)
	{
		editorPane.setText(text);
	}
	
	String getText()
	{
		return editorPane.getText();
	}
	
	class InputListener extends KeyAdapter
	{	
		@Override
		public void keyPressed(KeyEvent e)
		{
			int code = e.getKeyCode();
			if(code == KeyEvent.VK_ESCAPE) System.exit(0);
			if(code == KeyEvent.VK_ENTER)
			{
				solver.solve();
			}
		}
	}
}
