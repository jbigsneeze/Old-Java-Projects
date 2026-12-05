package swing;

import java.awt.Button;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class LayoutTest
{
	public static void main(String[] args)
	{
		Button a = new Button("a");
		Button s = new Button("s");
		Button d = new Button("d");
		Button f = new Button("f");
		ActionListener al = new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				((Button) (e.getSource())).setVisible(false);
			}
		};
		a.addActionListener(al);
		s.addActionListener(al);
		d.addActionListener(al);
		f.addActionListener(al);
		
		Panel panel = new Panel();
//		panel.setLayout(new OverlayLayout(panel));
//		panel.add(a);
//		panel.add(s);
//		panel.add(d);
//		panel.add(f);
		
		class PanelTest extends Panel
		{
			public PanelTest(Color c)
			{
				setBackground(c);
				setPreferredSize(new Dimension(400, 300));
			}
		}
		
		panel.setLayout(new CardLayout(20, 20));
		panel.add(new PanelTest(Color.CYAN));
		panel.add(new PanelTest(Color.MAGENTA));
		panel.add(new PanelTest(Color.YELLOW));
		
		Frame frame = new Frame("test");
		frame.add(panel);
//		frame.setResizable(false);
		frame.addWindowListener(new WindowAdapter()
		{
			@Override
			public void windowClosing(WindowEvent arg0)
			{
				//TODO are you sure? (save game / abandon)
				System.exit(0);
			}
		});
		frame.setSize(new Dimension(500, 350));
		frame.setLocationRelativeTo(null);
		frame.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyPressed(KeyEvent e)
			{
				if(e.getKeyCode() == KeyEvent.VK_ESCAPE)
					System.exit(0);
			}
		});
		frame.setVisible(true);
	}
}
